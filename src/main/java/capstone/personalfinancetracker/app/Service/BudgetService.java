package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.BudgetReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.BudgetDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.BudgetReportDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.BudgetReportsResponse;
import capstone.personalfinancetracker.app.Payload.Response.GenericResponse;
import org.springframework.http.ResponseEntity;

/**
 * BudgetService is an interface that defines methods will be implemented by the BudgetServiceImpl Service Class.
 */
public interface BudgetService {

    public ResponseEntity<BudgetDataResponse> saveAsBudget(BudgetReportRequest request);

    public ResponseEntity<BudgetDataResponse> saveBudget(BudgetReportRequest request);

    public ResponseEntity<GenericResponse> deleteBudget(BudgetReportRequest request);

    public ResponseEntity<BudgetReportsResponse> getBudgetReports();

    public ResponseEntity<BudgetReportDataResponse> getBudgetReportData(int id);

    public boolean checkIfReportNameExists(String reportName, User user);

    public User findAuthenticatedUser();

}
