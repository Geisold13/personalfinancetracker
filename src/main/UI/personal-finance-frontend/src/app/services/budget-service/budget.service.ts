import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";
import {environment} from "../../../environments/environment";

@Injectable({
  providedIn: 'root'
})

/**
 * BudgetService is a service that is responsible for communicating with the backend api
 * by sending BudgetReport and BudgetStream data for saving, retrieving, and deleting CRUD Operations.
 * Uses Angular HttpClient to make http get and post requests
 */
export class BudgetService {

  // links to the backend url api endpoints
  private saveAsBudgetReportApiUrl = `${environment.API_BASE_URL}/budget/saveasreport`;
  private saveBudgetReportApiUrl = `${environment.API_BASE_URL}/budget/savereport`;
  private getBudgetReportsApiUrl = `${environment.API_BASE_URL}/budget/getallreports`;
  private getBudgetReportApiUrl = `${environment.API_BASE_URL}/budget/getreport`;
  private deleteBudgetReportApiUrl = `${environment.API_BASE_URL}/budget/deletereport`;

  private getBudgetCategoriesApiUrl = `${environment.API_BASE_URL}/budget/getcategories`;
  constructor(private http: HttpClient) { }

  // HTTP POST AND GET METHODS ARE BELOW

  saveAsBudgetReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.saveAsBudgetReportApiUrl}`, reportData, {withCredentials: true});
  }

  saveBudgetReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.saveBudgetReportApiUrl}`, reportData, {withCredentials: true});
  }

  deleteBudgetReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.deleteBudgetReportApiUrl}`, reportData, {withCredentials: true});
  }

  getBudgetReports(): Observable<any> {
    return this.http.get(`${this.getBudgetReportsApiUrl}`, {withCredentials: true});
  }

  getBudgetReport(id: number): Observable<any> {
    return this.http.get(`${this.getBudgetReportApiUrl}/${id}`, {withCredentials: true})
  }

  getBudgetCategories(): Observable<any> {
    return this.http.get(`${this.getBudgetCategoriesApiUrl}`, {withCredentials: true})
  }
}

