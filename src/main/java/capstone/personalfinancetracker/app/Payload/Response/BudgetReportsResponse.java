package capstone.personalfinancetracker.app.Payload.Response;

import capstone.personalfinancetracker.app.DTO.BudgetReportDTO;

import java.util.ArrayList;

/**
 * BudgetReportsResponse is a response payload DTO class that is responsible for sending all
 * reports associated with the authenticated user back to the client to be viewed.  This only
 * sends general report information, not detailed report data such as the budgetStreams.
 */
public class BudgetReportsResponse {

    // private fields declared that will be used in the response
    private String responseMessage;
    private boolean success;
    private ArrayList<BudgetReportDTO> budgetReports;

    // all args constructor
    public BudgetReportsResponse(String responseMessage, boolean success, ArrayList<BudgetReportDTO> budgetReports) {
        this.responseMessage = responseMessage;
        this.success = success;
        this.budgetReports = budgetReports;
    }

    // constructor with responseMessage only
    public BudgetReportsResponse(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    // no arg constructor
    public BudgetReportsResponse() {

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

    public ArrayList<BudgetReportDTO> getBudgetReports() {
        return budgetReports;
    }

    public void setBudgetReports(ArrayList<BudgetReportDTO> budgetReports) {
        this.budgetReports = budgetReports;
    }
}

