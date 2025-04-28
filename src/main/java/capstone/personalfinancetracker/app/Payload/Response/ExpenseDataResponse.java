package capstone.personalfinancetracker.app.Payload.Response;

import java.util.ArrayList;

/**
 * ExpenseDataResponse is a response payload DTO that is responsible for sending
 * expenseStreamIds back to the front end after being saved to the database. Along
 * with the ids, a response message can be sent.
 */
public class ExpenseDataResponse {

    // declared private fields that will be used in the response
    private String responseMessage;
    private ArrayList<Integer> expenseStreamIds;

    // constructor with both fields
    public ExpenseDataResponse(String responseMessage, ArrayList<Integer> expenseStreamIds) {
        this.responseMessage = responseMessage;
        this.expenseStreamIds = expenseStreamIds;
    }

    // constructor with just a responseMessage (used if there's an error)
    public ExpenseDataResponse(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    // Getters and Setters below
    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public ArrayList<Integer> getExpenseStreamIds() {
        return expenseStreamIds;
    }

    public void setExpenseStreamIds(ArrayList<Integer> expenseStreamIds) {
        this.expenseStreamIds = expenseStreamIds;
    }
}
