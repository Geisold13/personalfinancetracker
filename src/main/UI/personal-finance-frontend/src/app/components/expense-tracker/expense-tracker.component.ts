import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {FormsModule} from "@angular/forms";
import {NgForOf, NgIf} from "@angular/common";
import {ExpenseStream} from "../../models/expense-stream.model";
import {ExpenseService} from "../../services/expense-service/expense.service";
import {ExpenseReport} from "../../models/expense-report.model";
import {IncomeStream} from "../../models/income-stream.model";
import {ExpenseCategory} from "../../models/expense-category.model";

@Component({
  selector: 'app-expense-tracker',
  standalone: true,
    imports: [
        FormsModule,
        NgForOf,
        NgIf
    ],
  providers: [ExpenseService],
  templateUrl: './expense-tracker.component.html',
  styleUrl: './expense-tracker.component.css'
})
/**
 * The ExpenseTrackerComponent Class is responsible for controlling all logic related to the ExpenseTracker component, including toggling
 * visibility of popups and messages, calculating totals, setting and changing values of different variables with the component, and fetching and sending
 * data to the backend via the ExpenseService.
 */
export class ExpenseTrackerComponent implements OnInit {

  // ExpenseStream object initialized to be used in the ExpenseTrackerComponent
  expenseStream: ExpenseStream = {
    expenseStreamId: 0,
    expenseStreamName: '',
    expenseStreamAmount: 0,
    expenseStreamDate: new Date().toLocaleDateString(),
    expenseStreamCategory: '',
    expenseStreamDescription: ''
  };

  // Array to hold the expense data that will be displayed to the user on the ExpenseTracker screen
  expenseEntries: any[] = [];

  // constructor injects the ChangeDetectorRef and the ExpenseService
  constructor(private cd: ChangeDetectorRef, private expenseService: ExpenseService) {

  }

  expenseCategories: ExpenseCategory[] = [];
  ngOnInit() {
    this.getExpenseCategories();
  }

  /**
   * This method adds ids to the expenseEntries that were sent from the backend
   * @param iDs - iDs retrieved from the backend
   */
  addExpenseEntryIds(iDs: number[]) {

    // creates an array to hold expenseEntries with iDs
    let expenseEntriesWithIds: any[] = [];

    // for loop iterates through each expenseEntry
    for (let i = 0; i < this.expenseEntries.length; i++) {
      // creates ExpenseStream that is set to the expenseEntry at index i
      let currentExpenseStream: ExpenseStream = this.expenseEntries.at(i);

      // sets the id of the currentExpenseStream at index i to the value of iDs at index i
      currentExpenseStream.expenseStreamId = <number>iDs.at(i);

      // pushes the currentExpenseStream into the expenseEntriesWithIds array
      expenseEntriesWithIds.push(currentExpenseStream);
    }

    // sets the expenseEntries array to the expenseEntriesWithIds array
    this.expenseEntries = expenseEntriesWithIds;
  }

  /**
   * This method changes the showAddExpenseStreamForm to true to show the add expense form
   * when the "Add Expense" button is clicked on the UI
   */
  onAddExpenseStream() {
    this.showAddExpenseStreamForm = true;
  }

  // boolean declared that will help toggle showing the Add Expense Stream form in the UI
  showAddExpenseStreamForm: boolean = false;

  /**
   * This method adds a expenseStream to the ExpenseTracker UI
   */
  addExpenseStream() {

    // expenseValue stores the expenseStreamAmount
    let expenseValue: number = this.expenseStream.expenseStreamAmount;

    // this conditional checks if an existing expense stream is being edited
    if (this.isEditingExistingExpenseStream && typeof this.selectedRowIndex === "number") {

      // sets the expenseEntry at the selectedRowIndex to the expenseStream
      this.expenseEntries[this.selectedRowIndex] = this.expenseStream;

      // calculateTotalExpense() method is called to update the total expense
      this.calculateTotalExpense(expenseValue - this.previousExpenseStreamValue);

      // after expenseStream is edited, the boolean telling whether its being edited or not is set to false
      this.isEditingExistingExpenseStream = false;

    } else {

      // if adding a new expense stream, we add the object to the entries array
      this.expenseEntries.push(this.expenseStream);

      // calls calculateTotalExpense() method to add the value to the current expense
      this.calculateTotalExpense(expenseValue);
    }

    // regardless if adding a new entry or editing an existing, after the data is added, the fields reset to their default value
    this.expenseStream = {expenseStreamId: 0, expenseStreamName: '', expenseStreamAmount: 0, expenseStreamDate: new Date().toLocaleDateString(),
      expenseStreamCategory: '', expenseStreamDescription: ''};
  }

  /**
   * This method is responsible for closing the Add ExpenseStream form by toggling the boolean that shows it on the UI to false
   */
  closeAddExpenseStreamForm() {
    this.showAddExpenseStreamForm = false;
  }

  // this boolean helps tells whether the ExistingExpenseStream is being edited or not.
  isEditingExistingExpenseStream = false;

  // this int keeps track of the previous ExpenseStreamValue
  previousExpenseStreamValue: number = 0;

  /**
   * This method is responsible for editing a ExpenseStream, and updating the ExpenseStream on the UI
   */
  editExpenseStream() {

    // conditional checks if the selectedRowIndex is a number
    if (typeof this.selectedRowIndex === "number") {

      // created a ExpenseStream that will be the selectedExpenseStream and is set to the expenseEntry at the selectedRowIndex
      let selectedExpenseStream: ExpenseStream = this.expenseEntries.at(this.selectedRowIndex);

      // sets the expenseStream fields of the ExpenseTracker to the field values of the selectedExpenseStream
      this.expenseStream.expenseStreamId = selectedExpenseStream.expenseStreamId;
      this.expenseStream.expenseStreamName = selectedExpenseStream.expenseStreamName;
      this.expenseStream.expenseStreamAmount = selectedExpenseStream.expenseStreamAmount;
      this.expenseStream.expenseStreamCategory = selectedExpenseStream.expenseStreamCategory;
      this.expenseStream.expenseStreamDate = selectedExpenseStream.expenseStreamDate;
      this.expenseStream.expenseStreamDescription = selectedExpenseStream.expenseStreamDescription;

      // sets the previous ExpenseStreamValue to the selectedExpenseStream's amount
      this.previousExpenseStreamValue = selectedExpenseStream.expenseStreamAmount;

      // sets booleans of isEditingExistingExpenseStream and showAddExpenseStreamForm to true
      this.isEditingExistingExpenseStream = true;
      this.showAddExpenseStreamForm = true;
    }
  }

  /**
   * This method is responsible for deleting a ExpenseStream from the IncomeEntries array and update the UI
   */
  deleteExpenseStream() {

    // this conditional checks if the selectedRowIndex is a number
    if (typeof this.selectedRowIndex === "number") {

      // creates a ExpenseStream is sets it to the ExpenseStream in the expenseEntries array at the selectedRowIndex
      let expenseStream: ExpenseStream = this.expenseEntries.at(this.selectedRowIndex);

      // stores the value of the expenseStream into the expenseValue variable
      let expenseValue: number = expenseStream.expenseStreamAmount * -1;

      // calls calculateTotalExpense() method to update the totalExpense after deleting the ExpenseStream
      this.calculateTotalExpense(expenseValue);

      // creates a new array to store the updated ExpenseEntries after deleting the ExpenseStream
      let newExpenseEntries = [];

      // for loop iterates through each ExpenseStream in the expenseEntries array and adds them to the newExpenseEntries array, besides the ExpenseStream at index i (the one deleted)
      for (let i = 0; i < this.expenseEntries.length; i++) {
        if (i != this.selectedRowIndex) {``
          newExpenseEntries.push(this.expenseEntries[i]);
        }
      }

      // sets the expenseEntries array to the newExpenseEntries array
      this.expenseEntries = newExpenseEntries;
      this.cd.detectChanges();
    }
  }

  // this boolean controls whether the Delete Expense Report popup appears on the UI
  showDeleteExpenseReportPopup: boolean = false;

  /**
   * This method is responsible for toggling booleans to show the Delete Expense Report Popup, and the corresponding popup messages
   * When the "Delete" button is clicked on the UI.
   */
  onDelete() {
    this.showDeleteExpenseReportPopup = true;
    this.showDeleteReportPopupMessageSuccess = false;
    this.showDeleteReportPopupMessageError = false;

  }

  /**
   * This method is responsible for closing the Delete Expense Report popup, by toggling the corresponding boolean to false when the "Go Back" button is clicked
   */
  closeDeleteExpenseReportPopup() {
    this.showDeleteExpenseReportPopup = false;
  }

  // stores totalExpense and totalExpenseString
  totalExpense: number = 0;
  totalExpenseString: string = "$0";

  /**
   * This method calculates the totalExpense by adding each new ExpenseStreams Expense Amount to the totalExpense
   * @param expense - the value of the Expense Amount in the current ExpenseStream
   */
  calculateTotalExpense(expense: number) {

    // adds the expense to the totalExpense
    this.totalExpense = this.totalExpense + expense;

    // used to format a $ to the totalExpense value (this will be displayed to the user)
    this.totalExpenseString = "$" + this.totalExpense.toFixed();
  }

  /**
   * This method is responsible for calculating the totalExpense when the ExpenseReport with its ExpenseStreams are initially loaded in or reloaded into the ExpenseTracker UI
   */
  calculateTotalExpenseOnLoadReportData() {
    this.totalExpense = 0;
    this.totalExpenseString = "$0"
    // conditional iterates through each ExpenseStream in the expenseEntries array
    for (let i = 0; i < this.expenseEntries.length; i++) {

      // creates a ExpenseStream that will represent the current ExpenseStream in the loop that will store the ExpenseStream at index i of the expenseEntries array
      let expenseStream: ExpenseStream = this.expenseEntries[i];

      // adds the expenseStreamAmount from the current ExpenseStream to the totalExpense
      this.totalExpense = this.totalExpense + expenseStream.expenseStreamAmount;
      console.log(this.totalExpense);
    }
    // formats the totalExpenseString to include the $ plus the value (this will be shown on the UI)
    this.totalExpenseString = "$" + this.totalExpense;
    console.log(this.totalExpenseString);
  }

  // stores the selectedRowIndex a user clicks on when interacting with the ExpenseStream on the ExpenseTracker
  selectedRowIndex: number | null = null;

  /**
   * This method is responsible for setting the value of selectedRowIndex to the index of the ExpenseStream the user clicked on in the UI
   * @param index - index of the ExpenseStream in the ExpenseTracker UI
   */
  selectRow(index: number) {
    this.selectedRowIndex = this.selectedRowIndex === index ? null : index;
  }

  // stores the selectedReportRowIndex a user clicks on when interacting with the ExpenseReports on the ExpenseReports page
  selectedReportRowIndex: number | null = null;

  /**
   * This method is responsible for setting the value of selectedReportRowIndex to the index of the ExpenseReport the user clicked on iin the UI
   * @param index - index of the ExpenseReport in the ExpenseTracker UI
   */
  selectReportRow(index: number) {
    this.selectedReportRowIndex = this.selectedReportRowIndex === index ? null : index;
  }

  // boolean controls the visibility of the Load Report popup that contains all the users ExpenseReports
  showLoadReportPopup: boolean = false;

  /**
   * This method is responsible for toggling the Expense Report popup by setting its corresponding boolean that controls the visibility to true when the "Load" button is clicked on the UI
   * also calls the loadAllReports() method
   */
  onLoad() {
    this.showLoadReportPopup = true;
    this.loadAllReports();
  }

  /**
   * This method is responsible for closing the Expense Report popup by setting its corresponding boolean that controls the visibility to false when the "Go Back" button is clicked.
   */
  closeLoadReportPopup() {
    this.showLoadReportPopup = false;
  }

  // this stores the search term the user will enter into the text field
  searchTerm: string = "";
  // stores the tempReportData needed to roll back the ExpenseTracker to its original data after clearing the search term
  tempReportData: any[] = [];

  /**
   * This method is responsible for handling logic behind searching for a ExpenseReport in the ExpenseReport list in the Expense Report popup.
   */
  onSearch() {
    // this array holds the ExpenseReports that meet the search term
    let searchReportData: any[] = [];

    // for loop iterates through all reports and selects each report that meets the search term and adds it to the searchReportData array
    for (let i = 0; i < this.reportsData.length; i++) {
      // creates a ExpenseReport that is set to the ExpenseReport in the array reportsData at index i
      let expenseReport: ExpenseReport = this.reportsData[i];

      // if the current BudgeReport name starts with the search term, then its added to the searchReportData array
      if (expenseReport.expenseReportName.startsWith(this.searchTerm)) {
        searchReportData.push(expenseReport);
      }
    }
    // sets the tempReportData array to the reportsData array with all the ExpenseReports
    this.tempReportData = this.reportsData;

    // sets the reportsData array to the searchReportData array with the ExpenseReports that match the search term
    this.reportsData = searchReportData;
  }

  /**
   * This method is responsible for clearing the search bar (search term) and resetting the reportsData back to its original which was stored in the tempReportData
   */
  onClearSearch() {
    this.reportsData = this.tempReportData;
    this.searchTerm = "";
  }

  // stores the search term to filter the ExpenseStreams
  reportDataSearchTerm: string = "";
  // stores the ExpenseStreams in the tempStreamData array to reset the ExpenseStreams after reseting the search bar
  tempStreamData: any[] = [];
  // stores the streamFilter which determines what search filter is applied to the ExpenseStreams in the ExpenseTracker
  streamFilter: string = 'default';

  isButtonDisabled: boolean = false;
  isSearched: boolean = false;

  /**
   * This method is responsible for processing the logic of searching for a ExpenseStream in the ExpenseTracker application
   * and showing the relevant ExpenseStreams after searching based on filer and search term.
   */
  onReportStreamSearch() {
    // This array stores ExpenseStreams that meet the search term and filter
    let searchStreamData: any[] = [];

    if (this.isSearched) {
      return;
    }

    // conditional checks if there are no IncomeStreams in the incomeEntries array, if so returns from method
    if (this.expenseEntries.length == 0) {
      return;
    }

    // conditional checks if filter is "default" which means no filter selected, the method is then terminated
    if (this.streamFilter == "default") {
      return;
    }

    // conditional checks if the search term is empty, if so, returns from the method
    if (this.reportDataSearchTerm == "" || this.reportDataSearchTerm.trim() == "") {
      return;
    }

    // conditional checks if the filter is "name"
    if (this.streamFilter == "name") {

      // for loop iterates through the ExpenseStreams in the expenseEntries array
      for (let i = 0; i < this.expenseEntries.length; i++) {

        // ExpenseStream is created and is set to the ExpenseStream in the expenseEntries array at index i
        let expenseStream: ExpenseStream = this.expenseEntries[i];

        // conditional checks if the current expenseStreamName starts with the search term, if so it pushes it into the searchStreamData array
        if (expenseStream.expenseStreamName.startsWith(this.reportDataSearchTerm)) {
          searchStreamData.push(expenseStream);
        }
      }
    }

    if (this.streamFilter == "date") {
      for (let i = 0; i < this.expenseEntries.length; i++) {
        let expenseStream: ExpenseStream = this.expenseEntries[i];

        if (expenseStream.expenseStreamDate == this.reportDataSearchTerm) {
          searchStreamData.push(expenseStream);
        }
      }
    }

    // conditional checks if the filter is "category"
    if (this.streamFilter == "category") {

      // for loop iterates through the ExpenseStreams in the expenseEntries array
      for (let i = 0; i < this.expenseEntries.length; i++) {

        // ExpenseStream is created and is set to the ExpenseStream in the expenseEntries array at index i
        let expenseStream: ExpenseStream = this.expenseEntries[i];

        // conditional checks if the current expenseStreamCategory starts with the search term, if so it pushes it into the searchStreamData array
        if (expenseStream.expenseStreamCategory == this.reportDataSearchTerm) {
          searchStreamData.push(expenseStream);
        }
      }
    }

    // sets the tempStreamData array to the expenseEntries array
    this.tempStreamData = this.expenseEntries;
    // sets the expenseEntries array to the searchStreamData array that contain the ExpenseStreams that match the search term
    this.expenseEntries = searchStreamData;
    // resets the reportDataSearchTerm to an empty string
    this.reportDataSearchTerm = "";

    this.isButtonDisabled = true;
    this.isSearched = true;
  }

  /**
   * This method is responsible for clearing the search bar when the "clear" button is clicked
   */
  onClearReportStreamSearch() {

    // conditional checks if the stream filter is not default, if so, it sets the expenseEntries back to its original using the stored tempStreamData
    if (this.streamFilter != "default" && this.tempStreamData.length != 0) {
      this.expenseEntries = this.tempStreamData;
      this.isButtonDisabled = false;
      this.isSearched = false;
    }
  }

  // boolean is responsible showing Clear Report popup
  showClearReportPopup: boolean = false;

  /**
   * This method is responsible for toggling the Clear Report Popup by setting the boolean that is responsible for showing the Clear Report Popup to true when the "Clear" button is clicked in the UI
   */
  onClear() {
    this.showClearReportPopup = true;
  }

  /**
   * This method is responsible for closing the Clear Report popup, by settings it's boolean to false when the "Go Back" button is clicked.
   */
  closeClearReportPopup() {
    this.showClearReportPopup = false;
  }

  /**
   * This method is responsible clearing the current ExpenseReport.
   */
  clearReport() {
    // Clears the expenseEntries array that holds the ExpenseStreams
    this.expenseEntries = [];
    this.tempStreamData = [];

    // sets the totalExpense and its totalExpenseString to zero
    this.totalExpense = 0;
    this.totalExpenseString = "$0";

    this.isButtonDisabled = false;
  }

  // boolean is responsible for toggling New Report Popup
  showNewReportPopup: boolean = false;

  /**
   * This method is responsible for showing the New Report popup by toggling the corresponding boolean that controls its view to true when the "New" button is clicked in the UI
   */
  onNew() {
    this.showNewReportPopup = true;
  }

  /**
   * This method is responsible for closing the New Report popup by toggling the corresponding boolean that controls its view to false when the "Go Back" button is clicked
   */
  closeNewReportPopup() {
    this.showNewReportPopup = false;
  }


  /**
   * This method is responsible for handling the logic of when a new report is created
   */
  newReport() {
    // sets the expenseEntries array to empty
    this.expenseEntries = [];
    this.tempStreamData = [];
    // sets the currentReportName to an empty string
    this.currentReportName = "";

    // sets the totalExpense and its totalExpenseString to 0
    this.totalExpense = 0;
    this.totalExpenseString = "$0";

    // calls the closeNewReportPopup() to close the report
    this.closeNewReportPopup();

    this.isButtonDisabled = false;
  }

  // boolean is responsible for toggling Save As popup screen
  showSaveAsScreen: boolean = false;
  // Strings for Report Name for the save as, save as description for the report, and name of current report
  saveAsReportName: string = "";
  saveAsReportDescription: string = "";
  currentReportName: string = "";

  /**
   * This method is responsible for toggling the Save As popup screen by setting the boolean responsible for toggling the view of the save as popup to true, by clicking the "Save As" button on the UI
   */
  onSaveAs() {
    this.showSaveAsScreen = true;

    // sets save as report name and description to a fresh empty string
    this.saveAsReportName = "";
    this.saveAsReportDescription = "";
  }

  /**
   * This method is responsible for closing the save as popup screen by setting the boolean responsible for toggling the view of the save as popup to false, by clicking the "Go back" button
   */
  closeSaveAsPopup(){
    this.showSaveAsScreen = false;

    // sets both booleans for showing popup messages to false
    this.showSaveAsReportPopupMessageError = false;
    this.showSaveAsReportPopupMessageSuccess = false;
  }

  // boolean is responsible for toggling save screen popup
  showSaveScreen: boolean = false;

  /**
   * This method is responsible for toggling the save report popup by setting the boolean responsible for showing the popup to true, by clicking on the "Save" button on the UI
   */
  onSave() {
    this.showSaveScreen = true;
  }

  /**
   * This method is responsible for closing the save report popup by setting the boolean responsible for showing the popup to false
   */
  closeSavePopup() {
    this.showSaveScreen = false;

    // sets booth booleans for showing popup messages to false
    this.showSaveReportPopupMessageError = false;
    this.showSaveReportPopupMessageSuccess = false;
  }


  // String for save as report popup error and success messages are created and initially set to an empty string
  saveAsReportPopupMessageSuccess: string = "";
  saveAsReportPopupMessageError: string = "";

  // booleans for showing success and error popup messages are created, initially set to false
  showSaveAsReportPopupMessageSuccess: boolean = false;
  showSaveAsReportPopupMessageError: boolean = false;

  /**
   * This method is responsible for the logic of saving a report as, some validation occurs first, and then the data is put into a
   * payload object and passed into a method within the expense service that sends the data to the backend to be processed and saved.
   */
  saveReportAs() {

    // this boolean returns the regex of the saveAsReportName testing if its valid
    const isAlphaNumeric: boolean = /^[a-zA-Z0-9 ']+$/.test(this.saveAsReportName.trim());

    // conditional checks if saveAsReportName is falsy or empty
    if (!this.saveAsReportName || this.saveAsReportName.trim() === "") {
      // sets boolean to show error message to true
      this.showSaveAsReportPopupMessageError = true;
      // sets error message and returns from method
      this.saveAsReportPopupMessageError = "report must include name before saving.";
      return;
    }

    // conditional checks if saveAsReportName is not alphanumeric
    if (!isAlphaNumeric) {
      // sets boolean to show error message to true
      this.showSaveAsReportPopupMessageError = true;
      // sets error message and returns from method
      this.saveAsReportPopupMessageError = "report name must only contain letters and numbers.";
      return;
    }

    // conditional checks if there are no ExpenseStreams in the expenseEntries Array by checking its length to see if its zero
    if (this.expenseEntries.length == 0) {
      // sets boolean to show error message to true
      this.showSaveAsReportPopupMessageError = true;
      // sets error message and returns from method
      this.saveAsReportPopupMessageError = "cannot save report with zero entries.";
      return;
    }

    // payload object that holds report name, description, and array of ExpenseStreams to be passed into ExpenseService method
    const payload = {
      myReportName: this.saveAsReportName,
      myReportDescription: this.saveAsReportDescription,
      myExpenseReportData: this.expenseEntries
    }

    // calls saveAsExpenseReportDate() method from ExpenseService and passes in payload
    this.expenseService.saveAsExpenseReportData(payload).subscribe({

      // response if successful
      next: (response: any) => {
        // saves response method from backend
        this.saveAsReportPopupMessageSuccess = response.responseMessage;
        // toggles boolean that shows success message to true
        this.showSaveAsReportPopupMessageSuccess = true;

        // sets error message to empty string and hides the popup by changing boolean to false
        this.saveAsReportPopupMessageError = "";
        this.showSaveAsReportPopupMessageError = false;

        // sets currentReportName to the saveAsReportName
        this.currentReportName = this.saveAsReportName;

        this.isButtonDisabled = false;
        this.tempStreamData = [];

        // calls addExpenseEntryIds() method and passes the iDs that were received from the backend to be added to the ExpenseStreams on the front end
        this.addExpenseEntryIds(response.expenseStreamIds);
      },

      // response if there's an error
      error: (err: any) => {
        // displays save as report error message and changes boolean to show popup message error to true
        this.saveAsReportPopupMessageError = err.error?.message || 'An error occurred';
        this.showSaveAsReportPopupMessageError = true;
      }
    });
  }

  // booleans that are responsible for showing save report popup error and success message are created and set to false initially
  showSaveReportPopupMessageError: boolean = false;
  showSaveReportPopupMessageSuccess: boolean = false;

  // save report popup success and error strings are created and set to empty strings initially
  saveReportPopupMessageSuccess: string = "";
  saveReportPopupMessageError: string = "";

  /**
   * This method is responsible for the logic of saving a report, some validation occurs first, and then the data is put into
   * a payload object to be passed into a method within the expense service that sends data to the backend to be processed and saved.
   */
  saveReport() {

    // conditional checks if the currentReportName is empty
    if (this.currentReportName === "" || this.currentReportName.trim() === "") {
      // boolean to show save report popup message error is set to true and string with a relevant error message is set, then returns fro the method
      this.showSaveReportPopupMessageError = true;
      this.saveReportPopupMessageError = "No report selected. Cannot save.";
      return;
    }

    // payload object that holds the ExpenseReport data being sent to the backend, this includes the currentReportName and the array of ExpenseStreams
    const payload = {
      myReportName: this.currentReportName,
      myExpenseReportData: this.expenseEntries
    }

    // calls the saveExpenseReportData() method from the ExpenseService and passes the payload data
    this.expenseService.saveExpenseReportData(payload).subscribe({

      // response if successful
      next: (response: any) => {
        // response success message from the backend is saved and the boolean that controls the visibility of the save expense report popup message is set to true
        this.saveReportPopupMessageSuccess = response.responseMessage;
        this.showSaveReportPopupMessageSuccess = true;

        // the save report popup error message is set to an empty string and the boolean that toggles its visibility is set to false
        this.saveReportPopupMessageError = "";
        this.showSaveReportPopupMessageError = false;

        this.isButtonDisabled = false;
        this.tempStreamData = [];

        // addExpenseEntryIds() method is called with Ids from the backend passed into it to be added to the ExpenseStreams
        this.addExpenseEntryIds(response.expenseStreamIds);

      },

      // response if there's an error
      error: (err: any) => {
        // error message and error message popup boolean set to true
        this.saveReportPopupMessageError = err.error?.message || 'An error occurred';
        this.showSaveReportPopupMessageError = true;
      }
    });
  }

  // booleans that show deleteReportSuccess, popup success and error messages are created and set to false initially
  deleteReportSuccess: boolean = false;
  showDeleteReportPopupMessageError: boolean = false;
  showDeleteReportPopupMessageSuccess: boolean = false;

  // the delete report popup success and error message strings are created and set to an empty string
  deleteReportPopupMessageSuccess: string = "";
  deleteReportPopupMessageError: string = "";

  /**
   * This method is responsible for the logic of deleting a ExpenseReport a user selected. Some validation occurs first
   * and then the data needed to delete the report is passed into a payload object to be passed into a service method of the ExpenseService
   * to be sent to the backend to be processed.
   */
  deleteReport() {

    // conditional checks if the currentReportName is empty
    if (this.currentReportName === "" || this.currentReportName.trim() === "") {
      // boolean controlling popup error message visibility is set to true along with defining the error message and then the method is returned
      this.showDeleteReportPopupMessageError = true;
      this.deleteReportPopupMessageError = "No report selected. Cannot delete.";
      return;
    }

    // payload object created holding the reportName
    const payload = {
      myReportName: this.currentReportName,
    }

    // the deleteExpenseReportData() method from the ExpenseService is called with the payload being passed into it
    this.expenseService.deleteExpenseReportData(payload).subscribe({

      // response if successful
      next: (response: any) => {
        // boolean saying if report deletion is success is set to true
        this.deleteReportSuccess = true;
        // popup success message is saved along with boolean that controls the visibility of the popup success message is set to true
        this.deleteReportPopupMessageSuccess = response.response;
        this.showDeleteReportPopupMessageSuccess = true;

        // the error message boolean is set to false
        this.showDeleteReportPopupMessageError = false;

        // currentReportName is set to an empty string and the array expenseEntries that holds the ExpenseStreams is set to an empty array
        this.currentReportName = "";
        this.expenseEntries = [];
        this.tempStreamData = [];
        this.isButtonDisabled = false;
      },

      // response if error
      error: (err: any) => {
        // deletion is false
        this.deleteReportSuccess = false;

        // error message and boolean controlling error message popup visibility is set to true
        this.deleteReportPopupMessageError = err.response;
        this.showDeleteReportPopupMessageError = true;
      }
    })
  }


  // array that holds all reports data
  reportsData: any[] = [];

  /**
   * This method is responsible for fetching all of a users ExpenseReports from the backend
   */
  loadAllReports() {

    // calls the getExpenseReports() method from the ExpenseService
    this.expenseService.getExpenseReports().subscribe({

      // response if successful
      next: (data) => {
        // grabs report data from response and saves it in reportsData array
        this.reportsData = data.expenseReports;
      },

      // response if theres an error
      error: (error) => {
        console.error("Error fetching reports", error);
      }
    });
  }

  /**
   * This method is responsible for fetching a specific reports data from the backend which would be the report's ExpenseStreams.
   */
  loadReport() {

    // conditional checks if the selectedReportRowIndex is a number (meaning a row was selected)
    if (typeof this.selectedReportRowIndex === "number") {

      // creates a ExpenseReport and sets it to the ExpenseReport in the reportsData array at the selectedReportRowIndex
      let expenseReport: ExpenseReport = this.reportsData.at(this.selectedReportRowIndex);

      // the reportId of the selected ExpenseReport is saved in this variable
      let reportId = expenseReport.expenseReportId;

      // calls the getExpenseReport() method from the ExpenseService and passes the reportId into it
      this.expenseService.getExpenseReport(reportId).subscribe({

        // response if successful
        next: (data) => {
          this.totalExpense = 0;
          this.totalExpenseString = "$0";
          // saves the report name and data from the response from the backend
          this.currentReportName = data.expenseReportName;
          this.expenseEntries = data.expenseStreams;

          this.tempStreamData = [];
          this.isButtonDisabled = false;

          // calls the calculateTotalExpenseOnLoadReportData() to calculate the totalExpense method and closes the load report popup
          this.calculateTotalExpenseOnLoadReportData();
          this.closeLoadReportPopup();
        },

        // response if error
        error: (error) => {
          console.error("Error fetching report", error);
        }

      });
    }

  }

  getExpenseCategories() {

    this.expenseService.getExpenseCategories().subscribe({

      next: (data) => {
        this.expenseCategories = data.categories;
      },

      error: (error) => {
        console.error("Error fetching expense categories", error);
      }

    });
  }

}




