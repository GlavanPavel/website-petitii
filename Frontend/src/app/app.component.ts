import { Component } from '@angular/core';
import { RouterOutlet, RouterLinkActive } from '@angular/router';
import { AuthService, UserPayload } from './services/auth.service';
import { Observable } from 'rxjs';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-root',
  standalone: false,
  templateUrl: './app.component.html',
  styleUrl: './app.component.css',
})
export class AppComponent {
  title = 'Frontend';

  currentUser$: Observable<UserPayload | null>;

  showUserDetails: boolean = false;

  constructor(private authService: AuthService) {
    this.currentUser$ = this.authService.currentUser$;
  }

  toggleUserMenu() {
    this.showUserDetails = !this.showUserDetails;
  }

  logout() {
    this.showUserDetails = false;
    this.authService.logout();
  }
}
