import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-login-page',
  imports: [CommonModule, FormsModule],
  standalone: false,
  templateUrl: './login-page.component.html',
  styleUrl: './login-page.component.css'

  
})
export class LoginPageComponent {

  email = '';
  parola = '';
  modCurent = 'login'; // 'login' sau 'register'

  schimbaModul(modNou: string){
    this.modCurent = modNou;
  }

  submitFormular(){
    if(this.modCurent === 'login'){
      console.log(`Incercare login cu: ${this.email} / ${this.parola}`);

    }
    else{
      console.log(`Incercare Inregistrare cu: ${this.email} / ${this.parola}`);
    
    }
  }

}
