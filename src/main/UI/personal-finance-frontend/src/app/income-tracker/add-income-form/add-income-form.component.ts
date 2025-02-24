import {Component, EventEmitter, Input, Output} from '@angular/core';

@Component({
  selector: 'app-add-income-form',
  standalone: true,
  imports: [
  ],
  templateUrl: './add-income-form.component.html',
  styleUrl: './add-income-form.component.css'
})
export class AddIncomeFormComponent {

  // Receives the visibility control from the parent
  @Input() showForm!: boolean;


  @Output() toggleForm = new EventEmitter<void>();


  // method sends event to parent to notify that form should close
  close() {
    this.toggleForm.emit();
  }
}
