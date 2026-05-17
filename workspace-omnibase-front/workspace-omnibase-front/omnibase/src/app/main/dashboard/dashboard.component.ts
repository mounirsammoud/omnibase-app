import { Component, OnInit, OnDestroy } from '@angular/core';
import * as Highcharts from 'highcharts';
import enableExporting from 'highcharts/modules/exporting';
import { DasboardService } from 'src/app/shared/services/dasboard/dashboard.service';
import { PipeChartOptions } from 'src/app/shared/utils/dashboard/pipe-chart-options';
import { HistogramChartOptions } from 'src/app/shared/utils/dashboard/histogram-chart-options';
import { BarChartOptions } from 'src/app/shared/utils/dashboard/bar-chart-options';
import { ColorSheme } from 'src/app/shared/utils/color/color-scheme';
import { MatDialog } from '@angular/material/dialog';
import { Router } from '@angular/router';
import { AdministrationCreateViewsComponent } from '../administration-views/administration-create-views/administration-create-views.component';
import { ClientsCreateViewsComponent } from '../clients-views/clients-create-views/clients-create-views.component';
import { EventsCreateViewComponent } from '../events-views/events-create-view/events-create-view.component';
import { DataModel } from 'src/app/shared/services/utils/modal/data-model';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { DashboardRefreshService } from 'src/app/shared/services/dasboard/dashboard-refresh.service';
import { Subject, forkJoin, of } from 'rxjs';
import { takeUntil, catchError, filter } from 'rxjs/operators';
import { NavigationEnd } from '@angular/router';
enableExporting(Highcharts);
const pipeChartOptions = new PipeChartOptions(); // Créez une seule instance de Pipe
const histogramChartOptions = new HistogramChartOptions(); // Créez une seule instance de Pipe
const barChartOptions = new BarChartOptions(); // Créez une seule instance de Pipe

@Component({
    selector: 'app-dashboard',
    templateUrl: './dashboard.component.html',
    styleUrls: ['./dashboard.component.css'],
    standalone: false
})
export class DashboardComponent implements OnInit, OnDestroy {
  isLoadingDashboard = true;
  isRefreshingDashboard = false;
  isLoadingTauxActif = false;
  lastUpdated: Date | null = null;
  private destroy$ = new Subject<void>();
  listColor = new ColorSheme();
  employeeAndAgencyAndClientCount: any;
  employeeCountByFunction: any;
  consultantsCountByAgency: any;

  Highcharts: typeof Highcharts = Highcharts;

  totalEmployeesByFunctionPieOptions: Highcharts.Options = new PipeChartOptions().optionsConfig;
  totalConsultantByClientPieOptions: Highcharts.Options = new PipeChartOptions().optionsConfig;
  totalCommerciauxByClientPieOptions: Highcharts.Options = new PipeChartOptions().optionsConfig;


  totalEmployeesByAgencyHistogramOptions: Highcharts.Options = new HistogramChartOptions().optionsConfig;
  totalConsultantByAgencyHistogramOptions: Highcharts.Options = new HistogramChartOptions().optionsConfig;
  totalConsultantBySkillsBarOptions: Highcharts.Options = new BarChartOptions().optionsConfig;
  totalCertificationsByTechnologyHistogramOptions: Highcharts.Options = new HistogramChartOptions().optionsConfig;


  updateEmployeesByFunction: boolean = false;
  updateEmployeesByAgency: boolean = true;
  updateConsultantByClient: boolean = true;
  updateConsultantByAgency: boolean = true;
  updateCommerciauxByClient: boolean = true;
  updateConsultantBySkills: boolean = true;
  updateCertificationsByTechnology: boolean = true;


  constructor(
    private _dasboardService: DasboardService,
    private _matDialog: MatDialog,
    private _router: Router,
    private _dashboardRefreshService: DashboardRefreshService
  ) {
    this._router.events.pipe(
      filter(event => event instanceof NavigationEnd),
      takeUntil(this.destroy$)
    ).subscribe((event: any) => {
      if (event.urlAfterRedirects && event.urlAfterRedirects.includes('/dashboard')) {
        this.loadDashboardData('route-enter-dashboard');
      }
    });
  }

  openModalEmploye() {
    const dialogRef = this._matDialog.open(AdministrationCreateViewsComponent, {
      height: '80%',
      width: '80%',
      panelClass: 'custom-modalbox'
    });
    dialogRef.afterClosed().subscribe(result => {
      this.getEmployeeAndAgencyAndClientCount();
    });
  }

  addConsultant() {
    this._router.navigate(["/consultants/create"]);
  }

  openModalClient() {
    const dialogRef = this._matDialog.open(ClientsCreateViewsComponent, {
      height: '620px',
      width: '1000px',
      disableClose: true,
      closeOnNavigation: true
    });
    dialogRef.afterClosed().subscribe(result => {
      this.getEmployeeAndAgencyAndClientCount();
    });
  }

  openModalEvent() {
    const dataMapper = new DataModel();
    dataMapper.action = ActionsEnum.CREATE;
    const dialogRef = this._matDialog.open(EventsCreateViewComponent, {
      height: '530px',
      width: '650px',
      data: dataMapper,
      panelClass: 'custom-modalbox'
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result == ActionsEnum.CONFIRM) {
        this.getEmployeeAndAgencyAndClientCount();
      }
    });
  }

  goToAgencies() {
    this._router.navigate(["/setting/agency-management"]);
  }

  ngOnInit(): void {
    this.loadDashboardData('dashboard-open');

    this._dashboardRefreshService.refreshRequested$
      .pipe(takeUntil(this.destroy$))
      .subscribe((reason) => {
        this.loadDashboardData(reason || 'service-refresh');
      });
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  loadDashboardData(reason: string = 'unknown') {
    console.log('[Dashboard] loadDashboardData called. Reason:', reason);
    if (!this.lastUpdated) {
      this.isLoadingDashboard = true;
    } else {
      this.isRefreshingDashboard = true;
    }

    this.updateEmployeesByFunction = false;
    this.updateConsultantByClient = false;
    this.updateCommerciauxByClient = false;
    this.updateEmployeesByAgency = false;
    this.updateConsultantByAgency = false;
    this.updateConsultantBySkills = false;
    this.updateCertificationsByTechnology = false;

    forkJoin({
      summary: this._dasboardService.getEmployeeAndAgencyAndClientCount().pipe(catchError(() => of([]))),
      pieFunction: this._dasboardService.getCountEmployeeFunction().pipe(catchError(() => of([]))),
      pieClient: this._dasboardService.getCountConsultantByClient().pipe(catchError(() => of([]))),
      pieCommercial: this._dasboardService.getPieCountClientByCommercial().pipe(catchError(() => of([]))),
      histoAgency: this._dasboardService.getCountEmployeeByAgency().pipe(catchError(() => of([]))),
      histoConsAgency: this._dasboardService.getCountConsultantByAgency().pipe(catchError(() => of([]))),
      barSkills: this._dasboardService.getCountConsultantBySkills().pipe(catchError(() => of([]))),
      certifTech: this._dasboardService.getCountCertificationsByTechnology().pipe(catchError(() => of([])))
    }).subscribe({
      next: (results: any) => {
        console.log('[Dashboard] KPI responses', results);
        this.employeeAndAgencyAndClientCount = results.summary ? results.summary : [];

        this.processPieCountEmployeeFunction(results.pieFunction);
        this.processPieCountConsultantByClient(results.pieClient);
        this.processPieCountClientByCommercial(results.pieCommercial);
        this.processHistoCountEmployeeByAgency(results.histoAgency);
        this.processHistoCountConsultantByAgency(results.histoConsAgency);
        this.processBarCountConsultantBySkills(results.barSkills);
        this.processHistoCountCertificationsByTechnology(results.certifTech);
        
        this.isLoadingDashboard = false;
        this.isRefreshingDashboard = false;
        this.lastUpdated = new Date();
      },
      error: (e) => {
        console.error('[Dashboard] Error loading dashboard data', e);
        this.isLoadingDashboard = false;
        this.isRefreshingDashboard = false;
      }
    });
  }

  getEmployeeAndAgencyAndClientCount() {
    this.loadDashboardData('manual-refresh-summary');
  }



  /* Pie chart */

  getPieCountEmployeeFunction() {
    this._dasboardService.getCountEmployeeFunction().subscribe({
      next: (resp: any) => {
        this.processPieCountEmployeeFunction(resp);
      },
      error: (e) => {}
    });
  }

  processPieCountEmployeeFunction(resp: any) {
    if (resp.length > 0) {
      let total = 0;
      const chartDatas: any[] = [];
      resp.forEach((item: any) => {
        total = total + parseInt(item.count);
        chartDatas.push({
          name: item.name,
          y: parseInt(item.count),
          dataLabels: {
            distance: 5,
            alignTo: 'plotEdges',
            connectorShape: 'crookedLine',
            crookDistance: '50%',
            style: {
              textOutline: false,
              elipsis: true,
            },
            format: `<b>${item.count ? item.count : 0} ({point.percentage:.1f}%)</b>`,
          },
        });
      });
      this.totalEmployeesByFunctionPieOptions = {
        ...this.totalEmployeesByFunctionPieOptions,
        series: [{ type: 'pie', data: chartDatas.length > 0 ? chartDatas : [] }]
      };
    } 
    setTimeout(() => this.updateEmployeesByFunction = true, 0);
  }


  getPieCountConsultantByClient() {
    this._dasboardService.getCountConsultantByClient().subscribe({
      next: (resp: any) => {
        this.processPieCountConsultantByClient(resp);
      },
      error: (e) => {}
    });
  }

  processPieCountConsultantByClient(resp: any) {
    if (resp.length > 0) {
      let total = 0;
      const chartDatas: any[] = [];
      resp.forEach((item: any) => {
        total = total + parseInt(item.count);
        chartDatas.push({
          name: item.name,
          y: parseInt(item.count),
          dataLabels: {
            distance: 5,
            alignTo: 'plotEdges',
            connectorShape: 'crookedLine',
            crookDistance: '50%',
            style: {
              textOutline: false,
              elipsis: true,
            },
            format: `<b>${item.count ? item.count : 0} ({point.percentage:.1f}%)</b>`,
          },
        });
      });
      this.totalConsultantByClientPieOptions = {
        ...this.totalConsultantByClientPieOptions,
        series: [{ type: 'pie', data: chartDatas.length > 0 ? chartDatas : [] }]
      };
    } else {
      this.totalConsultantByClientPieOptions = new PipeChartOptions().optionsConfig;
    }
    setTimeout(() => this.updateConsultantByClient = true, 0);
  }


  getPieCountClientByCommercial() {
    this._dasboardService.getPieCountClientByCommercial().subscribe({
      next: (resp: any) => {
        this.processPieCountClientByCommercial(resp);
      },
      error: (e) => {}
    });
  }

  processPieCountClientByCommercial(resp: any) {
    if (resp.length > 0) {
      let total = 0;
      const chartDatas: any[] = [];
      resp.forEach((item: any) => {
        total = total + parseInt(item.count);
        chartDatas.push({
          name: item.name,
          y: parseInt(item.count),
          dataLabels: {
            distance: 5,
            alignTo: 'plotEdges',
            connectorShape: 'crookedLine',
            crookDistance: '50%',
            style: {
              textOutline: false,
              elipsis: true,
            },
            format: `<b>${item.count ? item.count : 0} ({point.percentage:.1f}%)</b>`,
          },
        });
      });
      this.totalCommerciauxByClientPieOptions = {
        ...this.totalCommerciauxByClientPieOptions,
        series: [{ type: 'pie', data: chartDatas.length > 0 ? chartDatas : [] }]
      };
    } else {
      this.totalCommerciauxByClientPieOptions = new PipeChartOptions().optionsConfig;
    }
    setTimeout(() => this.updateCommerciauxByClient = true, 0);
  }


  getBarCountConsultantBySkills() {
    this._dasboardService.getCountConsultantBySkills().subscribe({
      next: (resp: any) => {
        this.processBarCountConsultantBySkills(resp);
      },
      error: (e) => {}
    });
  }

  processBarCountConsultantBySkills(resp: any) {
    if (resp.length > 0) {
      var total = 0;
      var index = 0;
      const chartDatas: any[] = [];
      const _categories: any[] = [];
      let xAxis: any;
      let serieDatas: any = {
        type: 'bar',
        name: '',
        data: []
      };
      resp.forEach((item: any) => {
        total = total + parseInt(item.count);
        index++;
        _categories.push(item.name);
        chartDatas.push({
          name: item.name,
          y: parseInt(item.count),
          color: item.color
        });
      });
      xAxis = {
        type: 'category',
        title: { text: '' },
        categories: _categories,
        min: 0,
        max: 10,
        scrollbar: { enabled: true },
      };
      serieDatas.data = chartDatas;
      this.totalConsultantBySkillsBarOptions = {
        ...this.totalConsultantBySkillsBarOptions,
        xAxis: xAxis,
        series: [serieDatas]
      };
    } else {
      this.totalConsultantBySkillsBarOptions = new BarChartOptions().optionsConfig;
    } 
    setTimeout(() => this.updateConsultantBySkills = true, 0);
  }

  /* Histogram chart */

  getHistoCountEmployeeByAgency() {
    this._dasboardService.getCountEmployeeByAgency().subscribe({
      next: (resp: any) => {
        this.processHistoCountEmployeeByAgency(resp);
      },
      error: (e) => {}
    });
  }

  processHistoCountEmployeeByAgency(resp: any) {
    if (resp.length > 0) {
      var total = 0;
      var index = 0;
      const chartDatas: any[] = [];
      resp.forEach((item: any) => {
        total = total + parseInt(item.count);
        index++;
        chartDatas.push({
          name: item.name,
          data: [{
            y: parseInt(item.count),
            dataLabels: {
              enabled: true,
              borderColor: '#000',
              borderWidth: 1,
              useHTML: true,
              backgroundColor: 'auto',
              color: '#fff',
              fontSize: '1.7rem',
              borderRadius: '2px',
              style: {
                lineHeight: '1',
                height: '10px',
                width: '20px',
              },
              y: -25,
            },
          }],
          type: 'column',
          zIndex: index
        });
      });
      this.totalEmployeesByAgencyHistogramOptions = {
        ...this.totalEmployeesByAgencyHistogramOptions,
        series: chartDatas ? chartDatas : []
      };
    } else {
      this.totalEmployeesByAgencyHistogramOptions = new HistogramChartOptions().optionsConfig;
    } 
    setTimeout(() => this.updateEmployeesByAgency = true, 0);
  }

  getHistoCountConsultantByAgency() {
    this._dasboardService.getCountConsultantByAgency().subscribe({
      next: (resp: any) => {
        this.processHistoCountConsultantByAgency(resp);
      },
      error: (e) => {}
    });
  }

  processHistoCountConsultantByAgency(resp: any) {
    if (resp.length > 0) {
      var total = 0;
      var index = 0;
      const chartDatas: any[] = [];
      resp.forEach((item: any) => {
        total = total + parseInt(item.count);
        index++;
        chartDatas.push({
          name: item.name,
          data: [{
            y: parseInt(item.count),
            dataLabels: {
              enabled: true,
              borderColor: '#000',
              borderWidth: 1,
              useHTML: true,
              backgroundColor: 'auto',
              color: '#fff',
              fontSize: '1.7rem',
              borderRadius: '2px',
              style: {
                lineHeight: '1',
                height: '10px',
                width: '20px',
              },
              y: -25,
            },
          }],
          type: 'column',
          zIndex: index
        });
      });
      this.totalConsultantByAgencyHistogramOptions = {
        ...this.totalConsultantByAgencyHistogramOptions,
        series: chartDatas ? chartDatas : []
      };
    } else {
      this.totalConsultantByAgencyHistogramOptions = new HistogramChartOptions().optionsConfig;
    } 
    setTimeout(() => this.updateConsultantByAgency = true, 0);
  }

  getHistoCountCertificationsByTechnology() {
    this._dasboardService.getCountCertificationsByTechnology().subscribe({
      next: (resp: any) => {
        this.processHistoCountCertificationsByTechnology(resp);
      },
      error: (e) => {}
    });
  }

  processHistoCountCertificationsByTechnology(resp: any) {
    if (resp && resp.length > 0) {
      var index = 0;
      const chartDatas: any[] = [];
      resp.forEach((item: any) => {
        index++;
        chartDatas.push({
          name: item.name,
          data: [{
            y: parseInt(item.count),
            dataLabels: {
              enabled: true,
              borderColor: '#000',
              borderWidth: 1,
              useHTML: true,
              backgroundColor: 'auto',
              color: '#fff',
              fontSize: '1.7rem',
              borderRadius: '2px',
              style: {
                lineHeight: '1',
                height: '10px',
                width: '20px',
              },
              y: -25,
            },
          }],
          type: 'column',
          zIndex: index
        });
      });
      this.totalCertificationsByTechnologyHistogramOptions = {
        ...this.totalCertificationsByTechnologyHistogramOptions,
        series: chartDatas ? chartDatas : []
      };
    } else {
      this.totalCertificationsByTechnologyHistogramOptions = {
        ...new HistogramChartOptions().optionsConfig,
        title: { text: 'Aucune certification trouvée' },
        series: []
      };
    }
    setTimeout(() => this.updateCertificationsByTechnology = true, 0);
  }










  // UpdateChartView
  updatePieChart(chartOption: Highcharts.Options, respService: any) {
    if (respService.length > 0) {
      let total = 0;
      const chartDatas: any[] = [];
      respService.forEach((item: any) => {
        total = total + parseInt(item.count);
        chartDatas.push({
          name: item.name,
          y: parseInt(item.count),
        });
      });
      if (
        chartOption.series &&
        chartOption.series[0].type === 'pie'
      ) {
        // Vide la serie avant utilisation
        chartOption.series[0].data = [];
        chartOption.series[0].data = chartDatas.length > 0 ? chartDatas : [];
      }
    }
    this.updateEmployeesByFunction = true;
    this.updateConsultantByClient = true;
  }


  updateColumnChart(chartOption: Highcharts.Options, respService: any) {
    if (respService.length > 0) {
      var total = 0;
      var index = 0;
      const chartDatas: any[] = [];
      respService.forEach((item: any) => {
        total = total + parseInt(item.count);
        index++;
        chartDatas.push({
          name: item.name,
          data: [{
            y: parseInt(item.count),

            dataLabels: {
              enabled: true,
              borderColor: '#000',
              borderWidth: 1,
              useHTML: true,
              backgroundColor: 'auto',
              color: '#fff',
              fontSize: '1.7rem',
              borderRadius: '2px',
              style: {
                lineHeight: '1',
                height: '10px',
                width: '20px',
              },
              y: -25,
            },

          }],
          type: 'column',
          zIndex: index
        });
      });
      // Vide la serie avant utilisation
      chartOption.series = [];
      chartOption.series = chartDatas ? chartDatas : [];
    }
    this.updateEmployeesByAgency = true;
  }



}
