package capstone.personalfinancetracker.app.Payload.Response;

import capstone.personalfinancetracker.app.DTO.ExpenseReportDTO;
import java.util.ArrayList;

/**
 * ExpenseReportsResponse is a response payload DTO class that is responsible for sending all
 * reports associated with the authenticated user back to the client to be viewed.  This only
 * sends general report information, not detailed report data such as the expenseStreams.
 */
public class ExpenseReportsResponse {

    // private fields declared that will be used in the response
    private String responseMessage;
    private boolean success;
    private ArrayList<ExpenseReportDTO> expenseReports;

    // all args constructor
    public ExpenseReportsResponse(String responseMessage, boolean success, ArrayList<ExpenseReportDTO> expenseReports) {
        this.responseMessage = responseMessage;
        this.success = success;
        this.expenseReports = expenseReports;
    }

    // constructor with responseMessage only
    public ExpenseReportsResponse(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    // no arg constructor
    public ExpenseReportsResponse() {

    }

    // Getters and Setters below

    public String getResponseMessage() {
        return responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public ArrayList<ExpenseReportDTO> getExpenseReports() {
        return expenseReports;
    }

    public void setExpenseReports(ArrayList<ExpenseReportDTO> expenseReports) {
        this.expenseReports = expenseReports;
    }
}
