export class FormationDto {
  id?: number;
  titre!: string;
  description?: string;
  organisme?: string;
  lieu?: string;
  dateDebut?: string;
  dateFin?: string;
  typeFormation?: string;
  statut?: string;
  createdAt?: string;
  updatedAt?: string;
  isDeleted?: boolean;
  participantIds?: number[];
  participants?: ParticipantDto[];
}

export class ParticipantDto {
  id!: number;
  fullName!: string;
  email?: string;
}

export const TYPE_FORMATION_OPTIONS = [
  { value: 'INTERNE', label: 'Interne' },
  { value: 'EXTERNE', label: 'Externe' },
  { value: 'EN_LIGNE', label: 'En ligne' },
  { value: 'PRESENTIEL', label: 'Présentiel' },
];

export const STATUT_FORMATION_OPTIONS = [
  { value: 'PLANIFIEE', label: 'Planifiée' },
  { value: 'EN_COURS', label: 'En cours' },
  { value: 'TERMINEE', label: 'Terminée' },
  { value: 'ANNULEE', label: 'Annulée' },
];
