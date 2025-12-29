import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { LoginRequest, RegisterRequest } from '../../services/models/auth.model';
import { Router } from '@angular/router';


@Component({
  selector: 'app-login-page',
  imports: [CommonModule, FormsModule],
  standalone: true,
  templateUrl: './login-page.component.html',
  styleUrl: './login-page.component.css'

  
})
export class LoginPageComponent {

  modCurent = 'login'; // 'login' sau 'register'

  loginData: LoginRequest = {
    email: '',
    password: ''
  };

  registerData: RegisterRequest = {
    email: '',
    password: '',
    firstName: '',
    lastName: '',
    telephone: ''
  };

  constructor(private authService: AuthService, private router: Router) {}

  schimbaModul(modNou: string){
    this.modCurent = modNou;
  }

  submitFormular(){
    if(this.modCurent === 'login'){
      this.handleLogin();
    }
    else{
      this.handleRegister();
    }
  }

  private handleLogin() {
    this.authService.login(this.loginData).subscribe({
      next: (token) => {
        console.log('Login reusit', token);
        this.router.navigate(['/']); 
      },
      error: (err) => {
        console.error('Login esuat', err);
      }
    });
  }

  private handleRegister() {
    this.authService.register(this.registerData).subscribe({
      next: (response) => {
        console.log('Inregistrare reusita', response);
        this.schimbaModul('login');
      },
      error: (err: any) => {
        console.error('Eroare la inregistrare', err);
      }
    });
  }
}
