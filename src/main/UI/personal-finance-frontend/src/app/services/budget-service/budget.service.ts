import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";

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
  private saveAsBudgetReportApiUrl = 'http://localhost:8080/budget/saveasreport';
  private saveBudgetReportApiUrl = 'http://localhost:8080/budget/savereport';
  private getBudgetReportsApiUrl = 'http://localhost:8080/budget/getallreports';
  private getBudgetReportApiUrl = 'http://localhost:8080/budget/getreport';
  private deleteBudgetReportApiUrl = 'http://localhost:8080/budget/deletereport';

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
}

