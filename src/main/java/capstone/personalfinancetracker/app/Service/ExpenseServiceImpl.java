package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.DTO.ExpenseCategoryDTO;
import capstone.personalfinancetracker.app.DTO.ExpenseReportDTO;
import capstone.personalfinancetracker.app.DTO.ExpenseStreamDTO;
import capstone.personalfinancetracker.app.Entities.*;
import capstone.personalfinancetracker.app.Payload.Request.ExpenseReportRequest;
import capstone.personalfinancetracker.app.Payload.Request.IncomeReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.*;
import capstone.personalfinancetracker.app.Repository.ExpenseCategoryRepository;
import capstone.personalfinancetracker.app.Repository.ExpenseReportRepository;
import capstone.personalfinancetracker.app.Repository.ExpenseStreamRepository;
import capstone.personalfinancetracker.app.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;


/**
 * ExpenseServiceImpl is the implementation class of ExpenseService
 * and is responsible for handling business logic of anything related to
 * storing, retrieving, updating, deleting, and validating expenseStream's
 * and expenseReports in the Personal Finance Tracker application.
 */
@Service
public class ExpenseServiceImpl implements ExpenseService {

    // private repository interfaces are declared that will be injected and used in the service
    private final ExpenseStreamRepository expenseStreamRepository;
    private final ExpenseReportRepository expenseReportRepository;
    private final ExpenseCategoryRepository expenseCategoryRepository;
    private final UserRepository userRepository;

    // repositories are injected
    @Autowired
    public ExpenseServiceImpl(ExpenseStreamRepository expenseStreamRepository, ExpenseReportRepository expenseReportRepository, ExpenseCategoryRepository expenseCategoryRepository, UserRepository userRepository) {
        this.expenseStreamRepository = expenseStreamRepository;
        this.expenseReportRepository = expenseReportRepository;
        this.expenseCategoryRepository = expenseCategoryRepository;
        this.userRepository = userRepository;
    }

    /**
     * This method is responsible for performing the save-as operation on
     * a users report data from the front end. The incoming data is not yet a report
     * but once the request data is unpacked, a new report will be created and each expenseStream
     * from the user will be tied to that report.
     * @param request - contains ExpenseStreams that will become a report, along with the requested report name and description.
     * @return - ExpenseDataResponse, if successful, will return a success message and the expenseStream Ids,
     *           if not successful, an error message will be returned.
     */
    public ResponseEntity<ExpenseDataResponse> saveAsExpense(ExpenseReportRequest request) {

        // finds authenticated user
        User authUser = findAuthenticatedUser();

        // checks if report name already exists
        boolean doesReportNameExist = checkIfReportNameExists(request.getMyReportName(), authUser);

        // conditional returns a response with a "report already exists" message if true
        if (doesReportNameExist) {
            return new ResponseEntity<>(new ExpenseDataResponse("Report already exists."), HttpStatus.BAD_REQUEST);
        }

        // creates new ExpenseReport that will link to the report's expenseStreams.
        ExpenseReport report = new ExpenseReport();

        if (request.getMyExpenseReportData().isEmpty()) {
            return new ResponseEntity<>(new ExpenseDataResponse("Report is empty. Needs a minimum of 1 entry to save as."), HttpStatus.BAD_REQUEST);
        }

        // three arraylists initialized, one to store ExpenseStreams to be saved in the database, one to store expenseStreamRequests coming from the front end
        // and one to store the expenseStreamIds once saved to the database
        ArrayList<ExpenseStream> expenseStreams = new ArrayList<>();
        ArrayList<ExpenseStreamDTO> expenseStreamRequests = request.getMyExpenseReportData();
        ArrayList<Integer> expenseStreamIds = new ArrayList<>();

        // for each loop iterates through each expenseStreamRequest
        // each iteration, a new ExpenseStream object is created and its fields are populated with the data from the current ExpenseStreamRequest.
        // the report and authenticated user are linked to each ExpenseStream and then saved to the ExpenseStreams ArrayList
        for (ExpenseStreamDTO expenseStreamRequest: expenseStreamRequests) {
            ExpenseStream expenseStream = new ExpenseStream();
            expenseStream.setExpenseStreamName(expenseStreamRequest.getExpenseStreamName());
            expenseStream.setExpenseStreamAmount(expenseStreamRequest.getExpenseStreamAmount());
            expenseStream.setExpenseStreamDate(expenseStreamRequest.getExpenseStreamDate());
            expenseStream.setExpenseStreamCategory(expenseStreamRequest.getExpenseStreamCategory());
            expenseStream.setExpenseStreamDescription(expenseStreamRequest.getExpenseStreamDescription());
            expenseStream.setExpenseReport(report);
            expenseStream.setExpenseStreamUser(authUser);

            expenseStreams.add(expenseStream);
        }

        // sets all report fields details such as the report name and description from the user
        // and the creation date, last saved, the related user and expenseStreams
        report.setExpenseReportName(request.getMyReportName());
        report.setExpenseReportDescription(request.getMyReportDescription());
        report.setExpenseReportCreationDate(new Timestamp(System.currentTimeMillis()));
        report.setExpenseReportLastSavedDate(new Timestamp(System.currentTimeMillis()));
        report.setExpenseReportUser(authUser);
        report.setReportExpenseStreams(expenseStreams);

        // saves report to the database
        expenseReportRepository.save(report);

        // A list is created to store all newly saved ExpenseStreams from that are returned from the .saveAll method
        List<ExpenseStream> savedExpenseStreams = expenseStreamRepository.saveAll(expenseStreams);

        // iterates through each saved ExpenseStream and extracts the id from each and saves into the ArrayList
        for (ExpenseStream expenseStream: savedExpenseStreams) {
            int id = expenseStream.getExpenseStreamId();
            expenseStreamIds.add(id);
        }

        // returns ExpenseDataResponse with responseMessage and the expenseStreamIds
        return new ResponseEntity<>(new ExpenseDataResponse("Report saved successfully.", expenseStreamIds), HttpStatus.OK);
    }

    /**
     * This method is responsible for saving an ExpenseReport and its ExpenseStreams that already exist.
     * This method will also update existing ExpenseStreams if they have new data, delete ExpenseStreams from the
     * database if they no longer exist, and add new ExpenseStreams to the database if they've been created by the user.
     * @param request - Contains report data which include the report name, description, and its corresponding ExpenseStreams.
     * @return - ExpenseDataResponse
     */
    public ResponseEntity<ExpenseDataResponse> saveExpense(ExpenseReportRequest request) {

        // finds authenticated user
        User authUser = findAuthenticatedUser();

        // finds current expenseReport by ReportName that was sent from the front end
        ExpenseReport report = expenseReportRepository.findByExpenseReportNameAndExpenseReportUser(request.getMyReportName(), authUser).orElse(null);

        if (report == null) {
            return new ResponseEntity<>(new ExpenseDataResponse("Report not found."), HttpStatus.BAD_REQUEST);
        }
        // Initializes two ArrayLists, one for expenseDataRequests from the front end,
        // and one to store expenseDataRequest ids, to compare to the database
        ArrayList<ExpenseStreamDTO> expenseStreamRequests = request.getMyExpenseReportData();
        ArrayList<Integer> ids = new ArrayList<>();

        // for each loop iterates through each ExpenseDataRequest object from the request from the front end
        for (ExpenseStreamDTO expenseStreamRequest : expenseStreamRequests) {

            // grabs the id of the current ExpenseDataRequest and saves it into currentId
            Long currentId = Long.valueOf(expenseStreamRequest.getExpenseStreamId());

            if (expenseStreamRequest.getExpenseStreamId() != 0) {
                if (expenseStreamRepository.existsById(currentId)) {
                    // if an entry in the expenseStreamRepository has the same id as an existing expenseStream coming from the front end
                    // we check if the values are the same,
                    ExpenseStream current = expenseStreamRepository.findById(currentId).orElse(null);
                    //System.out.println(current.toString());

                    // each conditional below checks if the current expenseStream's (expenseStream matching the currentId which is the id of the expenseStreamRequest)
                    // field matches the field from the expenseStreamRequest, if they don't match, the current ExpenseStream's field data is changed to the expenseStreamRequest data

                    if (!current.getExpenseStreamName().equals(expenseStreamRequest.getExpenseStreamName())) {
                        current.setExpenseStreamName(expenseStreamRequest.getExpenseStreamName());
                    }

                    if (!current.getExpenseStreamAmount().equals(expenseStreamRequest.getExpenseStreamAmount())) {
                        current.setExpenseStreamAmount(expenseStreamRequest.getExpenseStreamAmount());
                    }

                    if (!current.getExpenseStreamDate().equals(expenseStreamRequest.getExpenseStreamDate())) {
                        current.setExpenseStreamDate(expenseStreamRequest.getExpenseStreamDate());
                    }

                    if (!current.getExpenseStreamCategory().equals(expenseStreamRequest.getExpenseStreamCategory())) {
                        current.setExpenseStreamCategory(expenseStreamRequest.getExpenseStreamCategory());
                    }

                    if (!current.getExpenseStreamDescription().equals(expenseStreamRequest.getExpenseStreamDescription())) {
                        current.setExpenseStreamDescription(expenseStreamRequest.getExpenseStreamDescription());
                    }

                    // saves the current ExpenseStream with the updated data
                    expenseStreamRepository.save(current);

                    // adds that id to the ids ArrayList
                    ids.add(current.getExpenseStreamId());

                }
            } else {
                // create new expensestream with datarequest information since id = 0 (its a new entry from the front end)
                ExpenseStream newExpenseStream = new ExpenseStream();

                // sets all values of the newExpenseStream to the current expenseDataRequest values
                newExpenseStream.setExpenseStreamName(expenseStreamRequest.getExpenseStreamName());
                newExpenseStream.setExpenseStreamAmount(expenseStreamRequest.getExpenseStreamAmount());
                newExpenseStream.setExpenseStreamDate(expenseStreamRequest.getExpenseStreamDate());
                newExpenseStream.setExpenseStreamCategory(expenseStreamRequest.getExpenseStreamCategory());
                newExpenseStream.setExpenseStreamDescription(expenseStreamRequest.getExpenseStreamDescription());

                // sets the report of the newExpenseStream to the current report were saving to, and sets the user from userDetails
                newExpenseStream.setExpenseReport(report);
                newExpenseStream.setExpenseStreamUser(authUser);

                // saves newExpenseStream entry to the database
                ExpenseStream savedStream = expenseStreamRepository.save(newExpenseStream);

                ids.add(Integer.valueOf(savedStream.getExpenseStreamId()));
            }
        }

        // grabs all expense streams associated with the current report were saving to
        List<ExpenseStream> allExpenseStreams = expenseStreamRepository.findAllByExpenseReport(report);

        System.out.println(ids);
        // for each loop iterates through each expense stream
        for (ExpenseStream expenseStream : allExpenseStreams) {

            // checks if the current id of the expensestream does not exist in the ids arraylist,
            //if it doesn't exist it means, the entry in the database no longer needs to be there, so it gets deleted
            if (!ids.contains(expenseStream.getExpenseStreamId())) {
                expenseStreamRepository.delete(expenseStream);
            }
        }

        // sets report last saved date to the current time
        report.setExpenseReportLastSavedDate(new Timestamp(System.currentTimeMillis()));

        // saves updated report
        expenseReportRepository.save(report);

        // returns new ExpenseDataResponse with message and expenseStreamIds
        return new ResponseEntity<>(new ExpenseDataResponse("Report saved successfully.", ids), HttpStatus.OK);
    }


    /**
     * This method is responsible for deleting an ExpenseReport from the database
     * @param request - contains report name
     * @return - GenericResponse which returns a response message back to the client (the user on the front end)
     */
    public ResponseEntity<GenericResponse> deleteExpense(ExpenseReportRequest request) {

        User authUser = findAuthenticatedUser();
        ExpenseReport report = expenseReportRepository.findByExpenseReportNameAndExpenseReportUser(request.getMyReportName(), authUser).orElse(null);

        if (report == null) {
            return new ResponseEntity<>(new GenericResponse("Report not found."), HttpStatus.BAD_REQUEST);
        }

        expenseReportRepository.delete(report);
        return new ResponseEntity<>(new GenericResponse("Report deleted successfully."), HttpStatus.OK);
    }


    /**
     * This method returns all ExpenseReports associated with the authenticated user.
     * @return - ExpenseReportsResponse (which contains all associated ExpenseReports)
     */
    @Override
    public ResponseEntity<ExpenseReportsResponse> getExpenseReports() {

        // fetches authenticated user
        User authUser = findAuthenticatedUser();

        // two ArrayLists are initialized, one stores all reports associated with the authenticated user
        // the other stores ExpenseReportDTO's which will be sent back in the response
        ArrayList<ExpenseReport> expenseReports = expenseReportRepository.findAllByExpenseReportUser(authUser).orElse(null);

        if (expenseReports == null) {
            return new ResponseEntity<>(new ExpenseReportsResponse("No expense reports found."), HttpStatus.OK);
        }
        ArrayList<ExpenseReportDTO> expenseReportDTOs = new ArrayList<>();

        // for each iterates through each ExpenseReport associated with the authenticated user
        for (ExpenseReport expenseReport: expenseReports) {

            // formats the report creation date and last saved date to be easier for the user to read
            SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
            String formattedReportDate = formatter.format(expenseReport.getExpenseReportCreationDate());
            String formattedReportLastSavedDate = formatter.format(expenseReport.getExpenseReportLastSavedDate());

            // creates a new ExpenseReportDTO called current, and saves the current ExpenseReports field data to the matching fields in the ExpenseReportDTO
            ExpenseReportDTO current = new ExpenseReportDTO();

            current.setExpenseReportId(expenseReport.getExpenseReportId());
            current.setExpenseReportName(expenseReport.getExpenseReportName());
            current.setExpenseReportDate(formattedReportDate);
            current.setExpenseReportLastSaved(formattedReportLastSavedDate);
            current.setExpenseReportDescription(expenseReport.getExpenseReportDescription());

            // adds the current to the expenseReportDTOs ArrayList
            expenseReportDTOs.add(current);
        }

        // returns the ExpenseReportsResponse response with a message, boolean, and the expenseReportsDTO's
        return new ResponseEntity<>(new ExpenseReportsResponse("Reports retrieved successfully.", true, expenseReportDTOs), HttpStatus.OK);
    }

    /**
     * This method returns a specific reports data (which includes the report name and corresponding ExpenseStream's tied to the report)
     * @param id - id of the specific report
     * @return - ExpenseReportDataResponse (includes message, boolean, report name, and list of ExpenseStreams)
     */
    public ResponseEntity<ExpenseReportDataResponse> getExpenseReportData(int id) {

        User authUser = findAuthenticatedUser();

        // finds current report based on provided id
        ExpenseReport report = expenseReportRepository.findByExpenseReportIdAndExpenseReportUser(id, authUser).orElse(null);

        if (report == null) {
            return new ResponseEntity<>(new ExpenseReportDataResponse("Report with specified id does not exist."), HttpStatus.BAD_REQUEST);
        }
        // grabs report name from report
        String reportName = report.getExpenseReportName();

        // initializes list and arraylist, the list stores all ExpenseStreams fetched from the database tied to the expenseReport
        // the Arraylist stores all expenseStreamDTO's that will be returned in the response
        List<ExpenseStream> expenseStreams = expenseStreamRepository.findAllByExpenseReport(report);
        ArrayList<ExpenseStreamDTO> expenseStreamDTOs = new ArrayList<>();

        // for each iterates through each ExpenseStream fetched from the database
        for (ExpenseStream expenseStream: expenseStreams) {

            // creates a current ExpenseStreamDTO, sets all fields equal to the fields in the current ExpenseStream
            ExpenseStreamDTO current = new ExpenseStreamDTO();
            current.setExpenseStreamId(expenseStream.getExpenseStreamId());
            current.setExpenseStreamName(expenseStream.getExpenseStreamName());
            current.setExpenseStreamAmount(expenseStream.getExpenseStreamAmount());
            current.setExpenseStreamDate(expenseStream.getExpenseStreamDate());
            current.setExpenseStreamCategory(expenseStream.getExpenseStreamCategory());
            current.setExpenseStreamDescription(expenseStream.getExpenseStreamDescription());

            // adds the current to the expenseStreamsDTOs ArrayList
            expenseStreamDTOs.add(current);
        }

        // returns expenseReportDataResponse with a message, boolean, report name, and the expenseStreamDTOs
        return new ResponseEntity<>(new ExpenseReportDataResponse("Report data retrieved successfully.", true, reportName, expenseStreamDTOs), HttpStatus.OK);
    }

    /**
     * This method checks if the reportName already exists for the authenticated user in the database
     * @param reportName - report name to check
     * @param user - current authenticated user
     * @return
     */
    public boolean checkIfReportNameExists(String reportName, User user) {
        return expenseReportRepository.existsByExpenseReportNameAndExpenseReportUser(reportName, user);
    }

    /**
     * This method finds the authenticated user in the SecurityContextHolder, extracts the username (email), and finds the authenticated user
     * in the database by using a findByUserEmail method
     * @return - authenticated user.
     */
    public User findAuthenticatedUser() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String username = userDetails.getUsername();

        return userRepository.findByUserEmail(username).orElse(null);
    }

    public ResponseEntity<CategoriesResponse<ExpenseCategoryDTO>> getExpenseCategories() {

        ArrayList<ExpenseCategory> expenseCategories = expenseCategoryRepository.findAllExpenseCategories().orElse(null);

        if (expenseCategories == null) {
            return new ResponseEntity<>(new CategoriesResponse<>("No expense categories found."), HttpStatus.OK);
        }

        ArrayList<ExpenseCategoryDTO> categories = new ArrayList<>();
        for(ExpenseCategory expenseCategory: expenseCategories) {

            ExpenseCategoryDTO current = new ExpenseCategoryDTO();
            current.setExpenseCategoryName(expenseCategory.getExpenseCategory());
            categories.add(current);
        }

        return new ResponseEntity<>(new CategoriesResponse<>(categories), HttpStatus.OK);
    }


}

