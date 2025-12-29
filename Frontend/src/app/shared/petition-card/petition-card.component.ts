import { Component } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { PetitionDetailsDialogComponent } from '../petition-details-dialog/petition-details-dialog.component';

@Component({
  selector: 'app-petition-card',
  standalone: false,
  templateUrl: './petition-card.component.html',
  styleUrl: './petition-card.component.css'
})
export class PetitionCardComponent {
  constructor(private dialog: MatDialog) {}

  openDetailsDialog(){
    this.dialog.open(PetitionDetailsDialogComponent, {
      minWidth: '80vw',
      maxHeight: '90vh',
      data: {
        title: 'Title Title Title Title Title Title',
        img: '/img/implicit_petition_picture.jpg',
        category: 'Category Name',
        count: 20,
        goal: 100,
        description: 'Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.',
        expirationDate: '01-01-2026',
        creator: 'Creator Name',
        creationDate: '01-01-2025',
      }
    })
  }
}
