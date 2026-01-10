import { Component, OnInit } from '@angular/core';
import { Observable } from 'rxjs';
import { AuthService, UserPayload } from '../../services/auth.service';
import { PetitionService } from '../../services/petition.service'; // Importăm serviciul tău
import { PetitionResponse } from '../../services/models/petition.model'; // Importăm modelul

@Component({
  selector: 'app-user-dashboard-page',
  standalone: false,
  templateUrl: './user-dashboard-page.component.html',
  styleUrl: './user-dashboard-page.component.css',
})
export class UserDashboardPageComponent implements OnInit {
  currentUser$: Observable<UserPayload | null>;

  signedPetitions: PetitionResponse[] = [];
  isLoadingActivity: boolean = false;

  constructor(
    private authService: AuthService,
    private petitionService: PetitionService
  ) {
    this.currentUser$ = this.authService.currentUser$;
  }

  ngOnInit(): void {
    this.currentUser$.subscribe((user) => {
      if (user && user.id) {
        this.fetchSignedPetitions(user.id);
      }
    });
  }

  fetchSignedPetitions(userId: number) {
    this.isLoadingActivity = true;

    this.petitionService.getSignedPetitions(userId).subscribe({
      next: (data) => {
        this.signedPetitions = data;
        this.isLoadingActivity = false;
      },
      error: (err) => {
        console.error('Error fetching activity:', err);
        this.isLoadingActivity = false;
      },
    });
  }
}
