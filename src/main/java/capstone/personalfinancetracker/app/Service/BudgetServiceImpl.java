package capstone.personalfinancetracker.app.Service;


import capstone.personalfinancetracker.app.DTO.BudgetCategoryDTO;
import capstone.personalfinancetracker.app.DTO.BudgetReportDTO;
import capstone.personalfinancetracker.app.DTO.BudgetStreamDTO;
import capstone.personalfinancetracker.app.Entities.*;
import capstone.personalfinancetracker.app.Payload.Request.BudgetReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.*;
import capstone.personalfinancetracker.app.Repository.BudgetCategoryRepository;
import capstone.personalfinancetracker.app.Repository.BudgetReportRepository;
import capstone.personalfinancetracker.app.Repository.BudgetStreamRepository;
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
 * BudgetServiceImpl is a Service Class that implements the BudgetService that is responsible for processing business logic
 * for the Budget Tracker part of the Personal Finance Tracker Application.  It will handle the logic behind saving, save as-ing, deleting,
 * retrieving and sending budget report and budget stream data to and from the front end and database.
 */
@Service
public class BudgetServiceImpl implements BudgetService {

    // private repository interfaces are declared that will be injected and used in the service
    private final BudgetStreamRepository budgetStreamRepository;
    private final BudgetReportRepository budgetReportRepository;
    private final BudgetCategoryRepository budgetCategoryRepository;
    private final UserRepository userRepository;

    // repositories are injected
    @Autowired
    public BudgetServiceImpl(BudgetStreamRepository budgetStreamRepository, BudgetReportRepository budgetReportRepository, BudgetCategoryRepository budgetCategoryRepository, UserRepository userRepository) {
        this.budgetStreamRepository = budgetStreamRepository;
        this.budgetReportRepository = budgetReportRepository;
        this.budgetCategoryRepository = budgetCategoryRepository;
        this.userRepository = userRepository;
    }

    /**
     * This method is responsible for performing the save-as operation on
     * a users report data from the front end. The incoming data is not yet a report
     * but once the request data is unpacked, a new report will be created and each budgetStream
     * from the user will be tied to that report.
     * @param request - contains BudgetStreams that will become a report, along with the requested report name and description.
     * @return - BudgetDataResponse, if successful, will return a success message and the budgetStream Ids,
     *           if not successful, an error message will be returned.
     */
    public ResponseEntity<BudgetDataResponse> saveAsBudget(BudgetReportRequest request) {

        // finds authenticated user
        User authUser = findAuthenticatedUser();

        // checks if report name already exists
        boolean doesReportNameExist = checkIfReportNameExists(request.getMyReportName(), authUser);

        // conditional returns a response with a "report already exists" message if true
        if (doesReportNameExist) {
            return new ResponseEntity<>(new BudgetDataResponse("Report already exists."), HttpStatus.BAD_REQUEST);
        }

        // creates new BudgetReport that will link to the report's budgetStreams.
        BudgetReport report = new BudgetReport();

        if (request.getMyBudgetReportData().isEmpty()) {
            return new ResponseEntity<>(new BudgetDataResponse("Report is empty. Needs a minimum of 1 entry to save as."), HttpStatus.BAD_REQUEST);
        }

        // three arraylists initialized, one to store BudgetStreams to be saved in the database, one to store budgetStreamRequests coming from the front end
        // and one to store the budgetStreamIds once saved to the database
        ArrayList<BudgetStream> budgetStreams = new ArrayList<>();
        ArrayList<BudgetStreamDTO> budgetStreamRequests = request.getMyBudgetReportData();
        ArrayList<Integer> budgetStreamIds = new ArrayList<>();

        // for each loop iterates through each budgetStreamRequest
        // each iteration, a new BudgetStream object is created and its fields are populated with the data from the current BudgetStreamRequest.
        // the report and authenticated user are linked to each BudgetStream and then saved to the BudgetStreams ArrayList
        for (BudgetStreamDTO budgetStreamRequest: budgetStreamRequests) {
            BudgetStream budgetStream = new BudgetStream();
            budgetStream.setBudgetStreamName(budgetStreamRequest.getBudgetStreamName());
            budgetStream.setBudgetStreamAmount(budgetStreamRequest.getBudgetStreamAmount());
            budgetStream.setBudgetStreamCategory(budgetStreamRequest.getBudgetStreamCategory());
            budgetStream.setBudgetStreamDescription(budgetStreamRequest.getBudgetStreamDescription());
            budgetStream.setBudgetReport(report);
            budgetStream.setBudgetStreamUser(authUser);

            budgetStreams.add(budgetStream);
        }

        // sets all report fields details such as the report name and description from the user
        // and the creation date, last saved, the related user and budgetStreams
        report.setBudgetReportName(request.getMyReportName());
        report.setBudgetReportDescription(request.getMyReportDescription());
        report.setBudgetReportCreationDate(new Timestamp(System.currentTimeMillis()));
        report.setBudgetReportLastSavedDate(new Timestamp(System.currentTimeMillis()));
        report.setBudgetReportUser(authUser);
        report.setReportBudgetStreams(budgetStreams);

        // saves report to the database
        budgetReportRepository.save(report);

        // A list is created to store all newly saved BudgetStreams from that are returned from the .saveAll method
        List<BudgetStream> savedBudgetStreams = budgetStreamRepository.saveAll(budgetStreams);

        // iterates through each saved BudgetStream and extracts the id from each and saves into the ArrayList
        for (BudgetStream budgetStream: savedBudgetStreams) {
            int id = budgetStream.getBudgetStreamId();
            budgetStreamIds.add(id);
        }

        // returns BudgetDataResponse with responseMessage and the budgetStreamIds
        return new ResponseEntity<>(new BudgetDataResponse("Report saved successfully.", budgetStreamIds), HttpStatus.OK);
    }

    /**
     * This method is responsible for saving an BudgetReport and its BudgetStreams that already exist.
     * This method will also update existing BudgetStreams if they have new data, delete BudgetStreams from the
     * database if they no longer exist, and add new BudgetStreams to the database if they've been created by the user.
     * @param request - Contains report data which include the report name, description, and its corresponding BudgetStreams.
     * @return - BudgetDataResponse
     */
    public ResponseEntity<BudgetDataResponse> saveBudget(BudgetReportRequest request) {

        // finds authenticated user
        User authUser = findAuthenticatedUser();

        // finds current budgetReport by ReportName that was sent from the front end
        BudgetReport report = budgetReportRepository.findByBudgetReportNameAndBudgetReportUser(request.getMyReportName(), authUser).orElse(null);

        if (report == null) {
            return new ResponseEntity<>(new BudgetDataResponse("Report not found."), HttpStatus.BAD_REQUEST);
        }

        // Initializes two ArrayLists, one for budgetDataRequests from the front end,
        // and one to store budgetDataRequest ids, to compare to the database
        ArrayList<BudgetStreamDTO> budgetStreamRequests = request.getMyBudgetReportData();
        ArrayList<Integer> ids = new ArrayList<>();

        // for each loop iterates through each BudgetDataRequest object from the request from the front end
        for (BudgetStreamDTO budgetStreamRequest : budgetStreamRequests) {

            // grabs the id of the current BudgetDataRequest and saves it into currentId
            Long currentId = Long.valueOf(budgetStreamRequest.getBudgetStreamId());

            if (budgetStreamRequest.getBudgetStreamId() != 0) {
                if (budgetStreamRepository.existsById(currentId)) {
                    // if an entry in the budgetStreamRepository has the same id as an existing budgetStream coming from the front end
                    // we check if the values are the same,
                    BudgetStream current = budgetStreamRepository.findById(currentId).orElse(null);
                    //System.out.println(current.toString());

                    // each conditional below checks if the current budgetStream's (budgetStream matching the currentId which is the id of the budgetStreamRequest)
                    // field matches the field from the budgetStreamRequest, if they don't match, the current BudgetStream's field data is changed to the budgetStreamRequest data

                    if (!current.getBudgetStreamName().equals(budgetStreamRequest.getBudgetStreamName())) {
                        current.setBudgetStreamName(budgetStreamRequest.getBudgetStreamName());
                    }

                    if (!current.getBudgetStreamAmount().equals(budgetStreamRequest.getBudgetStreamAmount())) {
                        current.setBudgetStreamAmount(budgetStreamRequest.getBudgetStreamAmount());
                    }

                    if (!current.getBudgetStreamCategory().equals(budgetStreamRequest.getBudgetStreamCategory())) {
                        current.setBudgetStreamCategory(budgetStreamRequest.getBudgetStreamCategory());
                    }

                    if (!current.getBudgetStreamDescription().equals(budgetStreamRequest.getBudgetStreamDescription())) {
                        current.setBudgetStreamDescription(budgetStreamRequest.getBudgetStreamDescription());
                    }

                    // saves the current BudgetStream with the updated data
                    budgetStreamRepository.save(current);

                    // adds that id to the ids ArrayList
                    ids.add(current.getBudgetStreamId());

                }
            } else {
                // create new budgetstream with datarequest information since id = 0 (its a new entry from the front end)
                BudgetStream newBudgetStream = new BudgetStream();

                // sets all values of the newBudgetStream to the current budgetDataRequest values
                newBudgetStream.setBudgetStreamName(budgetStreamRequest.getBudgetStreamName());
                newBudgetStream.setBudgetStreamAmount(budgetStreamRequest.getBudgetStreamAmount());
                newBudgetStream.setBudgetStreamCategory(budgetStreamRequest.getBudgetStreamCategory());
                newBudgetStream.setBudgetStreamDescription(budgetStreamRequest.getBudgetStreamDescription());

                // sets the report of the newBudgetStream to the current report were saving to, and sets the user from userDetails
                newBudgetStream.setBudgetReport(report);
                newBudgetStream.setBudgetStreamUser(authUser);

                // saves newBudgetStream entry to the database
                BudgetStream savedStream = budgetStreamRepository.save(newBudgetStream);

                ids.add(Integer.valueOf(savedStream.getBudgetStreamId()));
            }
        }

        // grabs all budget streams associated with the current report were saving to
        List<BudgetStream> allBudgetStreams = budgetStreamRepository.findAllByBudgetReport(report);

        System.out.println(ids);
        // for each loop iterates through each budget stream
        for (BudgetStream budgetStream : allBudgetStreams) {

            // checks if the current id of the budgetstream does not exist in the ids arraylist,
            //if it doesn't exist it means, the entry in the database no longer needs to be there, so it gets deleted
            if (!ids.contains(budgetStream.getBudgetStreamId())) {
                budgetStreamRepository.delete(budgetStream);
            }
        }

        // sets report last saved date to the current time
        report.setBudgetReportLastSavedDate(new Timestamp(System.currentTimeMillis()));

        // saves updated report
        budgetReportRepository.save(report);

        // returns new BudgetDataResponse with message and budgetStreamIds
        return new ResponseEntity<>(new BudgetDataResponse("Report saved successfully.", ids), HttpStatus.OK);
    }


    /**
     * This method is responsible for deleting an BudgetReport from the database
     * @param request - contains report name
     * @return - GenericResponse which returns a response message back to the client (the user on the front end)
     */
    public ResponseEntity<GenericResponse> deleteBudget(BudgetReportRequest request) {

        User authUser = findAuthenticatedUser();
        BudgetReport report = budgetReportRepository.findByBudgetReportNameAndBudgetReportUser(request.getMyReportName(), authUser).orElse(null);

        if (report == null) {
            return new ResponseEntity<>(new GenericResponse("Report not found."), HttpStatus.BAD_REQUEST);
        }

        budgetReportRepository.delete(report);
        return new ResponseEntity<>(new GenericResponse("Report deleted successfully."), HttpStatus.OK);
    }


    /**
     * This method returns all BudgetReports associated with the authenticated user.
     * @return - BudgetReportsResponse (which contains all associated BudgetReports)
     */
    @Override
    public ResponseEntity<BudgetReportsResponse> getBudgetReports() {

        // fetches authenticated user
        User authUser = findAuthenticatedUser();

        // two ArrayLists are initialized, one stores all reports associated with the authenticated user
        // the other stores BudgetReportDTO's which will be sent back in the response
        ArrayList<BudgetReport> budgetReports = budgetReportRepository.findAllByBudgetReportUser(authUser).orElse(null);

        if (budgetReports == null) {
            return new ResponseEntity<>(new BudgetReportsResponse("No budget reports found."), HttpStatus.OK);
        }

        ArrayList<BudgetReportDTO> budgetReportDTOs = new ArrayList<>();

        // for each iterates through each BudgetReport associated with the authenticated user
        for (BudgetReport budgetReport: budgetReports) {

            // formats the report creation date and last saved date to be easier for the user to read
            SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
            String formattedReportDate = formatter.format(budgetReport.getBudgetReportCreationDate());
            String formattedReportLastSavedDate = formatter.format(budgetReport.getBudgetReportLastSavedDate());

            // creates a new BudgetReportDTO called current, and saves the current BudgetReports field data to the matching fields in the BudgetReportDTO
            BudgetReportDTO current = new BudgetReportDTO();

            current.setBudgetReportId(budgetReport.getBudgetReportId());
            current.setBudgetReportName(budgetReport.getBudgetReportName());
            current.setBudgetReportDate(formattedReportDate);
            current.setBudgetReportLastSaved(formattedReportLastSavedDate);
            current.setBudgetReportDescription(budgetReport.getBudgetReportDescription());

            // adds the current to the budgetReportDTOs ArrayList
            budgetReportDTOs.add(current);
        }

        // returns the BudgetReportsResponse response with a message, boolean, and the budgetReportsDTO's
        return new ResponseEntity<>(new BudgetReportsResponse("Reports retrieved successfully.", true, budgetReportDTOs), HttpStatus.OK);
    }

    /**
     * This method returns a specific reports data (which includes the report name and corresponding BudgetStream's tied to the report)
     * @param id - id of the specific report
     * @return - BudgetReportDataResponse (includes message, boolean, report name, and list of BudgetStreams)
     */
    public ResponseEntity<BudgetReportDataResponse> getBudgetReportData(int id) {

        User authUser = findAuthenticatedUser();

        // finds current report based on provided id
        BudgetReport report = budgetReportRepository.findByBudgetReportIdAndBudgetReportUser(id, authUser).orElse(null);

        if (report == null) {
            return new ResponseEntity<>(new BudgetReportDataResponse("Report with specified id does not exist."), HttpStatus.BAD_REQUEST);
        }

        // grabs report name from report
        String reportName = report.getBudgetReportName();

        // initializes list and arraylist, the list stores all BudgetStreams fetched from the database tied to the budgetReport
        // the Arraylist stores all budgetStreamDTO's that will be returned in the response
        List<BudgetStream> budgetStreams = budgetStreamRepository.findAllByBudgetReport(report);
        ArrayList<BudgetStreamDTO> budgetStreamDTOs = new ArrayList<>();

        // for each iterates through each BudgetStream fetched from the database
        for (BudgetStream budgetStream: budgetStreams) {

            // creates a current BudgetStreamDTO, sets all fields equal to the fields in the current BudgetStream
            BudgetStreamDTO current = new BudgetStreamDTO();
            current.setBudgetStreamId(budgetStream.getBudgetStreamId());
            current.setBudgetStreamName(budgetStream.getBudgetStreamName());
            current.setBudgetStreamAmount(budgetStream.getBudgetStreamAmount());
            current.setBudgetStreamCategory(budgetStream.getBudgetStreamCategory());
            current.setBudgetStreamDescription(budgetStream.getBudgetStreamDescription());

            // adds the current to the budgetStreamsDTOs ArrayList
            budgetStreamDTOs.add(current);
        }

        // returns budgetReportDataResponse with a message, boolean, report name, and the budgetStreamDTOs
        return new ResponseEntity<>(new BudgetReportDataResponse("Report data retrieved successfully.", true, reportName, budgetStreamDTOs), HttpStatus.OK);
    }

    /**
     * This method checks if the reportName already exists for the authenticated user in the database
     * @param reportName - report name to check
     * @param user - current authenticated user
     * @return
     */
    public boolean checkIfReportNameExists(String reportName, User user) {
        return budgetReportRepository.existsByBudgetReportNameAndBudgetReportUser(reportName, user);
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

    public ResponseEntity<CategoriesResponse<BudgetCategoryDTO>> getBudgetCategories() {

        ArrayList<BudgetCategory> budgetCategories = budgetCategoryRepository.findAllBudgetCategories().orElse(null);

        if (budgetCategories == null) {
            return new ResponseEntity<>(new CategoriesResponse<>("No budget categories found."), HttpStatus.OK);
        }

        ArrayList<BudgetCategoryDTO> categories = new ArrayList<>();
        for(BudgetCategory budgetCategory: budgetCategories) {

            BudgetCategoryDTO current = new BudgetCategoryDTO();
            current.setBudgetCategoryName(budgetCategory.getBudgetCategory());
            categories.add(current);
        }

        return new ResponseEntity<>(new CategoriesResponse<>(categories), HttpStatus.OK);

    }

}

