/**
 * BudgetStream is a typescript interface which defines the structure of an object
 * and its fields that will be used in the BudgetTracker component
 */
export interface BudgetStream {

  budgetStreamId: number;
  budgetStreamName: string;
  budgetStreamAmount: number;
  budgetStreamCategory: string;
  budgetStreamDescription: string;
}
