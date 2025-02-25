import { Component } from '@angular/core';
import {AddIncomeFormComponent} from "./add-income-form/add-income-form.component";
import {NgForOf, NgIf} from "@angular/common";

@Component({
  selector: 'app-income-tracker',
  standalone: true,
  imports: [
    AddIncomeFormComponent,
    NgIf,
    NgForOf
  ],
  templateUrl: './income-tracker.component.html',
  styleUrl: './income-tracker.component.css'
})
export class IncomeTrackerComponent {

  // this boolean field tracks whether the add-income form is visible or not
  showForm: boolean = false;

  // Array to hold the income data
  incomeEntries: any[] = [];

  // This function toggles the visibility of the add-income form
  toggleForm() {
    this.showForm = !this.showForm;
  }

  // This function adds submitted data to the array
  addIncome(incomeData: any) {
    this.incomeEntries.push(incomeData);
  }

}
