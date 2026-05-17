export class CertificationDto {
  id?: number;
  nom!: string;
  organisme?: string;
  dateObtention?: string;
  dateExpiration?: string;
  statut?: string;
  consultantId?: number;
  consultantFullName?: string;
  formationId?: number;
  formationTitre?: string;
  fichier?: string;
  createdAt?: string;
  updatedAt?: string;
  isDeleted?: boolean;
}

export class CertificationFromFormationDto {
  formationId!: number;
  consultantId!: number;
  nom!: string;
  organisme?: string;
  dateObtention?: string;
  dateExpiration?: string;
  statut?: string;
}

export const STATUT_CERTIFICATION_OPTIONS = [
  { value: 'VALIDE', label: 'Valide' },
  { value: 'EXPIREE', label: 'Expirée' },
  { value: 'EN_ATTENTE', label: 'En attente' },
  { value: 'ANNULEE', label: 'Annulée' },
];
