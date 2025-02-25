import {Component, EventEmitter, Input, Output} from '@angular/core';
import {FormsModule} from "@angular/forms";

@Component({
  selector: 'app-add-income-form',
  standalone: true,
  imports: [
    FormsModule
  ],
  templateUrl: './add-income-form.component.html',
  styleUrl: './add-income-form.component.css'
})
export class AddIncomeFormComponent {

  // Receives the visibility control from the parent
  @Input() showForm!: boolean;


  @Output() toggleForm = new EventEmitter<void>();

  @Output() incomeAdded = new EventEmitter<any>();

  income = {
    name: '',
    amount: '',
    category: '',
    frequency: '',
    reoccurring: false,
    date: new Date().toLocaleDateString()
  };

  // method sends event to parent to notify that form should close
  close() {
    this.toggleForm.emit();
  }

  submitForm() {
    this.incomeAdded.emit(this.income); // Sends data to parent
    this.income = {name: '', amount: '', category: '', frequency: '', reoccurring: false, date: new Date().toLocaleDateString() };
  }

}
