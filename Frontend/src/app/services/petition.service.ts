import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

import{
  PetitionResponse, 
  PetitionCreateRequest, 
  PetitionUpdateRequest, 
  PetitionFeedbackRequest
} from './models/petition.model';

@Injectable({
    providedIn: 'root'
})

export class PetitionService{
  private apiUrl = 'http://localhost:8079/api/petitions';


  constructor(private http: HttpClient){}

 // GET /api/petitions
  getAllPetitions(filters?: { keyword?: string; category?: string }): Observable<PetitionResponse[]> {
    let params = new HttpParams();
    if (filters?.keyword) params = params.append('keyword', filters.keyword);
    if (filters?.category) params = params.append('category', filters.category);

    return this.http.get<PetitionResponse[]>(this.apiUrl, { params });
  }

  // GET /api/petitions/{id}/details
  getPetitionDetails(id: number): Observable<PetitionResponse> {
    return this.http.get<PetitionResponse>(`${this.apiUrl}/${id}/details`);
  }

  // GET /api/petitions/{id}/signatures
  getPetitionSignatures(id: number): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/${id}/signatures`);
  }

  // GET /api/petitions/{id}/statistics
  getPetitionStatistics(id: number): Observable<any> {
    return this.http.get<any>(`${this.apiUrl}/${id}/statistics`);
  }

  // POST /api/petitions
  createPetition(petition: PetitionCreateRequest): Observable<PetitionResponse> {
    return this.http.post<PetitionResponse>(this.apiUrl, petition);
  }

  // POST /api/petitions/{id}/signatures
  signPetition(id: number): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/${id}/signatures`, {});
  }

  // POST /api/petitions/{id}/feedback
  submitFeedback(id: number, feedback: PetitionFeedbackRequest): Observable<any> {
    return this.http.post<any>(`${this.apiUrl}/${id}/feedback`, feedback);
  }

  // PUT /api/petitions/{id}
  updatePetition(id: number, petition: PetitionUpdateRequest): Observable<PetitionResponse> {
    return this.http.put<PetitionResponse>(`${this.apiUrl}/${id}`, petition);
  }

  // DELETE /api/petitions/{id}
  deletePetition(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  
}




