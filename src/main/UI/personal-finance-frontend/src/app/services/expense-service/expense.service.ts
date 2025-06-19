import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";
import {environment} from "../../../environments/environment";

@Injectable({
  providedIn: 'root'
})

/**
 * ExpenseService is a service that is responsible for communicating with the backend api
 * by sending ExpenseReport and ExpenseStream data for saving, retrieving, and deleting CRUD Operations.
 * Uses Angular HttpClient to make http get and post requests
 */
export class ExpenseService {

  // links to the backend url api endpoints
  private saveAsExpenseReportApiUrl = `${environment.API_BASE_URL}/expense/saveasreport`;
  private saveExpenseReportApiUrl = `${environment.API_BASE_URL}/expense/savereport`;
  private getExpenseReportsApiUrl = `${environment.API_BASE_URL}/expense/getallreports`;
  private getExpenseReportApiUrl = `${environment.API_BASE_URL}/expense/getreport`;
  private deleteExpenseReportApiUrl = `${environment.API_BASE_URL}/expense/deletereport`;

  private getExpenseCategoriesApiUrl = `${environment.API_BASE_URL}/expense/getcategories`;
  constructor(private http: HttpClient) { }

  // HTTP POST AND GET METHODS ARE BELOW

  saveAsExpenseReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.saveAsExpenseReportApiUrl}`, reportData, {withCredentials: true});
  }

  saveExpenseReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.saveExpenseReportApiUrl}`, reportData, {withCredentials: true});
  }

  deleteExpenseReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.deleteExpenseReportApiUrl}`, reportData, {withCredentials: true});
  }

  getExpenseReports(): Observable<any> {
    return this.http.get(`${this.getExpenseReportsApiUrl}`, {withCredentials: true});
  }

  getExpenseReport(id: number): Observable<any> {
    return this.http.get(`${this.getExpenseReportApiUrl}/${id}`, {withCredentials: true})
  }

  getExpenseCategories(): Observable<any> {
    return this.http.get(`${this.getExpenseCategoriesApiUrl}`, {withCredentials: true})
  }
}
