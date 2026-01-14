import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { PetitionState } from '../../services/models/petition.model';
import { PetitionService } from '../../services/petition.service';
import { ToastrService } from 'ngx-toastr';
import { Router } from '@angular/router';

@Component({
  selector: 'app-create-petition-page',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './create-petition-page.component.html',
  styleUrl: './create-petition-page.component.css'
})

export class CreatePetitionPageComponent implements OnInit{

  petitionForm!: FormGroup;

  constructor(private formBuilder: FormBuilder,
              private petitionService: PetitionService,
              private tsotr: ToastrService,
              private router: Router
  ) {}
  
  ngOnInit(): void{
    this.petitionForm = this.formBuilder.group({
    title: ['', Validators.minLength(2)],
    category: ['', Validators.required],
    description: ['', [Validators.required, Validators.minLength(20)]],
    goal: [100, [Validators.required, Validators.min(1)]],
    expirationDate: ['', Validators.required]
    }); 
  }
  
  onSubmit(): void {
    if (this.petitionForm.valid){
      const petitionData = {
        ...this.petitionForm.value,
        creation_date: new Date(),
        state: PetitionState.COMPLETED,
        count: 0
      };
    console.log('Trimite catre backend:', petitionData);

    this.petitionService.createPetition(petitionData).subscribe({
      next: (response) => {
        this.tsotr.success('Your petition has been sent to review');
        this.router.navigate(['/']);

        console.log('Petitia s-a creat cu succes!', response);
      },

      error: (err) =>{
        console.error('Eroare la creare petitiei: ', err);
        alert('Something went wrong. Try again.');
      }
    });
  }
    else{
      alert('This petition is not valid');
    }
  }

}

