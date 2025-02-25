import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {NavBarComponent} from "./nav-bar/nav-bar.component";
import {IncomeTrackerComponent} from "./income-tracker/income-tracker.component";
import {LoginScreenComponent} from "./login-screen/login-screen.component";
import {NgIf} from "@angular/common";

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, NavBarComponent, IncomeTrackerComponent, LoginScreenComponent, NgIf],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  title = 'personal-finance-frontend';

  isLoggedIn: boolean = false;

  onLogin() {
    this.isLoggedIn = true;
  }
}
