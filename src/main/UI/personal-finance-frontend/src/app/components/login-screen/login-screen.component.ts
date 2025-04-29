import {Component, EventEmitter, Output} from '@angular/core';
import {SignupScreenComponent} from "./signup-screen/signup-screen.component";
import {NgIf, NgStyle} from "@angular/common";
import {LoginUser, User} from "../../models/user.model";
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from "@angular/forms";
import {UserService} from "../../services/user-service/user.service";
import {AuthService} from "../../services/auth-service/auth.service";

@Component({
  selector: 'app-login-screen',
  standalone: true,
  imports: [SignupScreenComponent, NgIf, ReactiveFormsModule, NgStyle],
  providers: [UserService, AuthService],
  templateUrl: './login-screen.component.html',
  styleUrl: './login-screen.component.css'
})
/**
 * This LoginScreenComponent class handles the logic of the login-screen angular component,
 * including toggling visibility of popups and messages, and fetching and sending user data to the backend via the auth-service
 */
export class LoginScreenComponent {

  // boolean controls showing the visibility of the signup screen
  showSignupScreen: boolean = false;



  @Output() loginEvent = new EventEmitter<void>();

  login() {
    this.loginEvent.emit();
  }

  /**
   * This method is responsible for toggling the signup screen, everytime the method is called, it negates the boolean value responsible for showing the signup
   */
  toggleSignupScreen() {

    this.showSignupScreen = !this.showSignupScreen;
  }

  // this object holds user login information
  loginUser: LoginUser = {
    userEmail: '',
    userPassword: ''
  }

  // declares a formgroup that is responsible for holding user login data
  loginForm: FormGroup;

  // constructor that injects UserService and AuthService
  constructor(private userService: UserService, private authService: AuthService) {

    // creates a formgroup with two formcontrols, one for email and password with a required validator
    this.loginForm = new FormGroup({
      email: new FormControl('', [Validators.required]),
      password: new FormControl('', [Validators.required])
    })
  }

  // response message and success boolean are created
  message = '';
  success = false;

  /**
   * This method is responsible for the logic behind submitting user login data, it first makes sure the user data is valid
   * and then after adds the user login data to the LoginUser object and passes that object into the sendLoginData() method of the UserService
   */
  onSubmit() {

    // conditional checks if the loginForm is valid
    if (this.loginForm.valid) {

      // adds user login data to the loginuser object fields by grabbing the values from the loginForm
      this.loginUser.userEmail = this.loginForm.get('email')?.value;
      this.loginUser.userPassword = this.loginForm.get('password')?.value;

      // called the sendLoginData() method from the userService
      this.userService.sendLoginData(this.loginUser).subscribe({

        // response if successfully logged in
        next: (response) => {
          this.success = response.success;
          this.message = response.message;
          this.authService.saveToken(response.token);
          this.login();
        },

        // response if login is unsuccessful
        error: (err) => {
          this.success = false;
          this.message = err.error?.message || 'Username and/or Password is incorrect.';
        }
      });
    }
  }

}
