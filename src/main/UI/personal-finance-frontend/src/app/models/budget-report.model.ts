/**
 * BudgetReport is a typescript interface which defines the structure of an object
 * and its fields that will be used in the BudgetTracker component
 */
export interface BudgetReport {

  budgetReportId: number;
  budgetReportName: string;
  budgetReportCreationDate: string;
  budgetReportLastSavedDate: string;
  budgetReportDescription: string;
}
