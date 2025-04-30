/**
 * ExpenseReport is a typescript interface which defines the structure of an object
 * and its fields that will be used in the ExpenseTracker component
 */
export interface ExpenseReport {

  expenseReportId: number;
  expenseReportName: string;
  expenseReportCreationDate: string;
  expenseReportLastSavedDate: string;
  expenseReportDescription: string;
}
