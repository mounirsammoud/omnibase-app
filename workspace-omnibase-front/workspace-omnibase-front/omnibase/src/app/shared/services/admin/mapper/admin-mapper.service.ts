import { Injectable } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';

@Injectable({
  providedIn: 'root'
})
export class AdminFormGroupMapperService {

  constructor(private fb: FormBuilder) { }


  /** Permission */

  // Instanciate to FormGroup
  formGroupMapperPermission(): FormGroup {
    return new FormGroup({
      id: new FormControl(""),
      name: new FormControl('', [Validators.required]),
    });
  }

  // Map cellValue to FormGroup
  mapCellToFormGroupPermission(cellValue: any): FormGroup {
    return this.fb.group({
      // Définissez ici les champs du FormGroup en fonction de la structure de vos données
      id: [cellValue.id],
      name: [cellValue.name]
    });
  }

  /** Skill */

  // Instanciate to FormGroup
  formGroupMapperSkill(): FormGroup {
    return new FormGroup({
      id: new FormControl(""),
      color: new FormControl('', [Validators.required]),
      name: new FormControl('', [Validators.required]),
    });
  }

  // Map cellValue to FormGroup
  mapCellToFormGroupSkill(cellValue: any): FormGroup {
    return this.fb.group({
      // Définissez ici les champs du FormGroup en fonction de la structure de vos données
      id: [cellValue.id],
      color: [cellValue.color],
      name: [cellValue.name]
    });
  }


  /** Permission */

  // Instanciate to FormGroup
  formGroupMapperFonctions(): FormGroup {
    return new FormGroup({
      id: new FormControl(""),
      code: new FormControl('', [Validators.required]),
      name: new FormControl('', [Validators.required]),
    });
  }

  // Map cellValue to FormGroup
  mapCellToFormGroupFonctions(cellValue: any): FormGroup {
    return this.fb.group({
      // Définissez ici les champs du FormGroup en fonction de la structure de vos données
      id: [cellValue.id],
      code: [cellValue.code],
      name: [cellValue.name]
    });
  }


  /** Agency */

  // Instanciate to FormGroup
  formGroupMapperAgency(): FormGroup {
    return new FormGroup({
      id: new FormControl(""),
      name: new FormControl('', [Validators.required]),
      address: new FormControl('', [Validators.required]),
      portable: new FormControl('', [Validators.required]),
    });
  }

  // Map cellValue to FormGroup
  mapCellToFormGroupAgency(cellValue: any): FormGroup {
    return this.fb.group({
      // Définissez ici les champs du FormGroup en fonction de la structure de vos données
      id: [cellValue.id],
      name: [cellValue.name],
      address: [cellValue.address],
      portable: [cellValue.portable]
    });
  }
}

