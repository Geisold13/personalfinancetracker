package capstone.personalfinancetracker.app.Payload.Response;

import capstone.personalfinancetracker.app.DTO.ExpenseStreamDTO;
import java.util.ArrayList;

/**
 * ExpenseReportDataResponse is a response payload DTO that is responsible for sending
 * a specific expense report's data back to the client which includes its name and all
 * of its corresponding expenseStreams.  A response message and boolean (true if successful, false if not)
 * are returned to the client.
 */
public class ExpenseReportDataResponse {

    // private fields declared that will be included in the response
    private String message;
    private boolean success;
    private String expenseReportName;
    private ArrayList<ExpenseStreamDTO> expenseStreams;

    // all arg constructor
    public ExpenseReportDataResponse(String message, boolean success, String expenseReportName, ArrayList<ExpenseStreamDTO> expenseStreams) {
        this.message = message;
        this.success = success;
        this.expenseReportName = expenseReportName;
        this.expenseStreams = expenseStreams;
    }

    public ExpenseReportDataResponse(String message) {
        this.message = message;
    }

    // no arg constructor
    public ExpenseReportDataResponse() {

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

    public String getExpenseReportName() {
        return expenseReportName;
    }

    public void setExpenseReportName(String expenseReportName) {
        this.expenseReportName = expenseReportName;
    }


    public ArrayList<ExpenseStreamDTO> getExpenseStreams() {
        return expenseStreams;
    }

    public void setExpenseStreams(ArrayList<ExpenseStreamDTO> expenseStreams) {
        this.expenseStreams = expenseStreams;
    }
}

