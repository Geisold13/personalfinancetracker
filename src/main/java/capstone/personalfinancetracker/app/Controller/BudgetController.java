package capstone.personalfinancetracker.app.Controller;

import capstone.personalfinancetracker.app.Payload.Request.BudgetReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.BudgetDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.BudgetReportDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.BudgetReportsResponse;
import capstone.personalfinancetracker.app.Payload.Response.GenericResponse;
import capstone.personalfinancetracker.app.Service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 *  BudgetController is a controller class that exposes specific HTTP endpoints for the client side to interact with
 *  to save report date (either save as or saving for the first time), retrieve all reports, and retrieve
 *  a specific report.  This class make use of @RestController annotation that defines the controller for
 *  RESTful web services.
 *
 */
@RestController
@RequestMapping("/budget")
public class BudgetController {

    // defines a private BudgetService field that will be used in the controller
    private final BudgetService budgetService;

    // injects the BudgetService
    @Autowired
    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    /**
     * This request handler method is responsible for handling POST requests to /saveasreport endpoint
     * from the frontend. This is where the client (user) will submit and send their report data to when
     * they want to save as their report.
     * @param request - contains client request data from the front end (includes report name, description and report data)
     * @return - response entity containing BudgetDataResponse
     */
    @PostMapping("/saveasreport")
    public ResponseEntity<BudgetDataResponse> receiveSaveAsBudgetData(@RequestBody BudgetReportRequest request) {
        return budgetService.saveAsBudget(request);
    }

    /**
     * This request handler method is responsible for handling POST requests to /savereport endpoint
     * from the front end. This is where the client (user) will submit and send their updated report data
     * when they want to save their current report that's already been save as'd.
     * @param request - contains client request data from the front end (report name and report data)
     * @return - response entity containing BudgetDataResponse
     */
    @PostMapping("/savereport")
    public ResponseEntity<BudgetDataResponse> receiveSaveBudgetData(@RequestBody BudgetReportRequest request) {
        return budgetService.saveBudget(request);
    }

    /**
     * This requests handler method is responsible for handling POST requests to /deletereport endpoint
     * from the front end. This is where the client (user) will submit the name of the report they want deleted.
     * @param request - contains client request data from the front end (report name)
     * @return - response entity containing GenericResponse (with a relevant response message
     */
    @PostMapping("/deletereport")
    public ResponseEntity<GenericResponse> receiveDeleteBudgetData(@RequestBody BudgetReportRequest request) {
        return budgetService.deleteBudget(request);
    }


    /**
     * This request handler method is responsible for handling GET requests to /getallreports endpoint
     * from the front end. This is where the client (user) will request all reports tied to their account when clicking on the
     * "load" button in the front end.
     * @return - response entity containing BudgetReportsResponse (all budget reports)
     */
    @GetMapping("/getallreports")
    public ResponseEntity<BudgetReportsResponse> sendBudgetReports() {
        return budgetService.getBudgetReports();
    }

    /**
     * This request handler method is responsible for handling GET requests to /getreport/{id} endpoint
     * from the front end. This is where the client (user) will request a specific reports data that they
     * selected.
     * @param id - id of the report for database access
     * @return - response entity containing BudgetReportDataResponse (report data)
     */
    @GetMapping("/getreport/{id}")
    public ResponseEntity<BudgetReportDataResponse> sendBudgetReport(@PathVariable int id) {
        return budgetService.getBudgetReportData(id);
    }
}
