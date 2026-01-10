import { Component, OnInit } from '@angular/core';
import { Observable } from 'rxjs';
import { AuthService, UserPayload } from '../../services/auth.service';

@Component({
  selector: 'app-user-dashboard-page',
  standalone: false,
  templateUrl: './user-dashboard-page.component.html',
  styleUrl: './user-dashboard-page.component.css',
})
export class UserDashboardPageComponent implements OnInit {
  currentUser$: Observable<UserPayload | null>;

  constructor(private authService: AuthService) {
    this.currentUser$ = this.authService.currentUser$;
  }

  ngOnInit(): void {}
}
