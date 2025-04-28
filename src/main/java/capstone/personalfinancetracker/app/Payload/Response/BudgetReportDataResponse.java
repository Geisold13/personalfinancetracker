package capstone.personalfinancetracker.app.Payload.Response;

import capstone.personalfinancetracker.app.DTO.BudgetStreamDTO;

import java.util.ArrayList;

/**
 * BudgetReportDataResponse is a response payload DTO that is responsible for sending
 * a specific budget report's data back to the client which includes its name and all
 * of its corresponding budgetStreams.  A response message and boolean (true if successful, false if not)
 * are returned to the client.
 */
public class BudgetReportDataResponse {

    // private fields declared that will be included in the response
    private String message;
    private boolean success;
    private String budgetReportName;
    private ArrayList<BudgetStreamDTO> budgetStreams;

    // all arg constructor
    public BudgetReportDataResponse(String message, boolean success, String budgetReportName, ArrayList<BudgetStreamDTO> budgetStreams) {
        this.message = message;
        this.success = success;
        this.budgetReportName = budgetReportName;
        this.budgetStreams = budgetStreams;
    }

    public BudgetReportDataResponse(String message) {
        this.message = message;
    }

    // no arg constructor
    public BudgetReportDataResponse() {

    }

    // Getters and Setters below

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getBudgetReportName() {
        return budgetReportName;
    }

    public void setBudgetReportName(String budgetReportName) {
        this.budgetReportName = budgetReportName;
    }


    public ArrayList<BudgetStreamDTO> getBudgetStreams() {
        return budgetStreams;
    }

    public void setBudgetStreams(ArrayList<BudgetStreamDTO> budgetStreams) {
        this.budgetStreams = budgetStreams;
    }
}

