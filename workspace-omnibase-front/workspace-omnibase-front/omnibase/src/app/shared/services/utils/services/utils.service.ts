import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class UtilsService {

  constructor() { }


  /* Css Style Color */


  // getPrimaryColor
  public getPrimaryColor(): string {
    const rootStyles = getComputedStyle(document.documentElement);
    return rootStyles.getPropertyValue('--omnibase-primary');
  }

  // getWhiteColor
  public getWhiteColor(): string {
    const rootStyles = getComputedStyle(document.documentElement);
    return rootStyles.getPropertyValue('--omnibase-white');
  }

  // get error color
  public getErrorColor(): string {
    const rootStyles = getComputedStyle(document.documentElement);
    return rootStyles.getPropertyValue('--omnibase-error');
  }


  // get orange color
  public getOrangeColor(): string {
    const rootStyles = getComputedStyle(document.documentElement);
    return rootStyles.getPropertyValue('--omnibase-orange');
  }

  // get bule dark color
  public getBlueDarkColor(): string {
    const rootStyles = getComputedStyle(document.documentElement);
    return rootStyles.getPropertyValue('--omnibase-blue-dark');
  }

  // get bule dark color
  public getBlueViloletColor(): string {
    const rootStyles = getComputedStyle(document.documentElement);
    return rootStyles.getPropertyValue('--omnibase-bleu-violet');
  }

  // get bule dark color
  public getBlueColor(): string {
    const rootStyles = getComputedStyle(document.documentElement);
    return rootStyles.getPropertyValue('--omnibase-blue-color');
  }


}

