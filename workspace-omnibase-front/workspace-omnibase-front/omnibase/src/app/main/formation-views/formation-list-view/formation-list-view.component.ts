import { AfterViewInit, Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource } from '@angular/material/table';
import { Router } from '@angular/router';
import { FormationDto, STATUT_FORMATION_OPTIONS } from 'src/app/shared/models/formation/formation-dto';
import { FormationService } from 'src/app/shared/services/formation/formation.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { FormationCreateViewComponent } from '../formation-create-view/formation-create-view.component';

@Component({
  selector: 'app-formation-list-view',
  templateUrl: './formation-list-view.component.html',
  styleUrls: ['./formation-list-view.component.css'],
  standalone: false
})
export class FormationListViewComponent implements OnInit, AfterViewInit {

  dataSource: MatTableDataSource<FormationDto> = new MatTableDataSource<FormationDto>([]);
  isGlobalLoading = false;

  displayedColumns: string[] = ['titre', 'organisme', 'dateDebut', 'dateFin', 'typeFormation', 'statut', 'actions'];
  statutOptions = STATUT_FORMATION_OPTIONS;
  selectedStatut: string = '';
  searchText: string = '';

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(
    private formationService: FormationService,
    private dialog: MatDialog,
    private notifyService: NotifyService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadFormations();
  }

  ngAfterViewInit(): void {
    this.dataSource.paginator = this.paginator;
    this.dataSource.sort = this.sort;
  }

  loadFormations(): void {
    this.isGlobalLoading = true;
    this.formationService.getAll().subscribe({
      next: (resp) => {
        this.dataSource = new MatTableDataSource<FormationDto>(resp ?? []);
        this.dataSource.paginator = this.paginator;
        this.dataSource.sort = this.sort;
        this.dataSource.filterPredicate = this.createFilter();
        this.isGlobalLoading = false;
      },
      error: () => { this.isGlobalLoading = false; }
    });
  }

  createFilter(): (data: FormationDto, filter: string) => boolean {
    return (data: FormationDto, filter: string): boolean => {
      const searchTerms = JSON.parse(filter);
      const isStatutMatch = Boolean(searchTerms.statut ? data.statut === searchTerms.statut : true);
      const isSearchMatch = Boolean(searchTerms.search ? 
        (data.titre?.toLowerCase().includes(searchTerms.search) || 
         data.organisme?.toLowerCase().includes(searchTerms.search)) : true);
      return isStatutMatch && isSearchMatch;
    };
  }

  onAdd(): void {
    const dialogRef = this.dialog.open(FormationCreateViewComponent, {
      width: '700px',
      maxHeight: '90vh',
      data: {},
      panelClass: 'custom-modalbox'
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        this.loadFormations();
      }
    });
  }

  onEdit(element: FormationDto): void {
    const dialogRef = this.dialog.open(FormationCreateViewComponent, {
      width: '700px',
      maxHeight: '90vh',
      data: { formation: element },
      panelClass: 'custom-modalbox'
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        this.loadFormations();
      }
    });
  }

  onView(element: FormationDto): void {
    this.router.navigate(['/formation', element.id]);
  }

  onDelete(element: FormationDto): void {
    const dialogRef = this.dialog.open(ConfirmModalComponent, {
      width: '400px',
      height: '165px',
      data: { messageContent: 'Êtes-vous sûr de vouloir supprimer cette formation ?' },
      panelClass: 'custom-modalbox'
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM && element.id) {
        this.formationService.delete(element.id).subscribe({
          next: () => {
            this.notifyService.openSnackBar(MessageEnum.Success, false);
            this.loadFormations();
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

  getTypeLabel(value: string | undefined): string {
    const map: Record<string, string> = {
      INTERNE: 'Interne', EXTERNE: 'Externe', EN_LIGNE: 'En ligne', PRESENTIEL: 'Présentiel'
    };
    return value ? (map[value] ?? value) : '-';
  }

  getStatutLabel(value: string | undefined): string {
    const map: Record<string, string> = {
      PLANIFIEE: 'Planifiée', EN_COURS: 'En cours', TERMINEE: 'Terminée', ANNULEE: 'Annulée'
    };
    return value ? (map[value] ?? value) : '-';
  }

  getStatutColor(statut: string | undefined): string {
    const map: Record<string, string> = {
      PLANIFIEE: '#445d7b',
      EN_COURS: '#e6a817',
      TERMINEE: '#3a7d44',
      ANNULEE: '#c0392b'
    };
    return statut ? (map[statut] ?? '#666') : '#666';
  }
}
