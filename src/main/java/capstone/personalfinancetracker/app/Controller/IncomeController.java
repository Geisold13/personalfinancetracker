package capstone.personalfinancetracker.app.Controller;

import capstone.personalfinancetracker.app.DTO.BudgetCategoryDTO;
import capstone.personalfinancetracker.app.DTO.IncomeCategoryDTO;
import capstone.personalfinancetracker.app.Payload.Request.IncomeReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.*;
import capstone.personalfinancetracker.app.Service.IncomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 *  IncomeController is a controller class that exposes specific HTTP endpoints for the client side to interact with
 *  to save report date (either save as or saving for the first time), retrieve all reports, and retrieve
 *  a specific report.  This class make use of @RestController annotation that defines the controller for
 *  RESTful web services.
 *
 */
@RestController
@RequestMapping("/api/income")
public class IncomeController {

    // defines a private IncomeService field that will be used in the controller
    private final IncomeService incomeService;

    // injects the IncomeService
    @Autowired
    public IncomeController(IncomeService incomeService) {
        this.incomeService = incomeService;
    }

    /**
     * This request handler method is responsible for handling POST requests to /saveasreport endpoint
     * from the frontend. This is where the client (user) will submit and send their report data to when
     * they want to save as their report.
     * @param request - contains client request data from the front end (includes report name, description and report data)
     * @return - response entity containing IncomeDataResponse
     */
    @PostMapping("/saveasreport")
    public ResponseEntity<IncomeDataResponse> receiveSaveAsIncomeData(@RequestBody IncomeReportRequest request) {
        return incomeService.saveAsIncome(request);
    }

    /**
     * This request handler method is responsible for handling POST requests to /savereport endpoint
     * from the front end. This is where the client (user) will submit and send their updated report data
     * when they want to save their current report that's already been save as'd.
      * @param request - contains client request data from the front end (report name and report data)
     * @return - response entity containing IncomeDataResponse
     */
   @PostMapping("/savereport")
   public ResponseEntity<IncomeDataResponse> receiveSaveIncomeData(@RequestBody IncomeReportRequest request) {
       return incomeService.saveIncome(request);
   }

    /**
     * This requests handler method is responsible for handling POST requests to /deletereport endpoint
     * from the front end. This is where the client (user) will submit the name of the report they want deleted.
     * @param request - contains client request data from the front end (report name)
     * @return - response entity containing GenericResponse (with a relevant response message
     */
   @PostMapping("/deletereport")
   public ResponseEntity<GenericResponse> receiveDeleteIncomeData(@RequestBody IncomeReportRequest request) {
       return incomeService.deleteIncome(request);
   }

    /**
     * This request handler method is responsible for handling GET requests to /getallreports endpoint
     * from the front end. This is where the client (user) will request all reports tied to their account when clicking on the
     * "load" button in the front end.
     * @return - response entity containing IncomeReportsResponse (all income reports)
     */
   @GetMapping("/getallreports")
   public ResponseEntity<IncomeReportsResponse> sendIncomeReports() {
        return incomeService.getIncomeReports();
   }

    /**
     * This request handler method is responsible for handling GET requests to /getreport/{id} endpoint
     * from the front end. This is where the client (user) will request a specific reports data that they
     * selected.
     * @param id - id of the report for database access
     * @return - response entity containing IncomeReportDataResponse (report data)
     */
   @GetMapping("/getreport/{id}")
   public ResponseEntity<IncomeReportDataResponse> sendIncomeReport(@PathVariable int id) {
        return incomeService.getIncomeReportData(id);
   }

    @GetMapping("/getcategories")
    public ResponseEntity<CategoriesResponse<IncomeCategoryDTO>> sendIncomeCategories() {
        return incomeService.getIncomeCategories();
    }
}
