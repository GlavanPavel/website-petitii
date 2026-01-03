import { Component, OnInit } from '@angular/core';
import { PetitionService } from '../../services/petition.service';
import { PetitionResponse } from '../../services/models/petition.model';

@Component({
  selector: 'app-landing-page',
  standalone: false,
  templateUrl: './landing-page.component.html',
  styleUrl: './landing-page.component.css'
})
export class LandingPageComponent implements OnInit {
  petitions: PetitionResponse[] = [];

  constructor(private petitionService: PetitionService) {}

  ngOnInit(): void {
    this.loadPetitions('recentlyadded');
  }

  changeOrder(orderBy: string): void {
    this.loadPetitions(orderBy);
  }

  private loadPetitions(orderBy: string): void {
    this.petitionService.getAllPetitions({
      orderBy,
      size: 8
    }).subscribe(petitions => {
      this.petitions = petitions
    });
  }

}
