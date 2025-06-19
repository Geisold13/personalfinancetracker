import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import {NavBarComponent} from "./components/nav-bar/nav-bar.component";
import {IncomeTrackerComponent} from "./components/income-tracker/income-tracker.component";
import {LoginScreenComponent} from "./components/login-screen/login-screen.component";
import {NgIf, NgStyle} from "@angular/common";
import {HttpClientModule} from "@angular/common/http";
import {ExpenseTrackerComponent} from "./components/expense-tracker/expense-tracker.component";
import {BudgetTrackerComponent} from "./components/budget-tracker/budget-tracker.component";
import {SavingsPlanComponent} from "./components/savings-plan/savings-plan.component";
import {AuthService} from "./services/auth-service/auth.service";

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet, NavBarComponent, IncomeTrackerComponent, LoginScreenComponent, NgIf, HttpClientModule, NgStyle, ExpenseTrackerComponent, BudgetTrackerComponent, SavingsPlanComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})

export class AppComponent {
  title = 'personal-finance-frontend';

  // boolean fields that represent the state of the four button tabs
  // true if currently clicked, false if not
  isIncomeButtonClicked: boolean = true;
  isExpensesButtonClicked: boolean = false;
  isBudgetingButtonClicked: boolean = false;
  isSavingsPlanButtonClicked: boolean = false;

  isLoggedIn: boolean = false;


  constructor(private authService: AuthService) {

  }

  onLogin() {
    this.isLoggedIn = true;

    this.isIncomeButtonClicked = true;
    this.isExpensesButtonClicked = false;
    this.isBudgetingButtonClicked = false;
    this.isSavingsPlanButtonClicked = false;
  }


  togglePage($event: Event) {

    // @ts-ignore
    const clickedButtonElement = event.target as HTMLElement;

    console.log("Clicked Element: ", clickedButtonElement);

    if (clickedButtonElement.id === 'incomeButton' && this.isIncomeButtonClicked == false) {

      this.isIncomeButtonClicked = true;

      this.isExpensesButtonClicked = false;
      this.isBudgetingButtonClicked = false;
      this.isSavingsPlanButtonClicked = false;

    }

    if (clickedButtonElement.id === 'expensesButton' && this.isExpensesButtonClicked == false) {

      this.isExpensesButtonClicked = true;

      this.isIncomeButtonClicked = false;
      this.isBudgetingButtonClicked = false;
      this.isSavingsPlanButtonClicked = false;

    }

    if (clickedButtonElement.id === 'budgetingButton' && this.isBudgetingButtonClicked == false) {

      this.isBudgetingButtonClicked = true;

      this.isIncomeButtonClicked = false;
      this.isExpensesButtonClicked = false;
      this.isSavingsPlanButtonClicked = false;

    }

    if (clickedButtonElement.id === 'savingsPlanButton' && this.isSavingsPlanButtonClicked == false ) {

      this.isSavingsPlanButtonClicked = true;

      this.isIncomeButtonClicked = false;
      this.isExpensesButtonClicked = false;
      this.isBudgetingButtonClicked = false;

    }
  }

  handleLogout(updatedStatus: boolean) {
    this.isLoggedIn = updatedStatus;
    this.authService.removeToken();
  }
}
