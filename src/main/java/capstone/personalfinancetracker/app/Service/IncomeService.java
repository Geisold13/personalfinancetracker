package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.DTO.BudgetCategoryDTO;
import capstone.personalfinancetracker.app.DTO.IncomeCategoryDTO;
import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.IncomeReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.*;
import org.springframework.http.ResponseEntity;

/**
 * IncomeService is an interface that defines methods will be implemented by the IncomeServiceImpl Service Class.
 */
public interface IncomeService {

    public ResponseEntity<IncomeDataResponse> saveAsIncome(IncomeReportRequest request);

    public ResponseEntity<IncomeDataResponse> saveIncome(IncomeReportRequest request);

    public ResponseEntity<GenericResponse> deleteIncome(IncomeReportRequest request);

    public ResponseEntity<IncomeReportsResponse> getIncomeReports();

    public ResponseEntity<IncomeReportDataResponse> getIncomeReportData(int id);

    public boolean checkIfReportNameExists(String reportName, User user);

    public User findAuthenticatedUser();

    public ResponseEntity<CategoriesResponse<IncomeCategoryDTO>> getIncomeCategories();


}
