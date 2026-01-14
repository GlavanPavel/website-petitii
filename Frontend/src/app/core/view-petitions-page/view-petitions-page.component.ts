import { Component, OnInit } from '@angular/core';
import { PetitionResponse } from '../../services/models/petition.model';
import { PetitionService } from '../../services/petition.service';
import { FormControl } from '@angular/forms';
import { ToastrService } from 'ngx-toastr';
import { Page } from '../../services/models/page.model';
import { PetitionState } from '../../services/models/petition.model';

@Component({
  selector: 'app-view-petitions-page',
  standalone: false,
  templateUrl: './view-petitions-page.component.html',
  styleUrl: './view-petitions-page.component.css'
})
export class ViewPetitionsPageComponent implements OnInit {

  petitions: PetitionResponse[] = [];

  keyword = '';
  orderBy = 'recentlyadded';

  page = 0;
  size = 16;
  hasNext = false;

  constructor(private petitionService: PetitionService, private toastr: ToastrService) {}

  ngOnInit(): void {
    this.applyCategories();
    this.loadPetitions();
  }

  selectedCategoriesControl = new FormControl<string[]>([], { nonNullable: true });

  private applyCategories() {
    this.selectedCategoriesControl.valueChanges.subscribe(() => {
      this.page = 0;
      this.loadPetitions();
    });
  }

    loadPetitions() {
    const categories = this.selectedCategoriesControl.value;

    this.petitionService.getAllPetitions({
      keyword: this.keyword || undefined,
      categories: categories.length ? categories : undefined,
      orderBy: this.orderBy,
      page: this.page,
      size: this.size
    }).subscribe({
      next: (pageData: Page<PetitionResponse>) => {
        this.petitions = pageData.content.filter
        (p => p.state === PetitionState.APPROVED);
        
        this.hasNext = !pageData.last; 
        
        console.log(`Total pagini: ${pageData.totalPages}`);
      },
      error: (err) => {
        this.petitions = [];
        this.hasNext = false;
        this.toastr.error('Error getting petitions');
      }
    });
  }


  onSearch() {
    this.page = 0;
    this.loadPetitions();
  }

  clearSearch() {
    this.keyword='';
    this.onSearch();
  }

  onOrderChange(orderBy: string) {
    this.orderBy = orderBy;
    this.page = 0;
    this.loadPetitions();
  }

  nextPage() {
    if(this.hasNext) {
      this.page++;
      this.loadPetitions();
    }
  }

  prevPage() {
    if(this.page > 0) {
      this.page--;
      this.loadPetitions();
    }
  }

}
