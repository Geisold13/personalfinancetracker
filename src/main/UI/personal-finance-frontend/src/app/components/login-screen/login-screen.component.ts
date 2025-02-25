import {Component, EventEmitter, Output} from '@angular/core';
import {SignupScreenComponent} from "./signup-screen/signup-screen.component";
import {NgIf} from "@angular/common";

@Component({
  selector: 'app-login-screen',
  standalone: true,
  imports: [SignupScreenComponent, NgIf],
  templateUrl: './login-screen.component.html',
  styleUrl: './login-screen.component.css'
})
export class LoginScreenComponent {

  showSignupScreen: boolean = false;

  @Output() loginEvent = new EventEmitter<void>();

  login() {
    this.loginEvent.emit();
  }

  toggleSignupScreen() {
    this.showSignupScreen = !this.showSignupScreen;
  }
}
