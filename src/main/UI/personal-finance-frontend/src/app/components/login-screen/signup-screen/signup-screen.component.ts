import {Component, EventEmitter, Input, KeyValueDiffers, Output} from '@angular/core';
import {NgIf, NgStyle} from "@angular/common";
import {
  AbstractControl,
  FormBuilder,
  FormControl,
  FormGroup,
  ReactiveFormsModule,
  ValidationErrors,
  Validators
} from "@angular/forms";
import {UserService} from "../../../services/user-service/user.service";
import {User} from "../../../models/user.model";
import {HttpClientModule} from "@angular/common/http";

@Component({
  selector: 'app-signup-screen',
  standalone: true,
  imports: [
    NgIf,
    ReactiveFormsModule,
    NgStyle,
  ],
  providers: [UserService],
  templateUrl: './signup-screen.component.html',
  styleUrl: './signup-screen.component.css'
})

/**
 * This SignupScreenComponent class handles the logic of the signup-screen angular component,
 * including toggling visibility of popups and messages, and fetching and sending user data to the backend via the auth-service
 */
export class SignupScreenComponent {

  @Input() showSignupScreen!: boolean;
  @Output() toggleSignupScreen = new EventEmitter<void>();

  signup(){
    this.toggleSignupScreen.emit();
  }

  // creates a User object holds all user signup data
  signupUser: User = {
    userFirstName: '',
    userLastName: '',
    userEmail: '',
    userPassword: ''
  };


  // declares a FormGroup called signupForm
  signupForm: FormGroup;

  // constructor injects UserService and initializes signupForm
  constructor(private userService: UserService) {

    // initializes FormGroup and creates a new FormControl for each signup field with specific relevant Validators
    this.signupForm = new FormGroup({
      firstName: new FormControl('', [Validators.required, Validators.pattern('^[A-Za-z\s]*$'), Validators.minLength(2), Validators.maxLength(50)]),
      lastName: new FormControl('', [Validators.required, Validators.pattern('^[A-Za-z\s]*$'), Validators.minLength(2), Validators.maxLength(50)]),
      email: new FormControl('', [Validators.required, Validators.email, Validators.maxLength(100)]),
      password: new FormControl('', [Validators.required, Validators.minLength(8), Validators.maxLength(255)]),
      confirmPassword: new FormControl('', [Validators.required])
    })
  }

  // boolean that shows whether password and confirmPassword match
  passwordMatch: boolean = true;

  /**
   * This method is responsible for checking if both passwords the user enters in matches, if so, the boolean is set to true
   */
  matchPasswords(): void {

    // two strings are created to store password and confirm password
    let password: string = this.signupForm.get('password')?.value;
    let confirmPassword: string = this.signupForm.get('confirmPassword')?.value;

    // conditional checks if passwords match, if true boolean is set to true, if not, its set to false
    if (password === confirmPassword) {
      this.passwordMatch = true;
    } else {
      this.passwordMatch = false;
    }



  }

  // message string is initialized
  message = '';
  success: boolean = false;

  /**
   * This method is responsible for making sure user signup data is valid, and then sending that signup data to the backend to be processed
   * to create a user account
   */
  onSubmit() {

    // calls matchPasswords() method to check if the two entered passwords match
    this.matchPasswords();

    // conditional checks if the signup data is valid and that the passwords match
    if(this.signupForm.valid && this.passwordMatch) {
      console.log("User signup input successfully validated")
      // adds user signup data from the signupForm FormGroup and adds each field to the corresponding User object field
      this.signupUser.userFirstName = this.signupForm.get('firstName')?.value;
      this.signupUser.userLastName = this.signupForm.get('lastName')?.value;
      this.signupUser.userEmail = this.signupForm.get('email')?.value;
      this.signupUser.userPassword = this.signupForm.get('password')?.value;

      // calls the sendSignupData() method in the UserService and passes the User object
      this.userService.sendSignupData(this.signupUser).subscribe({

        // response if successful
        next: (response) => {
          this.message = response.message;
          this.success = response.success;
        },

        // response if error
        error: (err) => {
          this.message = err.error?.message || 'An error occurred';
          this.success = false;
        }
      });
    }
  }

}
