package capstone.personalfinancetracker.app.Controller;

import capstone.personalfinancetracker.app.DTO.BudgetCategoryDTO;
import capstone.personalfinancetracker.app.DTO.ExpenseCategoryDTO;
import capstone.personalfinancetracker.app.Payload.Request.ExpenseReportRequest;
import capstone.personalfinancetracker.app.Payload.Request.IncomeReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.*;
import capstone.personalfinancetracker.app.Service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 *  ExpenseController is a controller class that exposes specific HTTP endpoints for the client side to interact with
 *  to save report date (either save as or saving for the first time), retrieve all reports, and retrieve
 *  a specific report.  This class make use of @RestController annotation that defines the controller for
 *  RESTful web services.
 *
 */
@RestController
@RequestMapping("/api/expense")
public class ExpenseController {

    // defines a private ExpenseService field that will be used in the controller
    private final ExpenseService expenseService;

    // injects the ExpenseService
    @Autowired
    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    /**
     * This request handler method is responsible for handling POST requests to /saveasreport endpoint
     * from the frontend. This is where the client (user) will submit and send their report data to when
     * they want to save as their report.
     * @param request - contains client request data from the front end (includes report name, description and report data)
     * @return - response entity containing ExpenseDataResponse
     */
    @PostMapping("/saveasreport")
    public ResponseEntity<ExpenseDataResponse> receiveSaveAsExpenseData(@RequestBody ExpenseReportRequest request) {
        return expenseService.saveAsExpense(request);
    }

    /**
     * This request handler method is responsible for handling POST requests to /savereport endpoint
     * from the front end. This is where the client (user) will submit and send their updated report data
     * when they want to save their current report that's already been save as'd.
     * @param request - contains client request data from the front end (report name and report data)
     * @return - response entity containing ExpenseDataResponse
     */
    @PostMapping("/savereport")
    public ResponseEntity<ExpenseDataResponse> receiveSaveExpenseData(@RequestBody ExpenseReportRequest request) {
        return expenseService.saveExpense(request);
    }

    /**
     * This requests handler method is responsible for handling POST requests to /deletereport endpoint
     * from the front end. This is where the client (user) will submit the name of the report they want deleted.
     * @param request - contains client request data from the front end (report name)
     * @return - response entity containing GenericResponse (with a relevant response message
     */
    @PostMapping("/deletereport")
    public ResponseEntity<GenericResponse> receiveDeleteExpenseData(@RequestBody ExpenseReportRequest request) {
        return expenseService.deleteExpense(request);
    }


    /**
     * This request handler method is responsible for handling GET requests to /getallreports endpoint
     * from the front end. This is where the client (user) will request all reports tied to their account when clicking on the
     * "load" button in the front end.
     * @return - response entity containing ExpenseReportsResponse (all expense reports)
     */
    @GetMapping("/getallreports")
    public ResponseEntity<ExpenseReportsResponse> sendExpenseReports() {
        return expenseService.getExpenseReports();
    }

    /**
     * This request handler method is responsible for handling GET requests to /getreport/{id} endpoint
     * from the front end. This is where the client (user) will request a specific reports data that they
     * selected.
     * @param id - id of the report for database access
     * @return - response entity containing ExpenseReportDataResponse (report data)
     */
    @GetMapping("/getreport/{id}")
    public ResponseEntity<ExpenseReportDataResponse> sendExpenseReport(@PathVariable int id) {
        return expenseService.getExpenseReportData(id);
    }

    @GetMapping("/getcategories")
    public ResponseEntity<CategoriesResponse<ExpenseCategoryDTO>> sendExpenseCategories() {
        return expenseService.getExpenseCategories();
    }
}

