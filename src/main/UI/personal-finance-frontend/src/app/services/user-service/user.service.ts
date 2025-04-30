import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from "@angular/common/http";
import {Observable} from "rxjs";
import {User} from "../../models/user.model";

@Injectable({
  providedIn: 'root'
})

/**
 * UserService is a service that is responsible for communicating with the backend api
 * for sending signup and login data via http post request"
 */
export class UserService {

  // links to the backend url api endpoints
  private signupApiUrl = 'http://localhost:8080/api/auth/register';
  private loginApiUrl = 'http://localhost:8080/api/auth/authenticate';

  constructor(private http: HttpClient) { }

  // HTTP POST METHODS ARE BELOW

  sendSignupData(userData: any): Observable<any> {
    console.log("User data in the service ", JSON.stringify(userData, null, 2));
    return this.http.post(`${this.signupApiUrl}`, userData);
  }

  sendLoginData(userData: any): Observable<any> {
    return this.http.post(`${this.loginApiUrl}`, userData);
  }
}
