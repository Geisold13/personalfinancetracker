/**
 * IncomeStream is a typescript interface which defines the structure of an object
 * and its fields that will be used in the IncomeTracker component
 */
export interface IncomeStream {

  incomeStreamId: number;
  incomeStreamName: string;
  incomeStreamAmount: number;
  incomeStreamDate: string;
  incomeStreamCategory: string;
  incomeStreamDescription: string;
}
