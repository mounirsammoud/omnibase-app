import { AfterViewInit, Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { Router } from '@angular/router';
import { CertificationDto, STATUT_CERTIFICATION_OPTIONS } from 'src/app/shared/models/certification/certification-dto';
import { CertificationService } from 'src/app/shared/services/certification/certification.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { CertificationCreateViewComponent } from '../certification-create-view/certification-create-view.component';

@Component({
  selector: 'app-certification-list-view',
  templateUrl: './certification-list-view.component.html',
  styleUrls: ['./certification-list-view.component.css'],
  standalone: false
})
export class CertificationListViewComponent implements OnInit, AfterViewInit {

  dataSource: MatTableDataSource<CertificationDto> = new MatTableDataSource<CertificationDto>([]);
  isGlobalLoading = false;
  displayedColumns: string[] = ['nom', 'organisme', 'consultantFullName', 'dateObtention', 'dateExpiration', 'statut', 'formationTitre', 'actions'];
  statutOptions = STATUT_CERTIFICATION_OPTIONS;
  selectedStatut: string = '';
  searchText: string = '';

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(
    private certificationService: CertificationService,
    private dialog: MatDialog,
    private notifyService: NotifyService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadCertifications();
  }

  ngAfterViewInit(): void {
    this.dataSource.paginator = this.paginator;
    this.dataSource.sort = this.sort;
  }

  loadCertifications(): void {
    this.isGlobalLoading = true;
    this.certificationService.getAll().subscribe({
      next: (resp) => {
        this.dataSource = new MatTableDataSource<CertificationDto>(resp ?? []);
        this.dataSource.paginator = this.paginator;
        this.dataSource.sort = this.sort;
        this.dataSource.filterPredicate = this.createFilter();
        this.isGlobalLoading = false;
      },
      error: () => { this.isGlobalLoading = false; }
    });
  }

  createFilter(): (data: CertificationDto, filter: string) => boolean {
    return (data: CertificationDto, filter: string): boolean => {
      const searchTerms = JSON.parse(filter);
      const isStatutMatch = Boolean(searchTerms.statut ? data.statut === searchTerms.statut : true);
      const isSearchMatch = Boolean(searchTerms.search ? 
        (data.nom?.toLowerCase().includes(searchTerms.search) || 
         data.organisme?.toLowerCase().includes(searchTerms.search) ||
         data.consultantFullName?.toLowerCase().includes(searchTerms.search)) : true);
      return isStatutMatch && isSearchMatch;
    };
  }

  onAdd(): void {
    const dialogRef = this.dialog.open(CertificationCreateViewComponent, {
      width: '700px',
      maxHeight: '90vh',
      data: {},
      panelClass: 'custom-modalbox'
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        this.loadCertifications();
      }
    });
  }

  onEdit(element: CertificationDto): void {
    const dialogRef = this.dialog.open(CertificationCreateViewComponent, {
      width: '700px',
      maxHeight: '90vh',
      data: { certification: element },
      panelClass: 'custom-modalbox'
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        this.loadCertifications();
      }
    });
  }

  onView(element: CertificationDto): void {
    this.router.navigate(['/certification', element.id]);
  }

  onDelete(element: CertificationDto): void {
    const dialogRef = this.dialog.open(ConfirmModalComponent, {
      width: '400px',
      height: '165px',
      data: { messageContent: 'Êtes-vous sûr de vouloir supprimer cette certification ?' },
      panelClass: 'custom-modalbox'
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM && element.id) {
        this.certificationService.delete(element.id).subscribe({
          next: () => {
            this.notifyService.openSnackBar(MessageEnum.Success, false);
            this.loadCertifications();
          },
          error: () => {}
        });
      }
    });
  }

  applyFilter(filterValue: string): void {
    this.searchText = filterValue.trim().toLowerCase();
    this.updateFilter();
  }

  applyStatutFilter(statut: string): void {
    this.selectedStatut = statut;
    this.updateFilter();
  }

  updateFilter(): void {
    const filterValue = {
      search: this.searchText,
      statut: this.selectedStatut
    };
    this.dataSource.filter = JSON.stringify(filterValue);
  }

  getStatutLabel(value: string | undefined): string {
    const map: Record<string, string> = {
      VALIDE: 'Valide', EXPIREE: 'Expirée', EN_ATTENTE: 'En attente', ANNULEE: 'Annulée'
    };
    return value ? (map[value] ?? value) : '-';
  }

  getStatutColor(statut: string | undefined): string {
    const map: Record<string, string> = {
      VALIDE: '#3a7d44',
      EXPIREE: '#c0392b',
      EN_ATTENTE: '#e6a817',
      ANNULEE: '#666'
    };
    return statut ? (map[statut] ?? '#666') : '#666';
  }
}
