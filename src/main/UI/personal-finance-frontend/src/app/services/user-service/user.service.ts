import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from "@angular/common/http";
import {Observable} from "rxjs";
import {User} from "../../models/user.model";
import {environment} from "../../../environments/environment";

@Injectable({
  providedIn: 'root'
})

/**
 * UserService is a service that is responsible for communicating with the backend api
 * for sending signup and login data via http post request"
 */
export class UserService {

  // links to the backend url api endpoints
  private signupApiUrl = `${environment.API_BASE_URL}/auth/register`;
  private loginApiUrl = `${environment.API_BASE_URL}/auth/authenticate`;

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
