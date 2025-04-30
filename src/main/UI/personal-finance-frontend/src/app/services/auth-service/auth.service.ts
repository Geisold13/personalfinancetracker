import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})

/**
 * AuthService is an Angular Service Class that is responsible for storing, retrieving, and removing a jwt and expiration from sessionStorage
 */
export class AuthService {

  // creates two keys that will store a corresponding value, tokenKey for the jwt and expirationKey for the expiration time
  private tokenKey = 'jwt_token';
  private expirationKey = "jwt_expiration";

  constructor() { }

  /**
   * This method saves the jwt and expiration into the session storage both as their own key value pairs
   * expiration is set for 1 hour in the future
   * @param token - jwt
   */
  saveToken(token: string) {
    sessionStorage.setItem(this.tokenKey, token);
    sessionStorage.setItem(this.expirationKey, (new Date().getTime() + 60 * 60 * 1000).toString());
  }

  /**
   * this method returns the token from the session storage using the tokenKey
   */
  getToken() {
    return sessionStorage.getItem(this.tokenKey);
  }

  /**
   * this method returns the expiration date using the expirationKey
   */
  getExpiration() {
    return sessionStorage.getItem(this.expirationKey);
  }

  /**
   * This method removes the token and expiration from the sessionStorage
   */
  removeToken() {
    sessionStorage.removeItem(this.tokenKey);
    sessionStorage.removeItem(this.expirationKey);
  }

}
