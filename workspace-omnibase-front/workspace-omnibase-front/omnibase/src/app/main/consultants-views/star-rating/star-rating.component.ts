import {Component, EventEmitter, Input, OnInit, Output} from '@angular/core';
import {MatSnackBar as MatSnackBar} from "@angular/material/snack-bar";

@Component({
    selector: 'app-star-rating',
    templateUrl: './star-rating.component.html',
    styleUrls: ['./star-rating.component.scss'],
    standalone: false
})
export class StarRatingComponent implements OnInit {

  @Input()
  rating: number = 3;
  @Input()
  starCount: number = 5;
  @Input()
  color: string = 'accent';
  @Output()
  ratingUpdated = new EventEmitter();

  constructor(private snackBar: MatSnackBar) { }

  ngOnInit(): void {
  }

  onClick(rating:number) {
    this.snackBar.open('You rated ' + rating + ' / ' + 3, '', {
      duration: 2000
    });
    this.ratingUpdated.emit(rating);
    return false;
  }

  showIcon(rating: number, index:number) {
    if (rating >= index + 1) {
      return 'star';
    } else {
      return 'star_border';
    }
  }

  counter(i: number) {
    return new Array(i);
  }


}

