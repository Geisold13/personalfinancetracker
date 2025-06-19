package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.DTO.BudgetCategoryDTO;
import capstone.personalfinancetracker.app.DTO.ExpenseCategoryDTO;
import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.ExpenseReportRequest;
import capstone.personalfinancetracker.app.Payload.Request.IncomeReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.*;
import org.springframework.http.ResponseEntity;

/**
 * ExpenseService is an interface that defines methods will be implemented by the ExpenseServiceImpl Service Class.
 */
public interface ExpenseService {

    public ResponseEntity<ExpenseDataResponse> saveAsExpense(ExpenseReportRequest request);

    public ResponseEntity<ExpenseDataResponse> saveExpense(ExpenseReportRequest request);

    public ResponseEntity<GenericResponse> deleteExpense(ExpenseReportRequest request);

    public ResponseEntity<ExpenseReportsResponse> getExpenseReports();

    public ResponseEntity<ExpenseReportDataResponse> getExpenseReportData(int id);

    public boolean checkIfReportNameExists(String reportName, User user);

    public User findAuthenticatedUser();

    public ResponseEntity<CategoriesResponse<ExpenseCategoryDTO>> getExpenseCategories();


}
