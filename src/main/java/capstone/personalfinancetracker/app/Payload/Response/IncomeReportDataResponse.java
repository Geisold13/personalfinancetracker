package capstone.personalfinancetracker.app.Payload.Response;

import capstone.personalfinancetracker.app.DTO.IncomeStreamDTO;

import java.util.ArrayList;

/**
 * IncomeReportDataResponse is a response payload DTO that is responsible for sending
 * a specific income report's data back to the client which includes its name and all
 * of its corresponding incomeStreams.  A response message and boolean (true if successful, false if not)
 * are returned to the client.
 */
public class IncomeReportDataResponse {

    // private fields declared that will be included in the response
    private String message;
    private boolean success;
    private String incomeReportName;
    private ArrayList<IncomeStreamDTO> incomeStreams;

    // all arg constructor
    public IncomeReportDataResponse(String message, boolean success, String incomeReportName, ArrayList<IncomeStreamDTO> incomeStreams) {
        this.message = message;
        this.success = success;
        this.incomeReportName = incomeReportName;
        this.incomeStreams = incomeStreams;
    }

    public IncomeReportDataResponse(String message) {
        this.message = message;
    }

    // no arg constructor
    public IncomeReportDataResponse() {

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

    public String getIncomeReportName() {
        return incomeReportName;
    }

    public void setIncomeReportName(String incomeReportName) {
        this.incomeReportName = incomeReportName;
    }


    public ArrayList<IncomeStreamDTO> getIncomeStreams() {
        return incomeStreams;
    }

    public void setIncomeStreams(ArrayList<IncomeStreamDTO> incomeStreams) {
        this.incomeStreams = incomeStreams;
    }
}
