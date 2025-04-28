package capstone.personalfinancetracker.app.Payload.Request;
import capstone.personalfinancetracker.app.DTO.ExpenseStreamDTO;
import java.util.ArrayList;

/**
 * ExpenseReportRequest is a request DTO that is responsible for storing incoming report data
 * sent from the user and then transferring the data to the ExpenseService that will process
 * the data
 */
public class ExpenseReportRequest {

    // private fields declared that are needed
    private String myReportName;
    private String myReportDescription;
    private ArrayList<ExpenseStreamDTO> myExpenseReportData;

    // constructor the initializes ExpenseReportRequest object
    public ExpenseReportRequest(String myReportName, String myReportDescription, ArrayList<ExpenseStreamDTO> myExpenseReportData) {
        this.myReportName = myReportName;
        this.myReportDescription = myReportDescription;
        this.myExpenseReportData = myExpenseReportData;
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

    public ArrayList<ExpenseStreamDTO> getMyExpenseReportData() {
        return myExpenseReportData;
    }

    public void setMyExpenseReportData(ArrayList<ExpenseStreamDTO> myExpenseReportData) {
        this.myExpenseReportData = myExpenseReportData;
    }
}
