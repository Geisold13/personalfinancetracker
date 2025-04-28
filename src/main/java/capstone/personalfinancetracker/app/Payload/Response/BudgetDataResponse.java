package capstone.personalfinancetracker.app.Payload.Response;

import java.util.ArrayList;

/**
 * BudgetDataResponse is a response payload DTO that is responsible for sending
 * budgetStreamIds back to the front end after being saved to the database. Along
 * with the ids, a response message can be sent.
 */
public class BudgetDataResponse {

    // declared private fields that will be used in the response
    private String responseMessage;
    private ArrayList<Integer> budgetStreamIds;

    // constructor with both fields
    public BudgetDataResponse(String responseMessage, ArrayList<Integer> budgetStreamIds) {
        this.responseMessage = responseMessage;
        this.budgetStreamIds = budgetStreamIds;
    }

    // constructor with just a responseMessage (used if there's an error)
    public BudgetDataResponse(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    // Getters and Setters below
    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public ArrayList<Integer> getBudgetStreamIds() {
        return budgetStreamIds;
    }

    public void setBudgetStreamIds(ArrayList<Integer> budgetStreamIds) {
        this.budgetStreamIds = budgetStreamIds;
    }
}

