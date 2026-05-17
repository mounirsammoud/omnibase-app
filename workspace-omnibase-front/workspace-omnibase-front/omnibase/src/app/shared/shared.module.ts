import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { InitialsPipe } from './pipes/initials.pipe';
import { DateFormatPipe } from './pipes/date-format-pipe';

@NgModule({
  declarations: [
    InitialsPipe,
    DateFormatPipe
  ],
  imports: [
    CommonModule
  ],
  exports: [
    InitialsPipe,
    DateFormatPipe,
    CommonModule
  ]
})
export class SharedModule { }
