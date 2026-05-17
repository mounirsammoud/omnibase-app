import { DatePipe } from "@angular/common";
import { Pipe, PipeTransform } from "@angular/core";
import { AbstractControl } from "@angular/forms";

@Pipe({
    name: 'dateFormat',
    standalone: false
})

export class DateFormatPipe implements PipeTransform {

  
  transform(control: AbstractControl): string {
    if (control.value instanceof Date) {
      const datePipe = new DatePipe('fr');
      return datePipe.transform(control.value, 'dd/MM/yyyy') || '';
    }
    return '';
  }
  
}

