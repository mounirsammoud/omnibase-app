import { Injectable } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, Validators } from '@angular/forms';

@Injectable({
  providedIn: 'root'
})
export class EventFormGroupMapperService {

  constructor(private fb: FormBuilder) { }


  // Instanciate to FormGroup
  formGroupMapper(): FormGroup {
    return new FormGroup({
      id: new FormControl(""),
      origin: new FormControl(''),
      name: new FormControl('', [Validators.required]),
      address: new FormControl('', [Validators.required]),
      dateEvent: new FormControl('', [Validators.required]),
      numberOfParticipant: new FormControl(''),
      eventTypeId: new FormControl('', [Validators.required]),
      eventTypeName: new FormControl(''),
    });
  }

  // Map cellValue to FormGroup
  mapCellToFormGroup(cellValue: any): FormGroup {
    return this.fb.group({
      id: [cellValue.id],
      origin: [cellValue.origin],
      name: [cellValue.name],
      address: [cellValue.address],
      dateEvent: [cellValue.dateEvent],
      numberOfParticipant: [cellValue.numberOfParticipant],
      description: [cellValue.description],
      eventTypeId: [cellValue.eventTypeId],
      eventTypeName: [cellValue.eventTypeName]
      // ...
    });
  }



}

