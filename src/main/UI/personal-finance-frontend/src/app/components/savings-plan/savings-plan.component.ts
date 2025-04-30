import { Component } from '@angular/core';
import {NgClass, NgIf} from "@angular/common";
import {FormsModule} from "@angular/forms";
import {IncomeStream} from "../../models/income-stream.model";
import {SavingsCalculationData} from "../../models/savings-calculation-data.model";

@Component({
  selector: 'app-savings-plan',
  standalone: true,
  imports: [
    NgIf,
    FormsModule,
    NgClass
  ],
  templateUrl: './savings-plan.component.html',
  styleUrl: './savings-plan.component.css'
})

/**
 * SavingsPlanComponent class is responsible for the logic behind the savings-plan component of the Personal Finance Tracker Application.
 * This specifically deals with the savings plan calculator business logic.
 */
export class SavingsPlanComponent {

  // creates a SavingsCalculationData object to store calculator input from the user
  savingsCalculationData: SavingsCalculationData = {
    savingsAmount: 0,
    income: 0,
    expenses: 0,
    period: ''
  };


  // string for errorMessage and boolean that controls the visibility of the error message are created
  errorMessage: string = "";
  showErrorMessage: boolean = false;

  /**
   * This method is responsible for processing the calculator input when a user clicks the submit button on the Savings Calculator
   */
  onSubmit() {

    // conditional checks if all fields are filled out on the calculator (they need to be),
    if (!(this.savingsCalculationData.savingsAmount > 0 && this.savingsCalculationData.income > 0 && this.savingsCalculationData.expenses > 0 && this.savingsCalculationData.period != "")) {

      // showErrorMessage boolean is set to true and the errorMessage is created. the method is terminated after.
      this.showErrorMessage = true;
      this.errorMessage = "All fields need to be filled out.";
      return;
    }

    // conditional checks of the income entered is less than or equal the expense entered
    if (this.savingsCalculationData.income <= this.savingsCalculationData.expenses) {

      // showErrorMessage boolean is set to true and errorMessage is created. the method is terminated after.
      this.showErrorMessage = true;
      this.errorMessage = "Income needs to be greater than expenses to use calculator.";
      return;
    }

    // showErrorMessage is set to false to make sure no error message is displayed
    this.showErrorMessage = false;

    // calls the calculatorSavingsStats() method
    this.calculateSavingsStats();

  }


  // initializes save per time period amount variables to 0
  savePerYear: number = 0;
  savePerMonth: number = 0;
  savePerWeek: number = 0;
  savePerDay: number = 0;

  // initializes save per time period amount string to empty string
  savePerYearRounded: string = "";
  savePerMonthRounded: string = "";
  savePerWeekRounded: string = "";
  savePerDayRounded: string = "";

  // initializes differenceNeeded to 0 and canSaveDesired boolean to false
  differenceNeeded: number = 0;
  canSaveDesired: boolean = false;

  /**
   * This method calculates the saving stats for the user based on their input
   */
  calculateSavingsStats() {

    // calculates savingsMargin which is income - expenses
    let savingsMargin = this.savingsCalculationData.income - this.savingsCalculationData.expenses;

    // creates desiredSavings to store users desired savings amount
    let desiredSavings = this.savingsCalculationData.savingsAmount;

    // conditional checks if entered time period is "yearly", if so does specific calculations for each save per time period amount variables
    if (this.savingsCalculationData.period == "yearly") {
      this.savePerYear = desiredSavings;
      this.savePerMonth = desiredSavings / 12;
      this.savePerWeek = desiredSavings / 52;
      this.savePerDay = desiredSavings / 365;
    }

    // conditional checks if entered time period is "bi-yearly", if so does specific calculations for each save per time period amount variables
    if (this.savingsCalculationData.period == "bi-yearly") {
      this.savePerYear = desiredSavings * 2;
      this.savePerMonth = desiredSavings / (12 / 2);
      this.savePerWeek = desiredSavings / (52 / 2);
      this.savePerDay = desiredSavings / (365 / 2);
    }

    // conditional checks if entered time period is "quarterly", if so does specific calculations for each save per time period amount variables
    if (this.savingsCalculationData.period == "quarterly") {
      this.savePerYear = desiredSavings * 4;
      this.savePerMonth = desiredSavings / (12 / 4);
      this.savePerWeek = desiredSavings / (52 / 4);
      this.savePerDay = desiredSavings / (365 / 4);
    }

    // conditional checks if entered time period is "monthly", if so does specific calculations for each save per time period amount variables
    if (this.savingsCalculationData.period == "monthly") {
      this.savePerYear = desiredSavings * 12;
      this.savePerMonth = desiredSavings;
      this.savePerWeek = desiredSavings / (52 / 12);
      this.savePerDay = desiredSavings / (365 / 12);
    }

    // conditional checks if entered time period is "bi-weekly", if so does specific calculations for each save per time period amount variables
    if (this.savingsCalculationData.period == "bi-weekly") {
      this.savePerYear = desiredSavings * 26;
      this.savePerMonth = desiredSavings * 2;
      this.savePerWeek = desiredSavings / 2;
      this.savePerDay = desiredSavings / (365 / 26);
    }

    // conditional checks if entered time period is "weekly", if so does specific calculations for each save per time period amount variables
    if (this.savingsCalculationData.period == "weekly") {
      this.savePerYear = desiredSavings * 52;
      this.savePerMonth = desiredSavings * (52 / 12);
      this.savePerWeek = desiredSavings;
      this.savePerDay = desiredSavings / (365 / 52);
    }

    // conditional checks if entered time period is "daily", if so does specific calculations for each save per time period amount variables
    if (this.savingsCalculationData.period == "daily") {
      this.savePerYear = desiredSavings * 365;
      this.savePerMonth = desiredSavings * (365 / 12);
      this.savePerWeek = desiredSavings * 7;
      this.savePerDay = desiredSavings;
    }

    // sets save per time period strings to their number counterpart rounded to two decimal places
    this.savePerYearRounded = this.savePerYear.toFixed(2);
    this.savePerMonthRounded = this.savePerMonth.toFixed(2);
    this.savePerWeekRounded = this.savePerWeek.toFixed(2);
    this.savePerDayRounded = this.savePerDay.toFixed(2);


    // conditional checks if the savingsMargin is greater or equal to the users desired savings, if so boolean is set to true
    if (savingsMargin >= desiredSavings) {
      this.canSaveDesired = true;
    }

    // calculates difference needed by taking savingsMargin - desiredSavings
    this.differenceNeeded = savingsMargin - desiredSavings;
  }

  /**
   * This method resets all values used in the calculator to their default values
   */
  onReset() {
    this.showErrorMessage = false;
    this.canSaveDesired = false;
    this.differenceNeeded = 0;
    this.savingsCalculationData.savingsAmount = 0;
    this.savingsCalculationData.income = 0;
    this.savingsCalculationData.expenses = 0;
    this.savingsCalculationData.period = "";
    this.savePerYearRounded = "";
    this.savePerMonthRounded = "";
    this.savePerWeekRounded = "";
    this.savePerDayRounded = "";
  }
}
