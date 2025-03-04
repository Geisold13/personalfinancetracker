import { Injectable } from '@angular/core';
import {HttpClient, HttpHeaders} from "@angular/common/http";
import {Observable} from "rxjs";
import {User} from "../../models/user.model";

@Injectable({
  providedIn: 'root'
})
export class UserService {

  private signupApiUrl = 'http://localhost:8080/api/userauth';
  private loginApiUrl = 'http://localhost:8080/api/loginauth';

  constructor(private http: HttpClient) { }

  sendSignupData(userData: any): Observable<any> {
    console.log("User data in the service ", JSON.stringify(userData, null, 2));


    return this.http.post(`${this.signupApiUrl}`, userData);
  }

  sendLoginData(userData: any): Observable<any> {

    return this.http.post(`${this.loginApiUrl}`, userData);
  }
}
