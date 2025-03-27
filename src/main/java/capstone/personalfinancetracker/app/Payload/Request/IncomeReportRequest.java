package capstone.personalfinancetracker.app.Payload.Request;

import capstone.personalfinancetracker.app.DTO.IncomeStreamDTO;
import java.util.ArrayList;

/**
 * IncomeReportRequest is a request DTO that is responsible for storing incoming report data
 * sent from the user and then transferring the data to the IncomeService that will process
 * the data
 */
public class IncomeReportRequest {

    // private fields declared that are needed
    private String myReportName;
    private String myReportDescription;
    private ArrayList<IncomeStreamDTO> myIncomeReportData;

    // constructor the initializes IncomeReportRequest object
    public IncomeReportRequest(String myReportName, String myReportDescription, ArrayList<IncomeStreamDTO> myIncomeReportData) {
        this.myReportName = myReportName;
        this.myReportDescription = myReportDescription;
        this.myIncomeReportData = myIncomeReportData;
    }

    // Getters and setters below
    public String getMyReportName() {
        return myReportName;
    }

    public void setMyReportName(String myReportName) {
        this.myReportName = myReportName;
    }

    public String getMyReportDescription() {
        return myReportDescription;
    }

    public void setMyReportDescription(String myReportDescription) {
        this.myReportDescription = myReportDescription;
    }

    public ArrayList<IncomeStreamDTO> getMyIncomeReportData() {
        return myIncomeReportData;
    }

    public void setMyIncomeReportData(ArrayList<IncomeStreamDTO> myIncomeReportData) {
        this.myIncomeReportData = myIncomeReportData;
    }
}
