import {Component, EventEmitter, Input, Output} from '@angular/core';

@Component({
  selector: 'app-nav-bar',
  standalone: true,
  imports: [],
  templateUrl: './nav-bar.component.html',
  styleUrl: './nav-bar.component.css'
})
export class NavBarComponent {

  @Input() isLoggedIn!: boolean;
  @Output() isLoggedInData = new EventEmitter<boolean>();

  /**
   * This method is responsible for logging out of the application when the user clicks the "Log Out" button
   */
  onLogout() {
    this.isLoggedInData.emit(!this.isLoggedIn);
  }
}
