import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";
import {environment} from "../../../environments/environment";

@Injectable({
  providedIn: 'root'
})

/**
 * IncomeService is a service that is responsible for communicating with the backend api
 * by sending IncomeReport and IncomeStream data for saving, retrieving, and deleting CRUD Operations.
 * Uses Angular HttpClient to make http get and post requests
 */
export class IncomeService {

  // links to the backend url api endpoints
  private saveAsIncomeReportApiUrl = `${environment.API_BASE_URL}/income/saveasreport`;
  private saveIncomeReportApiUrl = `${environment.API_BASE_URL}/income/savereport`;
  private getIncomeReportsApiUrl = `${environment.API_BASE_URL}/income/getallreports`;
  private getIncomeReportApiUrl = `${environment.API_BASE_URL}/income/getreport`;
  private deleteIncomeReportApiUrl = `${environment.API_BASE_URL}/income/deletereport`;

  private getIncomeCategoriesApiUrl = `${environment.API_BASE_URL}/income/getcategories`;
  constructor(private http: HttpClient) { }


  // HTTP POST AND GET METHODS ARE BELOW

  saveAsIncomeReportData(reportData: any): Observable<any> {
      return this.http.post(`${this.saveAsIncomeReportApiUrl}`, reportData, {withCredentials: true});
  }

  saveIncomeReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.saveIncomeReportApiUrl}`, reportData, {withCredentials: true});
  }

  deleteIncomeReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.deleteIncomeReportApiUrl}`, reportData, {withCredentials: true});
  }

  getIncomeReports(): Observable<any> {
    return this.http.get(`${this.getIncomeReportsApiUrl}`, {withCredentials: true});
  }

  getIncomeReport(id: number): Observable<any> {
    return this.http.get(`${this.getIncomeReportApiUrl}/${id}`, {withCredentials: true})
  }

  getIncomeCategories(): Observable<any> {
    return this.http.get(`${this.getIncomeCategoriesApiUrl}`, {withCredentials: true})
  }
}
