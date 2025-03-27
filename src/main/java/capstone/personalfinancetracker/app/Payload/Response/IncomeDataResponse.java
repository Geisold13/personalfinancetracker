package capstone.personalfinancetracker.app.Payload.Response;

import java.util.ArrayList;

/**
 * IncomeDataResponse is a response payload DTO that is responsible for sending
 * incomeStreamIds back to the front end after being saved to the database. Along
 * with the ids, a response message can be sent.
 */
public class IncomeDataResponse {

    // declared private fields that will be used in the response
    private String responseMessage;
    private ArrayList<Integer> incomeStreamIds;

    // constructor with both fields
    public IncomeDataResponse(String responseMessage, ArrayList<Integer> incomeStreamIds) {
        this.responseMessage = responseMessage;
        this.incomeStreamIds = incomeStreamIds;
    }

    // constructor with just a responseMessage (used if there's an error)
    public IncomeDataResponse(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    // Getters and Setters below
    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public ArrayList<Integer> getIncomeStreamIds() {
        return incomeStreamIds;
    }

    public void setIncomeStreamIds(ArrayList<Integer> incomeStreamIds) {
        this.incomeStreamIds = incomeStreamIds;
    }
}
