import {ChangeDetectorRef, Component, OnInit, Output} from '@angular/core';
import {NgForOf, NgIf} from "@angular/common";
import {FormsModule} from "@angular/forms";
import {IncomeStream} from "../../models/income-stream.model";
import {IncomeService} from "../../services/income-service/income.service";
import {IncomeReport} from "../../models/income-report.model";
import {BudgetReport} from "../../models/budget-report.model";
import {IncomeCategory} from "../../models/income-category.model";

@Component({
  selector: 'app-income-tracker',
  standalone: true,
  imports: [
    NgIf,
    NgForOf,
    FormsModule
  ],
  providers: [IncomeService],
  templateUrl: './income-tracker.component.html',
  styleUrl: './income-tracker.component.css'
})
/**
 * The IncomeTrackerComponent Class is responsible for controlling all logic related to the IncomeTracker component, including toggling
 * visibility of popups and messages, calculating totals, setting and changing values of different variables with the component, and fetching and sending
 * data to the backend via the IncomeService.
 */
export class IncomeTrackerComponent implements OnInit {

  // IncomeStream object initialized to be used in the IncomeTrackerComponent
  incomeStream: IncomeStream = {
    incomeStreamId: 0,
    incomeStreamName: '',
    incomeStreamAmount: 0,
    incomeStreamDate: new Date().toLocaleDateString(),
    incomeStreamCategory: '',
    incomeStreamDescription: ''
  };

  // Array to hold the income data that will be displayed to the user on the IncomeTracker screen
  incomeEntries: any[] = [];

  // constructor injects the ChangeDetectorRef and the IncomeService
  constructor(private cd: ChangeDetectorRef, private incomeService: IncomeService) {

  }

  incomeCategories: IncomeCategory[] = [];
  ngOnInit() {
    this.getIncomeCategories();

  }

  /**
   * This method adds ids to the incomeEntries that were sent from the backend
   * @param iDs - iDs retrieved from the backend
   */
  addIncomeEntryIds(iDs: number[]) {

    // creates an array to hold incomeEntries with iDs
    let incomeEntriesWithIds: any[] = [];

    // for loop iterates through each incomeEntry
    for (let i = 0; i < this.incomeEntries.length; i++) {
      // creates IncomeStream that is set to the incomeEntry at index i
      let currentIncomeStream: IncomeStream = this.incomeEntries.at(i);

      // sets the id of the currentIncomeStream at index i to the value of iDs at index i
      currentIncomeStream.incomeStreamId = <number>iDs.at(i);

      // pushes the currentIncomeStream into the incomeEntriesWithIds array
      incomeEntriesWithIds.push(currentIncomeStream);
    }

    // sets the incomeEntries array to the incomeEntriesWithIds array
    this.incomeEntries = incomeEntriesWithIds;
  }

  /**
   * This method changes the showAddIncomeStreamForm to true to show the add income form
   * when the "Add Income" button is clicked on the UI
   */
  onAddIncomeStream() {
    this.showAddIncomeStreamForm = true;
  }

  // boolean declared that will help toggle showing the Add Income Stream form in the UI
  showAddIncomeStreamForm: boolean = false;

  /**
   * This method adds a incomeStream to the IncomeTracker UI
   */
  addIncomeStream() {

    // incomeValue stores the incomeStreamAmount
    let incomeValue: number = this.incomeStream.incomeStreamAmount;

    // this conditional checks if an existing income stream is being edited
    if (this.isEditingExistingIncomeStream && typeof this.selectedRowIndex === "number") {

      // sets the incomeEntry at the selectedRowIndex to the incomeStream
      this.incomeEntries[this.selectedRowIndex] = this.incomeStream;

      // calculateTotalIncome() method is called to update the total income
      this.calculateTotalIncome(incomeValue - this.previousIncomeStreamValue);

      // after incomeStream is edited, the boolean telling whether its being edited or not is set to false
      this.isEditingExistingIncomeStream = false;

    } else {

      // if adding a new income stream, we add the object to the entries array
      this.incomeEntries.push(this.incomeStream);

      // calls calculateTotalIncome() method to add the value to the current income
      this.calculateTotalIncome(incomeValue);
    }

    // regardless if adding a new entry or editing an existing, after the data is added, the fields reset to their default value
    this.incomeStream = {incomeStreamId: 0, incomeStreamName: '', incomeStreamAmount: 0, incomeStreamDate: new Date().toLocaleDateString(),
      incomeStreamCategory: '', incomeStreamDescription: ''};
  }

  /**
   * This method is responsible for closing the Add IncomeStream form by toggling the boolean that shows it on the UI to false
   */
  closeAddIncomeStreamForm() {
    this.showAddIncomeStreamForm = false;
  }

  // this boolean helps tells whether the ExistingIncomeStream is being edited or not.
  isEditingExistingIncomeStream = false;

  // this int keeps track of the previous IncomeStreamValue
  previousIncomeStreamValue: number = 0;

  /**
   * This method is responsible for editing a IncomeStream, and updating the IncomeStream on the UI
   */
  editIncomeStream() {

    // conditional checks if the selectedRowIndex is a number
    if (typeof this.selectedRowIndex === "number") {

      // created a IncomeStream that will be the selectedIncomeStream and is set to the incomeEntry at the selectedRowIndex
      let selectedIncomeStream: IncomeStream = this.incomeEntries.at(this.selectedRowIndex);

      // sets the incomeStream fields of the IncomeTracker to the field values of the selectedIncomeStream
      this.incomeStream.incomeStreamId = selectedIncomeStream.incomeStreamId;
      this.incomeStream.incomeStreamName = selectedIncomeStream.incomeStreamName;
      this.incomeStream.incomeStreamAmount = selectedIncomeStream.incomeStreamAmount;
      this.incomeStream.incomeStreamCategory = selectedIncomeStream.incomeStreamCategory;
      this.incomeStream.incomeStreamDate = selectedIncomeStream.incomeStreamDate;
      this.incomeStream.incomeStreamDescription = selectedIncomeStream.incomeStreamDescription;

      // sets the previous IncomeStreamValue to the selectedIncomeStream's amount
      this.previousIncomeStreamValue = selectedIncomeStream.incomeStreamAmount;

      // sets booleans of isEditingExistingIncomeStream and showAddIncomeStreamForm to true
      this.isEditingExistingIncomeStream = true;
      this.showAddIncomeStreamForm = true;
    }
  }

  /**
   * This method is responsible for deleting a IncomeStream from the IncomeEntries array and update the UI
   */
  deleteIncomeStream() {

    // this conditional checks if the selectedRowIndex is a number
    if (typeof this.selectedRowIndex === "number") {

      // creates a IncomeStream is sets it to the IncomeStream in the incomeEntries array at the selectedRowIndex
      let incomeStream: IncomeStream = this.incomeEntries.at(this.selectedRowIndex);

      // stores the value of the incomeStream into the incomeValue variable
      let incomeValue: number = incomeStream.incomeStreamAmount * -1;

      // calls calculateTotalIncome() method to update the totalIncome after deleting the IncomeStream
      this.calculateTotalIncome(incomeValue);

      // creates a new array to store the updated IncomeEntries after deleting the IncomeStream
      let newIncomeEntries = [];

      // for loop iterates through each IncomeStream in the incomeEntries array and adds them to the newIncomeEntries array, besides the IncomeStream at index i (the one deleted)
      for (let i = 0; i < this.incomeEntries.length; i++) {
        if (i != this.selectedRowIndex) {``
          newIncomeEntries.push(this.incomeEntries[i]);
        }
      }

      // sets the incomeEntries array to the newIncomeEntries array
      this.incomeEntries = newIncomeEntries;
      this.cd.detectChanges();
    }
  }

  // this boolean controls whether the Delete Income Report popup appears on the UI
  showDeleteIncomeReportPopup: boolean = false;

  /**
   * This method is responsible for toggling booleans to show the Delete Income Report Popup, and the corresponding popup messages
   * When the "Delete" button is clicked on the UI.
   */
  onDelete() {
    this.showDeleteIncomeReportPopup = true;
    this.showDeleteReportPopupMessageSuccess = false;
    this.showDeleteReportPopupMessageError = false;

  }

  /**
   * This method is responsible for closing the Delete Income Report popup, by toggling the corresponding boolean to false when the "Go Back" button is clicked
   */
  closeDeleteIncomeReportPopup() {
    this.showDeleteIncomeReportPopup = false;
  }

  // stores totalIncome and totalIncomeString
  totalIncome: number = 0;
  totalIncomeString: string = "$0";

  /**
   * This method calculates the totalIncome by adding each new IncomeStreams Income Amount to the totalIncome
   * @param income - the value of the Income Amount in the current IncomeStream
   */
  calculateTotalIncome(income: number) {

    // adds the income to the totalIncome
    this.totalIncome = this.totalIncome + income;

    // used to format a $ to the totalIncome value (this will be displayed to the user)
    this.totalIncomeString = "$" + this.totalIncome.toFixed();
  }

  /**
   * This method is responsible for calculating the totalIncome when the IncomeReport with its IncomeStreams are initially loaded in or reloaded into the IncomeTracker UI
   */
  calculateTotalIncomeOnLoadReportData() {
    this.totalIncome = 0;
    this.totalIncomeString = "$0";
    // conditional iterates through each IncomeStream in the incomeEntries array
    for (let i = 0; i < this.incomeEntries.length; i++) {

      // creates a IncomeStream that will represent the current IncomeStream in the loop that will store the IncomeStream at index i of the incomeEntries array
      let incomeStream: IncomeStream = this.incomeEntries[i];

      // adds the incomeStreamAmount from the current IncomeStream to the totalIncome
      this.totalIncome = this.totalIncome + incomeStream.incomeStreamAmount;
    }
    // formats the totalIncomeString to include the $ plus the value (this will be shown on the UI)
    this.totalIncomeString = "$" + this.totalIncome;
  }

  // stores the selectedRowIndex a user clicks on when interacting with the IncomeStream on the IncomeTracker
  selectedRowIndex: number | null = null;

  /**
   * This method is responsible for setting the value of selectedRowIndex to the index of the IncomeStream the user clicked on in the UI
   * @param index - index of the IncomeStream in the IncomeTracker UI
   */
  selectRow(index: number) {
    this.selectedRowIndex = this.selectedRowIndex === index ? null : index;
  }

  // stores the selectedReportRowIndex a user clicks on when interacting with the IncomeReports on the IncomeReports page
  selectedReportRowIndex: number | null = null;

  /**
   * This method is responsible for setting the value of selectedReportRowIndex to the index of the IncomeReport the user clicked on iin the UI
   * @param index - index of the IncomeReport in the IncomeTracker UI
   */
  selectReportRow(index: number) {
    this.selectedReportRowIndex = this.selectedReportRowIndex === index ? null : index;
  }

  // boolean controls the visibility of the Load Report popup that contains all the users IncomeReports
  showLoadReportPopup: boolean = false;

  /**
   * This method is responsible for toggling the Income Report popup by setting its corresponding boolean that controls the visibility to true when the "Load" button is clicked on the UI
   * also calls the loadAllReports() method
   */
  onLoad() {
    this.showLoadReportPopup = true;
    this.loadAllReports();
  }

  /**
   * This method is responsible for closing the Income Report popup by setting its corresponding boolean that controls the visibility to false when the "Go Back" button is clicked.
   */
  closeLoadReportPopup() {
    this.showLoadReportPopup = false;
  }

  // this stores the search term the user will enter into the text field
  searchTerm: string = "";
  // stores the tempReportData needed to roll back the IncomeTracker to its original data after clearing the search term
  tempReportData: any[] = [];

  /**
   * This method is responsible for handling logic behind searching for a IncomeReport in the IncomeReport list in the Income Report popup.
   */
  onSearch() {
    // this array holds the IncomeReports that meet the search term
    let searchReportData: any[] = [];

    // for loop iterates through all reports and selects each report that meets the search term and adds it to the searchReportData array
    for (let i = 0; i < this.reportsData.length; i++) {
      // creates a IncomeReport that is set to the IncomeReport in the array reportsData at index i
      let incomeReport: IncomeReport = this.reportsData[i];

      // if the current BudgeReport name starts with the search term, then its added to the searchReportData array
      if (incomeReport.incomeReportName.startsWith(this.searchTerm)) {
        searchReportData.push(incomeReport);
      }
    }
    // sets the tempReportData array to the reportsData array with all the IncomeReports
    this.tempReportData = this.reportsData;

    // sets the reportsData array to the searchReportData array with the IncomeReports that match the search term
    this.reportsData = searchReportData;
  }

  /**
   * This method is responsible for clearing the search bar (search term) and resetting the reportsData back to its original which was stored in the tempReportData
   */
  onClearSearch() {
    this.reportsData = this.tempReportData;
    this.searchTerm = "";
  }

  // stores the search term to filter the IncomeStreams
  reportDataSearchTerm: string = "";
  // stores the IncomeStreams in the tempStreamData array to reset the IncomeStreams after reseting the search bar
  tempStreamData: any[] = [];
  // stores the streamFilter which determines what search filter is applied to the IncomeStreams in the IncomeTracker
  streamFilter: string = 'default';

  isButtonDisabled: boolean = false;
  isSearched: boolean = false;
  /**
   * This method is responsible for processing the logic of searching for a IncomeStream in the IncomeTracker application
   * and showing the relevant IncomeStreams after searching based on filer and search term.
   */
  onReportStreamSearch() {
    // This array stores IncomeStreams that meet the search term and filter
    let searchStreamData: any[] = [];

    if (this.isSearched) {
      return;
    }


    // conditional checks if there are no IncomeStreams in the incomeEntries array, if so returns from method
    if (this.incomeEntries.length == 0) {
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

      // for loop iterates through the IncomeStreams in the incomeEntries array
      for (let i = 0; i < this.incomeEntries.length; i++) {

        // IncomeStream is created and is set to the IncomeStream in the incomeEntries array at index i
        let incomeStream: IncomeStream = this.incomeEntries[i];

        // conditional checks if the current incomeStreamName starts with the search term, if so it pushes it into the searchStreamData array
        if (incomeStream.incomeStreamName.startsWith(this.reportDataSearchTerm)) {
          searchStreamData.push(incomeStream);
        }
      }
    }

    if (this.streamFilter == "date") {
      for (let i = 0; i < this.incomeEntries.length; i++) {
        let incomeStream: IncomeStream = this.incomeEntries[i];

        if (incomeStream.incomeStreamDate == this.reportDataSearchTerm) {
          searchStreamData.push(incomeStream);
        }
      }
    }

    // conditional checks if the filter is "category"
    if (this.streamFilter == "category") {

      // for loop iterates through the IncomeStreams in the incomeEntries array
      for (let i = 0; i < this.incomeEntries.length; i++) {

        // IncomeStream is created and is set to the IncomeStream in the incomeEntries array at index i
        let incomeStream: IncomeStream = this.incomeEntries[i];

        // conditional checks if the current incomeStreamCategory starts with the search term, if so it pushes it into the searchStreamData array
        if (incomeStream.incomeStreamCategory == this.reportDataSearchTerm) {
          searchStreamData.push(incomeStream);
        }
      }
    }

    // sets the tempStreamData array to the incomeEntries array
    this.tempStreamData = this.incomeEntries;
    // sets the incomeEntries array to the searchStreamData array that contain the IncomeStreams that match the search term
    this.incomeEntries = searchStreamData;
    // resets the reportDataSearchTerm to an empty string
    this.reportDataSearchTerm = "";

    this.isButtonDisabled = true;
    this.isSearched = true;
  }

  /**
   * This method is responsible for clearing the search bar when the "clear" button is clicked
   */
  onClearReportStreamSearch() {

    // conditional checks if the stream filter is not default, if so, it sets the incomeEntries back to its original using the stored tempStreamData
    if (this.streamFilter != "default" && this.tempStreamData.length != 0) {
      this.incomeEntries = this.tempStreamData;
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
   * This method is responsible clearing the current IncomeReport.
   */
  clearReport() {
    // Clears the incomeEntries array that holds the IncomeStreams
    this.incomeEntries = [];
    this.tempStreamData = [];
    // sets the totalIncome and its totalIncomeString to zero
    this.totalIncome = 0;
    this.totalIncomeString = "$0";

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
    // sets the incomeEntries array to empty
    this.incomeEntries = [];
    this.tempStreamData = [];
    // sets the currentReportName to an empty string
    this.currentReportName = "";

    // sets the totalIncome and its totalIncomeString to 0
    this.totalIncome = 0;
    this.totalIncomeString = "$0";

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
   * payload object and passed into a method within the income service that sends the data to the backend to be processed and saved.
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

    // conditional checks if there are no IncomeStreams in the incomeEntries Array by checking its length to see if its zero
    if (this.incomeEntries.length == 0) {
      // sets boolean to show error message to true
      this.showSaveAsReportPopupMessageError = true;
      // sets error message and returns from method
      this.saveAsReportPopupMessageError = "cannot save report with zero entries.";
      return;
    }

    // payload object that holds report name, description, and array of IncomeStreams to be passed into IncomeService method
    const payload = {
      myReportName: this.saveAsReportName,
      myReportDescription: this.saveAsReportDescription,
      myIncomeReportData: this.incomeEntries
    }

    // calls saveAsIncomeReportDate() method from IncomeService and passes in payload
    this.incomeService.saveAsIncomeReportData(payload).subscribe({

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

        // calls addIncomeEntryIds() method and passes the iDs that were received from the backend to be added to the IncomeStreams on the front end
        this.addIncomeEntryIds(response.incomeStreamIds);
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
   * a payload object to be passed into a method within the income service that sends data to the backend to be processed and saved.
   */
  saveReport() {

    // conditional checks if the currentReportName is empty
    if (this.currentReportName === "" || this.currentReportName.trim() === "") {
      // boolean to show save report popup message error is set to true and string with a relevant error message is set, then returns fro the method
      this.showSaveReportPopupMessageError = true;
      this.saveReportPopupMessageError = "No report selected. Cannot save.";
      return;
    }

    // payload object that holds the IncomeReport data being sent to the backend, this includes the currentReportName and the array of IncomeStreams
    const payload = {
      myReportName: this.currentReportName,
      myIncomeReportData: this.incomeEntries
    }

    // calls the saveIncomeReportData() method from the IncomeService and passes the payload data
    this.incomeService.saveIncomeReportData(payload).subscribe({

      // response if successful
      next: (response: any) => {
        // response success message from the backend is saved and the boolean that controls the visibility of the save income report popup message is set to true
        this.saveReportPopupMessageSuccess = response.responseMessage;
        this.showSaveReportPopupMessageSuccess = true;

        // the save report popup error message is set to an empty string and the boolean that toggles its visibility is set to false
        this.saveReportPopupMessageError = "";
        this.showSaveReportPopupMessageError = false;

        this.isButtonDisabled = false;
        this.tempStreamData = [];

        // addIncomeEntryIds() method is called with Ids from the backend passed into it to be added to the IncomeStreams
        this.addIncomeEntryIds(response.incomeStreamIds);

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
   * This method is responsible for the logic of deleting a IncomeReport a user selected. Some validation occurs first
   * and then the data needed to delete the report is passed into a payload object to be passed into a service method of the IncomeService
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

    // the deleteIncomeReportData() method from the IncomeService is called with the payload being passed into it
    this.incomeService.deleteIncomeReportData(payload).subscribe({

      // response if successful
      next: (response: any) => {
        // boolean saying if report deletion is success is set to true
        this.deleteReportSuccess = true;
        // popup success message is saved along with boolean that controls the visibility of the popup success message is set to true
        this.deleteReportPopupMessageSuccess = response.response;
        this.showDeleteReportPopupMessageSuccess = true;

        // the error message boolean is set to false
        this.showDeleteReportPopupMessageError = false;

        // currentReportName is set to an empty string and the array incomeEntries that holds the IncomeStreams is set to an empty array
        this.currentReportName = "";
        this.incomeEntries = [];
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
   * This method is responsible for fetching all of a users IncomeReports from the backend
   */
  loadAllReports() {

    // calls the getIncomeReports() method from the IncomeService
    this.incomeService.getIncomeReports().subscribe({

      // response if successful
      next: (data) => {
        // grabs report data from response and saves it in reportsData array
        this.reportsData = data.incomeReports;
      },

      // response if theres an error
      error: (error) => {
        console.error("Error fetching reports", error);
      }
    });
  }

  /**
   * This method is responsible for fetching a specific reports data from the backend which would be the report's IncomeStreams.
   */
  loadReport() {

    // conditional checks if the selectedReportRowIndex is a number (meaning a row was selected)
    if (typeof this.selectedReportRowIndex === "number") {

      // creates a IncomeReport and sets it to the IncomeReport in the reportsData array at the selectedReportRowIndex
      let incomeReport: IncomeReport = this.reportsData.at(this.selectedReportRowIndex);

      // the reportId of the selected IncomeReport is saved in this variable
      let reportId = incomeReport.incomeReportId;

      // calls the getIncomeReport() method from the IncomeService and passes the reportId into it
      this.incomeService.getIncomeReport(reportId).subscribe({

        // response if successful
        next: (data) => {
          this.totalIncome = 0;
          this.totalIncomeString = "$0";
          // saves the report name and data from the response from the backend
          this.currentReportName = data.incomeReportName;
          this.incomeEntries = data.incomeStreams;

          this.tempStreamData = [];
          this.isButtonDisabled = false;

          // calls the calculateTotalIncomeOnLoadReportData() to calculate the totalIncome method and closes the load report popup
          this.calculateTotalIncomeOnLoadReportData();
          this.closeLoadReportPopup();
        },

        // response if error
        error: (error) => {
          console.error("Error fetching report", error);
        }

      });
    }

  }

  getIncomeCategories() {

    this.incomeService.getIncomeCategories().subscribe({

      next: (data) => {
        this.incomeCategories = data.categories;
        console.log(this.incomeCategories);
      },

      error: (error) => {
        console.error("Error fetching income categories", error);
      }

    });
  }

}

