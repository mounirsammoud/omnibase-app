import { Pipe, PipeTransform } from '@angular/core';

@Pipe({
  name: 'initials',
  standalone: false
})
export class InitialsPipe implements PipeTransform {
  transform(firstName?: string | null, lastName?: string | null): string {
    const first = firstName?.trim()?.charAt(0)?.toUpperCase() || '';
    const last = lastName?.trim()?.charAt(0)?.toUpperCase() || '';
    return `${first}${last}` || '?';
  }
}
