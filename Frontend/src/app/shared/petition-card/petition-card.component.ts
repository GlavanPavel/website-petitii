import { Component, Input } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { PetitionDetailsDialogComponent } from '../petition-details-dialog/petition-details-dialog.component';
import { PetitionResponse } from '../../services/models/petition.model';
import { PetitionService } from '../../services/petition.service';

@Component({
  selector: 'app-petition-card',
  standalone: false,
  templateUrl: './petition-card.component.html',
  styleUrl: './petition-card.component.css'
})
export class PetitionCardComponent {

  @Input() petition!: PetitionResponse;

  constructor(private dialog: MatDialog, private petitionService: PetitionService) {}

  openDetailsDialog(){
    this.petitionService.getPetitionSignatures(this.petition.id).subscribe({
      next: (signatures) => {
        const count = signatures?.length ?? 0;

        this.dialog.open(PetitionDetailsDialogComponent, {
          minWidth: '80vw',
          maxHeight: '90vh',
          data: {
            id: this.petition.id ,
            title: this.petition.title,
            img: '/img/implicit_petition_picture.jpg',
            category: this.petition.category,
            count,
            goal: this.petition.goal,
            description: this.petition.description,
            expirationDate: this.petition.expirationDate,
            creator: this.petition.creatorName != null ? this.petition.creatorName : 'Unknown',
            creationDate: this.petition.creationDate,
          }
      });
    },
    error: () => {
      this.dialog.open(PetitionDetailsDialogComponent, {
        minWidth: '80vw',
        maxHeight: '90vh',
        data: {
          title: this.petition.title,
          img: '/img/implicit_petition_picture.jpg',
          category: this.petition.category,
          count: 0,
          goal: this.petition.goal,
          description: this.petition.description,
          expirationDate: this.petition.expirationDate,
          creator: 'Creator Name',
          creationDate: this.petition.creationDate,
         }
        });
      }
    });
  }
}
