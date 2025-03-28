package capstone.personalfinancetracker.app.Payload.Response;

import capstone.personalfinancetracker.app.DTO.IncomeReportDTO;
import java.util.ArrayList;

/**
 * IncomeReportsResponse is a response payload DTO class that is responsible for sending all
 * reports associated with the authenticated user back to the client to be viewed.  This only
 * sends general report information, not detailed report data such as the incomeStreams.
 */
public class IncomeReportsResponse {

    // private fields declared that will be used in the response
    private String responseMessage;
    private boolean success;
    private ArrayList<IncomeReportDTO> incomeReports;

    // all args constructor
    public IncomeReportsResponse(String responseMessage, boolean success, ArrayList<IncomeReportDTO> incomeReports) {
        this.responseMessage = responseMessage;
        this.success = success;
        this.incomeReports = incomeReports;
    }

    // constructor with responseMessage only
    public IncomeReportsResponse(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    // no arg constructor
    public IncomeReportsResponse() {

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

    public ArrayList<IncomeReportDTO> getIncomeReports() {
        return incomeReports;
    }

    public void setIncomeReports(ArrayList<IncomeReportDTO> incomeReports) {
        this.incomeReports = incomeReports;
    }
}
