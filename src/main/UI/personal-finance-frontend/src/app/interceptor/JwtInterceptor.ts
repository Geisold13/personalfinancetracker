import {Injectable} from "@angular/core";
import {HttpEvent, HttpHandler, HttpInterceptor, HttpRequest} from "@angular/common/http";
import {AuthService} from "../services/auth-service/auth.service";
import {Observable} from "rxjs";

/**
 * This JwtInterceptor class is a helper class that intercepts all outgoing http requests and attaches a jwt to the authorization header
 * if a token is present and not expired and removes the jwt and expiration from the sessionStorage if its expired
 */
@Injectable()
export class JwtInterceptor implements HttpInterceptor {

  // injects the AuthService
  constructor(private authService: AuthService) {
  }

  /**
   * This method is responsible for intercepting all outgoing http requests
   * @param req - is the http request
   * @param next - is the http handler
   */
  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {

    // hold the token and expiration, grabs them from the .getToken() and .getExpiration() methods from the AuthService
    const token = this.authService.getToken();
    const expiration = this.authService.getExpiration();

    // conditional checks if both the token and expiration exist
    if (token && expiration) {

      // grabs the current date in milliseconds
      const now = new Date().getTime();

      // if the current time is greater than the expiration date then both the token and expiration are removed from the session storage
      // and the method is returns original unmodified request
      if (now > Number(expiration)) {
        sessionStorage.removeItem("jwt_token");
        sessionStorage.removeItem("jwt_expiration");
        return next.handle(req);
      }

      // clones the outgoing http request and adds the Authorization header with the token
      const cloned = req.clone({

        // sets Authorization header
        setHeaders: {
          Authorization: `Bearer ${token}`
        }
      });

      // returns the newly cloned request with the Authorization Header attached
      return next.handle(cloned);
    }

    // returns original request
    return next.handle(req);
  }
}
