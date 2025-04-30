/**
 * ExpenseStream is a typescript interface which defines the structure of an object
 * and its fields that will be used in the ExpenseTracker component
 */
export interface ExpenseStream {

  expenseStreamId: number;
  expenseStreamName: string;
  expenseStreamAmount: number;
  expenseStreamDate: string;
  expenseStreamCategory: string;
  expenseStreamDescription: string;
}
