import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {BudgetStream} from "../../models/budget-stream.model";
import {BudgetService} from "../../services/budget-service/budget.service";
import {BudgetReport} from "../../models/budget-report.model";
import {FormsModule} from "@angular/forms";
import {NgForOf, NgIf} from "@angular/common";
import {IncomeStream} from "../../models/income-stream.model";
import {BudgetCategory} from "../../models/budget-category.model";

@Component({
  selector: 'app-budget-tracker',
  standalone: true,
  imports: [
    FormsModule,
    NgForOf,
    NgIf
  ],
  providers: [BudgetService],
  templateUrl: './budget-tracker.component.html',
  styleUrl: './budget-tracker.component.css'
})
/**
 * The BudgetTrackerComponent Class is responsible for controlling all logic related to the BudgetTracker component, including toggling
 * visibility of popups and messages, calculating totals, setting and changing values of different variables with the component, and fetching and sending
 * data to the backend via the BudgetService.
 */
export class BudgetTrackerComponent implements OnInit {

  // BudgetStream object initialized to be used in the BudgetTrackerComponent
  budgetStream: BudgetStream = {
    budgetStreamId: 0,
    budgetStreamName: '',
    budgetStreamAmount: 0,
    budgetStreamCategory: '',
    budgetStreamDescription: ''
  };

  // Array to hold the budget data that will be displayed to the user on the BudgetTracker screen
  budgetEntries: any[] = [];

  // constructor injects the ChangeDetectorRef and the BudgetService
  constructor(private cd: ChangeDetectorRef, private budgetService: BudgetService) {

  }

  budgetCategories: BudgetCategory[] = [];
  ngOnInit() {
    this.getBudgetCategories();
  }

  /**
   * This method adds ids to the budgetEntries that were sent from the backend
   * @param iDs - iDs retrieved from the backend
   */
  addBudgetEntryIds(iDs: number[]) {

    // creates an array to hold budgetEntries with iDs
    let budgetEntriesWithIds: any[] = [];

    // for loop iterates through each budgetEntry
    for (let i = 0; i < this.budgetEntries.length; i++) {
      // creates BudgetStream that is set to the budgetEntry at index i
      let currentBudgetStream: BudgetStream = this.budgetEntries.at(i);

      // sets the id of the currentBudgetStream at index i to the value of iDs at index i
      currentBudgetStream.budgetStreamId = <number>iDs.at(i);

      // pushes the currentBudgetStream into the budgetEntriesWithIds array
      budgetEntriesWithIds.push(currentBudgetStream);
    }

    // sets the budgetEntries array to the budgetEntriesWithIds array
    this.budgetEntries = budgetEntriesWithIds;
  }

  /**
   * This method changes the showAddBudgetStreamForm to true to show the add budget form
   * when the "Add Budget" button is clicked on the UI
   */
  onAddBudgetStream() {
    this.showAddBudgetStreamForm = true;
  }

  // boolean declared that will help toggle showing the Add Budget Stream form in the UI
  showAddBudgetStreamForm: boolean = false;

  /**
   * This method adds a budgetStream to the BudgetTracker UI
   */
  addBudgetStream() {

    // budgetValue stores the budgetStreamAmount
    let budgetValue: number = this.budgetStream.budgetStreamAmount;

    // this conditional checks if an existing budget stream is being edited
    if (this.isEditingExistingBudgetStream && typeof this.selectedRowIndex === "number") {

      // sets the budgetEntry at the selectedRowIndex to the budgetStream
      this.budgetEntries[this.selectedRowIndex] = this.budgetStream;

      // calculateTotalBudget() method is called to update the total budget
      this.calculateTotalBudget(budgetValue - this.previousBudgetStreamValue);

      // after budgetStream is edited, the boolean telling whether its being edited or not is set to false
      this.isEditingExistingBudgetStream = false;

    } else {

      // if adding a new budget stream, we add the object to the entries array
      this.budgetEntries.push(this.budgetStream);

      // calls calculateTotalBudget() method to add the value to the current budget
      this.calculateTotalBudget(budgetValue);
    }

    // regardless if adding a new entry or editing an existing, after the data is added, the fields reset to their default value
    this.budgetStream = {budgetStreamId: 0, budgetStreamName: '', budgetStreamAmount: 0, budgetStreamCategory: '', budgetStreamDescription: ''};
  }

  /**
   * This method is responsible for closing the Add BudgetStream form by toggling the boolean that shows it on the UI to false
   */
  closeAddBudgetStreamForm() {
    this.showAddBudgetStreamForm = false;
  }

  // this boolean helps tells whether the ExistingBudgetStream is being edited or not.
  isEditingExistingBudgetStream = false;

  // this int keeps track of the previous BudgetStreamValue
  previousBudgetStreamValue: number = 0;

  /**
   * This method is responsible for editing a BudgetStream, and updating the BudgetStream on the UI
   */
  editBudgetStream() {

    // conditional checks if the selectedRowIndex is a number
    if (typeof this.selectedRowIndex === "number") {

      // created a BudgetStream that will be the selectedBudgetStream and is set to the budgetEntry at the selectedRowIndex
      let selectedBudgetStream: BudgetStream = this.budgetEntries.at(this.selectedRowIndex);

      // sets the budgetStream fields of the BudgetTracker to the field values of the selectedBudgetStream
      this.budgetStream.budgetStreamId = selectedBudgetStream.budgetStreamId;
      this.budgetStream.budgetStreamName = selectedBudgetStream.budgetStreamName;
      this.budgetStream.budgetStreamAmount = selectedBudgetStream.budgetStreamAmount;
      this.budgetStream.budgetStreamCategory = selectedBudgetStream.budgetStreamCategory;
      this.budgetStream.budgetStreamDescription = selectedBudgetStream.budgetStreamDescription;

      // sets the previous BudgetStreamValue to the selectedBudgetStream's amount
      this.previousBudgetStreamValue = selectedBudgetStream.budgetStreamAmount;

      // sets booleans of isEditingExistingBudgetStream and showAddBudgetStreamForm to true
      this.isEditingExistingBudgetStream = true;
      this.showAddBudgetStreamForm = true;
    }
  }

  /**
   * This method is responsible for deleting a BudgetStream from the IncomeEntries array and update the UI
   */
  deleteBudgetStream() {

    // this conditional checks if the selectedRowIndex is a number
    if (typeof this.selectedRowIndex === "number") {

      // creates a BudgetStream is sets it to the BudgetStream in the budgetEntries array at the selectedRowIndex
      let budgetStream: BudgetStream = this.budgetEntries.at(this.selectedRowIndex);

      // stores the value of the budgetStream into the budgetValue variable
      let budgetValue: number = budgetStream.budgetStreamAmount * -1;

      // calls calculateTotalBudget() method to update the totalBudget after deleting the BudgetStream
      this.calculateTotalBudget(budgetValue);

      // creates a new array to store the updated BudgetEntries after deleting the BudgetStream
      let newBudgetEntries = [];

      // for loop iterates through each BudgetStream in the budgetEntries array and adds them to the newBudgetEntries array, besides the BudgetStream at index i (the one deleted)
      for (let i = 0; i < this.budgetEntries.length; i++) {
        if (i != this.selectedRowIndex) {``
          newBudgetEntries.push(this.budgetEntries[i]);
        }
      }

      // sets the budgetEntries array to the newBudgetEntries array
      this.budgetEntries = newBudgetEntries;
      this.cd.detectChanges();
    }
  }

  // this boolean controls whether the Delete Budget Report popup appears on the UI
  showDeleteBudgetReportPopup: boolean = false;

  /**
   * This method is responsible for toggling booleans to show the Delete Budget Report Popup, and the corresponding popup messages
   * When the "Delete" button is clicked on the UI.
   */
  onDelete() {
    this.showDeleteBudgetReportPopup = true;
    this.showDeleteReportPopupMessageSuccess = false;
    this.showDeleteReportPopupMessageError = false;

  }

  /**
   * This method is responsible for closing the Delete Budget Report popup, by toggling the corresponding boolean to false when the "Go Back" button is clicked
   */
  closeDeleteBudgetReportPopup() {
    this.showDeleteBudgetReportPopup = false;
  }

  // stores totalBudget and totalBudgetString
  totalBudget: number = 0;
  totalBudgetString: string = "$0";

  /**
   * This method calculates the totalBudget by adding each new BudgetStreams Budget Amount to the totalBudget
   * @param budget - the value of the Budget Amount in the current BudgetStream
   */
  calculateTotalBudget(budget: number) {

    // adds the budget to the totalBudget
    this.totalBudget = this.totalBudget + budget;

    // used to format a $ to the totalBudget value (this will be displayed to the user)
    this.totalBudgetString = "$" + this.totalBudget.toFixed();
  }

  /**
   * This method is responsible for calculating the totalBudget when the BudgetReport with its BudgetStreams are initially loaded in or reloaded into the BudgetTracker UI
   */
  calculateTotalBudgetOnLoadReportData() {
    this.totalBudget = 0;
    this.totalBudgetString = "$0";
    // conditional iterates through each BudgetStream in the budgetEntries array
    for (let i = 0; i < this.budgetEntries.length; i++) {

      // creates a BudgetStream that will represent the current BudgetStream in the loop that will store the BudgetStream at index i of the budgetEntries array
      let budgetStream: BudgetStream = this.budgetEntries[i];

      // adds the budgetStreamAmount from the current BudgetStream to the totalBudget
      this.totalBudget = this.totalBudget + budgetStream.budgetStreamAmount;
    }
    // formats the totalBudgetString to include the $ plus the value (this will be shown on the UI)
    this.totalBudgetString = "$" + this.totalBudget;
  }

  // stores the selectedRowIndex a user clicks on when interacting with the BudgetStream on the BudgetTracker
  selectedRowIndex: number | null = null;

  /**
   * This method is responsible for setting the value of selectedRowIndex to the index of the BudgetStream the user clicked on in the UI
   * @param index - index of the BudgetStream in the BudgetTracker UI
   */
  selectRow(index: number) {
    this.selectedRowIndex = this.selectedRowIndex === index ? null : index;
  }

  // stores the selectedReportRowIndex a user clicks on when interacting with the BudgetReports on the BudgetReports page
  selectedReportRowIndex: number | null = null;

  /**
   * This method is responsible for setting the value of selectedReportRowIndex to the index of the BudgetReport the user clicked on iin the UI
   * @param index - index of the BudgetReport in the BudgetTracker UI
   */
  selectReportRow(index: number) {
    this.selectedReportRowIndex = this.selectedReportRowIndex === index ? null : index;
  }

  // boolean controls the visibility of the Load Report popup that contains all the users BudgetReports
  showLoadReportPopup: boolean = false;

  /**
   * This method is responsible for toggling the Budget Report popup by setting its corresponding boolean that controls the visibility to true when the "Load" button is clicked on the UI
   * also calls the loadAllReports() method
   */
  onLoad() {
    this.showLoadReportPopup = true;
    this.loadAllReports();
  }

  /**
   * This method is responsible for closing the Budget Report popup by setting its corresponding boolean that controls the visibility to false when the "Go Back" button is clicked.
   */
  closeLoadReportPopup() {
    this.showLoadReportPopup = false;
  }

  // this stores the search term the user will enter into the text field
  searchTerm: string = "";
  // stores the tempReportData needed to roll back the BudgetTracker to its original data after clearing the search term
  tempReportData: any[] = [];

  /**
   * This method is responsible for handling logic behind searching for a BudgetReport in the BudgetReport list in the Budget Report popup.
   */
  onSearch() {
    // this array holds the BudgetReports that meet the search term
    let searchReportData: any[] = [];

    // for loop iterates through all reports and selects each report that meets the search term and adds it to the searchReportData array
    for (let i = 0; i < this.reportsData.length; i++) {
      // creates a BudgetReport that is set to the BudgetReport in the array reportsData at index i
      let budgetReport: BudgetReport = this.reportsData[i];

      // if the current BudgeReport name starts with the search term, then its added to the searchReportData array
      if (budgetReport.budgetReportName.startsWith(this.searchTerm)) {
        searchReportData.push(budgetReport);
      }
    }
    // sets the tempReportData array to the reportsData array with all the BudgetReports
    this.tempReportData = this.reportsData;

    // sets the reportsData array to the searchReportData array with the BudgetReports that match the search term
    this.reportsData = searchReportData;
  }

  /**
   * This method is responsible for clearing the search bar (search term) and resetting the reportsData back to its original which was stored in the tempReportData
   */
  onClearSearch() {
    this.reportsData = this.tempReportData;
    this.searchTerm = "";
  }

  // stores the search term to filter the BudgetStreams
  reportDataSearchTerm: string = "";
  // stores the BudgetStreams in the tempStreamData array to reset the BudgetStreams after reseting the search bar
  tempStreamData: any[] = [];
  // stores the streamFilter which determines what search filter is applied to the BudgetStreams in the BudgetTracker
  streamFilter: string = 'default';

  isButtonDisabled: boolean = false;
  isSearched: boolean = false;

  /**
   * This method is responsible for processing the logic of searching for a BudgetStream in the BudgetTracker application
   * and showing the relevant BudgetStreams after searching based on filer and search term.
   */
  onReportStreamSearch() {
    // This array stores BudgetStreams that meet the search term and filter
    let searchStreamData: any[] = [];

    if (this.isSearched) {
      return;
    }

    // conditional checks if there are no IncomeStreams in the incomeEntries array, if so returns from method
    if (this.budgetEntries.length == 0) {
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

      // for loop iterates through the BudgetStreams in the budgetEntries array
      for (let i = 0; i < this.budgetEntries.length; i++) {

        // BudgetStream is created and is set to the BudgetStream in the budgetEntries array at index i
        let budgetStream: BudgetStream = this.budgetEntries[i];

        // conditional checks if the current budgetStreamName starts with the search term, if so it pushes it into the searchStreamData array
        if (budgetStream.budgetStreamName.startsWith(this.reportDataSearchTerm)) {
          searchStreamData.push(budgetStream);
        }
      }
    }

    // conditional checks if the filter is "category"
    if (this.streamFilter == "category") {

      // for loop iterates through the BudgetStreams in the budgetEntries array
      for (let i = 0; i < this.budgetEntries.length; i++) {

        // BudgetStream is created and is set to the BudgetStream in the budgetEntries array at index i
        let budgetStream: BudgetStream = this.budgetEntries[i];

        // conditional checks if the current budgetStreamCategory starts with the search term, if so it pushes it into the searchStreamData array
        if (budgetStream.budgetStreamCategory == this.reportDataSearchTerm) {
          searchStreamData.push(budgetStream);
        }
      }
    }

    // sets the tempStreamData array to the budgetEntries array
    this.tempStreamData = this.budgetEntries;
    // sets the budgetEntries array to the searchStreamData array that contain the BudgetStreams that match the search term
    this.budgetEntries = searchStreamData;
    // resets the reportDataSearchTerm to an empty string
    this.reportDataSearchTerm = "";

    this.isButtonDisabled = true;
    this.isSearched = true;
  }

  /**
   * This method is responsible for clearing the search bar when the "clear" button is clicked
   */
  onClearReportStreamSearch() {

    // conditional checks if the stream filter is not default, if so, it sets the budgetEntries back to its original using the stored tempStreamData
    if (this.streamFilter != "default" && this.tempStreamData.length != 0) {
      this.budgetEntries = this.tempStreamData;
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
   * This method is responsible clearing the current BudgetReport.
   */
  clearReport() {
    // Clears the budgetEntries array that holds the BudgetStreams
    this.budgetEntries = [];
    this.tempStreamData = [];

    // sets the totalBudget and its totalBudgetString to zero
    this.totalBudget = 0;
    this.totalBudgetString = "$0";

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
    // sets the budgetEntries array to empty
    this.budgetEntries = [];
    this.tempStreamData = [];
    // sets the currentReportName to an empty string
    this.currentReportName = "";

    // sets the totalBudget and its totalBudgetString to 0
    this.totalBudget = 0;
    this.totalBudgetString = "$0";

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
   * payload object and passed into a method within the budget service that sends the data to the backend to be processed and saved.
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

    // conditional checks if there are no BudgetStreams in the budgetEntries Array by checking its length to see if its zero
    if (this.budgetEntries.length == 0) {
      // sets boolean to show error message to true
      this.showSaveAsReportPopupMessageError = true;
      // sets error message and returns from method
      this.saveAsReportPopupMessageError = "cannot save report with zero entries.";
      return;
    }

    // payload object that holds report name, description, and array of BudgetStreams to be passed into BudgetService method
    const payload = {
      myReportName: this.saveAsReportName,
      myReportDescription: this.saveAsReportDescription,
      myBudgetReportData: this.budgetEntries
    }

    // calls saveAsBudgetReportDate() method from BudgetService and passes in payload
    this.budgetService.saveAsBudgetReportData(payload).subscribe({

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

        // calls addBudgetEntryIds() method and passes the iDs that were received from the backend to be added to the BudgetStreams on the front end
        this.addBudgetEntryIds(response.budgetStreamIds);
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
   * a payload object to be passed into a method within the budget service that sends data to the backend to be processed and saved.
   */
  saveReport() {

    // conditional checks if the currentReportName is empty
    if (this.currentReportName === "" || this.currentReportName.trim() === "") {
      // boolean to show save report popup message error is set to true and string with a relevant error message is set, then returns fro the method
      this.showSaveReportPopupMessageError = true;
      this.saveReportPopupMessageError = "No report selected. Cannot save.";
      return;
    }

    // payload object that holds the BudgetReport data being sent to the backend, this includes the currentReportName and the array of BudgetStreams
    const payload = {
      myReportName: this.currentReportName,
      myBudgetReportData: this.budgetEntries
    }

    // calls the saveBudgetReportData() method from the BudgetService and passes the payload data
    this.budgetService.saveBudgetReportData(payload).subscribe({

      // response if successful
      next: (response: any) => {
        // response success message from the backend is saved and the boolean that controls the visibility of the save budget report popup message is set to true
        this.saveReportPopupMessageSuccess = response.responseMessage;
        this.showSaveReportPopupMessageSuccess = true;

        // the save report popup error message is set to an empty string and the boolean that toggles its visibility is set to false
        this.saveReportPopupMessageError = "";
        this.showSaveReportPopupMessageError = false;

        this.isButtonDisabled = false;
        this.tempStreamData = [];

        // addBudgetEntryIds() method is called with Ids from the backend passed into it to be added to the BudgetStreams
        this.addBudgetEntryIds(response.budgetStreamIds);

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
   * This method is responsible for the logic of deleting a BudgetReport a user selected. Some validation occurs first
   * and then the data needed to delete the report is passed into a payload object to be passed into a service method of the BudgetService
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

    // the deleteBudgetReportData() method from the BudgetService is called with the payload being passed into it
    this.budgetService.deleteBudgetReportData(payload).subscribe({

      // response if successful
      next: (response: any) => {
        // boolean saying if report deletion is success is set to true
        this.deleteReportSuccess = true;
        // popup success message is saved along with boolean that controls the visibility of the popup success message is set to true
        this.deleteReportPopupMessageSuccess = response.response;
        this.showDeleteReportPopupMessageSuccess = true;

        // the error message boolean is set to false
        this.showDeleteReportPopupMessageError = false;

        // currentReportName is set to an empty string and the array budgetEntries that holds the BudgetStreams is set to an empty array
        this.currentReportName = "";
        this.budgetEntries = [];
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
   * This method is responsible for fetching all of a users BudgetReports from the backend
   */
  loadAllReports() {

    // calls the getBudgetReports() method from the BudgetService
    this.budgetService.getBudgetReports().subscribe({

      // response if successful
      next: (data) => {
        // grabs report data from response and saves it in reportsData array
        this.reportsData = data.budgetReports;
      },

      // response if theres an error
      error: (error) => {
        console.error("Error fetching reports", error);
      }
    });
  }

  /**
   * This method is responsible for fetching a specific reports data from the backend which would be the report's BudgetStreams.
   */
  loadReport() {

    // conditional checks if the selectedReportRowIndex is a number (meaning a row was selected)
    if (typeof this.selectedReportRowIndex === "number") {

      // creates a BudgetReport and sets it to the BudgetReport in the reportsData array at the selectedReportRowIndex
      let budgetReport: BudgetReport = this.reportsData.at(this.selectedReportRowIndex);

      // the reportId of the selected BudgetReport is saved in this variable
      let reportId = budgetReport.budgetReportId;

      // calls the getBudgetReport() method from the BudgetService and passes the reportId into it
      this.budgetService.getBudgetReport(reportId).subscribe({

        // response if successful
        next: (data) => {
          this.totalBudget = 0;
          this.totalBudgetString = "$0";
          // saves the report name and data from the response from the backend
          this.currentReportName = data.budgetReportName;
          this.budgetEntries = data.budgetStreams;

          this.tempStreamData = [];
          this.isButtonDisabled = false;

          // calls the calculateTotalBudgetOnLoadReportData() to calculate the totalBudget method and closes the load report popup
          this.calculateTotalBudgetOnLoadReportData();
          this.closeLoadReportPopup();
        },

        // response if error
        error: (error) => {
          console.error("Error fetching report", error);
        }

      });
    }

  }

  getBudgetCategories() {

    this.budgetService.getBudgetCategories().subscribe({

      next: (data) => {
        this.budgetCategories = data.categories;
      },

      error: (error) => {
        console.error("Error fetching budget categories", error);
      }

    });
  }

}

