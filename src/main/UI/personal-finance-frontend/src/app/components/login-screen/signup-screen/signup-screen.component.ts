import {Component, EventEmitter, Input, Output} from '@angular/core';
import {NgIf} from "@angular/common";

@Component({
  selector: 'app-signup-screen',
  standalone: true,
  imports: [
    NgIf
  ],
  templateUrl: './signup-screen.component.html',
  styleUrl: './signup-screen.component.css'
})
export class SignupScreenComponent {

  @Input() showSignupScreen!: boolean;

  @Output() toggleSignupScreen = new EventEmitter<void>();


  signup() {
    this.toggleSignupScreen.emit();
  }
}
