package capstone.personalfinancetracker.app.Payload.Request;

import capstone.personalfinancetracker.app.DTO.BudgetStreamDTO;

import java.util.ArrayList;

/**
 * BudgetReportRequest is a request DTO that is responsible for storing incoming report data
 * sent from the user and then transferring the data to the BudgetService that will process
 * the data
 */
public class BudgetReportRequest {

    // private fields declared that are needed
    private String myReportName;
    private String myReportDescription;
    private ArrayList<BudgetStreamDTO> myBudgetReportData;

    // constructor the initializes BudgetReportRequest object
    public BudgetReportRequest(String myReportName, String myReportDescription, ArrayList<BudgetStreamDTO> myBudgetReportData) {
        this.myReportName = myReportName;
        this.myReportDescription = myReportDescription;
        this.myBudgetReportData = myBudgetReportData;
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

    public ArrayList<BudgetStreamDTO> getMyBudgetReportData() {
        return myBudgetReportData;
    }

    public void setMyBudgetReportData(ArrayList<BudgetStreamDTO> myBudgetReportData) {
        this.myBudgetReportData = myBudgetReportData;
    }
}

