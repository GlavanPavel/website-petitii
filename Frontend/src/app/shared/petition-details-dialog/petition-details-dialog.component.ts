import { Component, OnInit } from '@angular/core';
import { Inject } from '@angular/core';
import { MAT_DIALOG_DATA } from '@angular/material/dialog';
import { MatProgressBar } from "@angular/material/progress-bar";
import { MatIcon } from '@angular/material/icon';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { PetitionService } from '../../services/petition.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-petition-details-dialog',
  imports: [CommonModule, MatProgressBar, MatIcon, ReactiveFormsModule],
  templateUrl: './petition-details-dialog.component.html',
  styleUrl: './petition-details-dialog.component.css'
})
export class PetitionDetailsDialogComponent implements OnInit {

  signForm!: FormGroup;

  constructor(@Inject(MAT_DIALOG_DATA) public data: any,
              private formBuilder: FormBuilder,
              private petitionService: PetitionService) {}

  ngOnInit(): void{
    this.signForm = this.formBuilder.group({
    firstName: ['', Validators.required, Validators.minLength(2)],
    lastName: ['', Validators.required, Validators.minLength(2)],
    email: ['', [Validators.required, Validators.minLength(2)]],
    phone: ['', [Validators.required, Validators.min(10)]]
    }); 
  }

  onSubmit(): void {}
}
