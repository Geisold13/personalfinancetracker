import { Injectable } from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";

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
  private saveAsExpenseReportApiUrl = 'http://localhost:8080/expense/saveasreport';
  private saveExpenseReportApiUrl = 'http://localhost:8080/expense/savereport';
  private getExpenseReportsApiUrl = 'http://localhost:8080/expense/getallreports';
  private getExpenseReportApiUrl = 'http://localhost:8080/expense/getreport';
  private deleteIncomeReportApiUrl = 'http://localhost:8080/expense/deletereport';
  constructor(private http: HttpClient) { }

  // HTTP POST AND GET METHODS ARE BELOW

  saveAsExpenseReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.saveAsExpenseReportApiUrl}`, reportData, {withCredentials: true});
  }

  saveExpenseReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.saveExpenseReportApiUrl}`, reportData, {withCredentials: true});
  }

  deleteExpenseReportData(reportData: any): Observable<any> {
    return this.http.post(`${this.deleteIncomeReportApiUrl}`, reportData, {withCredentials: true});
  }

  getExpenseReports(): Observable<any> {
    return this.http.get(`${this.getExpenseReportsApiUrl}`, {withCredentials: true});
  }

  getExpenseReport(id: number): Observable<any> {
    return this.http.get(`${this.getExpenseReportApiUrl}/${id}`, {withCredentials: true})
  }
}
