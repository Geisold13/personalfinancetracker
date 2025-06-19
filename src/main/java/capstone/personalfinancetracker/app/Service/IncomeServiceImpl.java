package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.DTO.IncomeCategoryDTO;
import capstone.personalfinancetracker.app.DTO.IncomeReportDTO;
import capstone.personalfinancetracker.app.DTO.IncomeStreamDTO;
import capstone.personalfinancetracker.app.Entities.IncomeCategory;
import capstone.personalfinancetracker.app.Entities.IncomeReport;
import capstone.personalfinancetracker.app.Entities.IncomeStream;
import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.IncomeReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.*;
import capstone.personalfinancetracker.app.Repository.IncomeCategoryRepository;
import capstone.personalfinancetracker.app.Repository.IncomeReportRepository;
import capstone.personalfinancetracker.app.Repository.IncomeStreamRepository;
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
import java.util.Optional;

/**
 * IncomeServiceImpl is the implementation class of IncomeService
 * and is responsible for handling business logic of anything related to
 * storing, retrieving, updating, deleting, and validating incomeStream's
 * and incomeReports in the Personal Finance Tracker application.
 */
@Service
public class IncomeServiceImpl implements IncomeService {

    // private repository interfaces are declared that will be injected and used in the service
    private final IncomeStreamRepository incomeStreamRepository;
    private final IncomeReportRepository incomeReportRepository;
    private final IncomeCategoryRepository incomeCategoryRepository;
    private final UserRepository userRepository;

    // repositories are injected
    @Autowired
    public IncomeServiceImpl(IncomeStreamRepository incomeStreamRepository, IncomeReportRepository incomeReportRepository, IncomeCategoryRepository incomeCategoryRepository, UserRepository userRepository) {
        this.incomeStreamRepository = incomeStreamRepository;
        this.incomeReportRepository = incomeReportRepository;
        this.incomeCategoryRepository = incomeCategoryRepository;
        this.userRepository = userRepository;
    }

    /**
     * This method is responsible for performing the save-as operation on
     * a users report data from the front end. The incoming data is not yet a report
     * but once the request data is unpacked, a new report will be created and each incomeStream
     * from the user will be tied to that report.
     * @param request - contains IncomeStreams that will become a report, along with the requested report name and description.
     * @return - IncomeDataResponse, if successful, will return a success message and the incomeStream Ids,
     *           if not successful, an error message will be returned.
     */
    public ResponseEntity<IncomeDataResponse> saveAsIncome(IncomeReportRequest request) {

        // finds authenticated user
        User authUser = findAuthenticatedUser();

        // checks if report name already exists
        boolean doesReportNameExist = checkIfReportNameExists(request.getMyReportName(), authUser);

        // conditional returns a response with a "report already exists" message if true
        if (doesReportNameExist) {
            return new ResponseEntity<>(new IncomeDataResponse("Report already exists."), HttpStatus.BAD_REQUEST);
        }

        // creates new IncomeReport that will link to the report's incomeStreams.
        IncomeReport report = new IncomeReport();

        if (request.getMyIncomeReportData().isEmpty()) {
            return new ResponseEntity<>(new IncomeDataResponse("Report is empty. Needs a minimum of 1 entry to save as."), HttpStatus.BAD_REQUEST);
        }

        // three arraylists initialized, one to store IncomeStreams to be saved in the database, one to store incomeStreamRequests coming from the front end
        // and one to store the incomeStreamIds once saved to the database
        ArrayList<IncomeStream> incomeStreams = new ArrayList<>();
        ArrayList<IncomeStreamDTO> incomeStreamRequests = request.getMyIncomeReportData();
        ArrayList<Integer> incomeStreamIds = new ArrayList<>();



        // for each loop iterates through each incomeStreamRequest
        // each iteration, a new IncomeStream object is created and its fields are populated with the data from the current IncomeStreamRequest.
        // the report and authenticated user are linked to each IncomeStream and then saved to the IncomeStreams ArrayList
        for (IncomeStreamDTO incomeStreamRequest: incomeStreamRequests) {
            IncomeStream incomeStream = new IncomeStream();
            incomeStream.setIncomeStreamName(incomeStreamRequest.getIncomeStreamName());
            incomeStream.setIncomeStreamAmount(incomeStreamRequest.getIncomeStreamAmount());
            incomeStream.setIncomeStreamDate(incomeStreamRequest.getIncomeStreamDate());
            incomeStream.setIncomeStreamCategory(incomeStreamRequest.getIncomeStreamCategory());
            incomeStream.setIncomeStreamDescription(incomeStreamRequest.getIncomeStreamDescription());
            incomeStream.setIncomeReport(report);
            incomeStream.setIncomeStreamUser(authUser);

            incomeStreams.add(incomeStream);
        }

        // sets all report fields details such as the report name and description from the user
        // and the creation date, last saved, the related user and incomeStreams
        report.setIncomeReportName(request.getMyReportName());
        report.setIncomeReportDescription(request.getMyReportDescription());
        report.setIncomeReportCreationDate(new Timestamp(System.currentTimeMillis()));
        report.setIncomeReportLastSavedDate(new Timestamp(System.currentTimeMillis()));
        report.setIncomeReportUser(authUser);
        report.setReportIncomeStreams(incomeStreams);

        // saves report to the database
        incomeReportRepository.save(report);

        // A list is created to store all newly saved IncomeStreams from that are returned from the .saveAll method
        List<IncomeStream> savedIncomeStreams = incomeStreamRepository.saveAll(incomeStreams);

        // iterates through each saved IncomeStream and extracts the id from each and saves into the ArrayList
        for (IncomeStream incomeStream: savedIncomeStreams) {
            int id = incomeStream.getIncomeStreamId();
            incomeStreamIds.add(id);
        }

        // returns IncomeDataResponse with responseMessage and the incomeStreamIds
        return new ResponseEntity<>(new IncomeDataResponse("Report saved successfully.", incomeStreamIds), HttpStatus.OK);
    }

    /**
     * This method is responsible for saving an IncomeReport and its IncomeStreams that already exist.
     * This method will also update existing IncomeStreams if they have new data, delete IncomeStreams from the
     * database if they no longer exist, and add new IncomeStreams to the database if they've been created by the user.
     * @param request - Contains report data which include the report name, description, and its corresponding IncomeStreams.
     * @return - IncomeDataResponse
     */
    public ResponseEntity<IncomeDataResponse> saveIncome(IncomeReportRequest request) {

        // finds authenticated user
        User authUser = findAuthenticatedUser();

        // finds current incomeReport by ReportName that was sent from the front end
        IncomeReport report = incomeReportRepository.findByIncomeReportNameAndIncomeReportUser(request.getMyReportName(), authUser).orElse(null);

        if (report == null) {
            return new ResponseEntity<>(new IncomeDataResponse("Report not found."), HttpStatus.BAD_REQUEST);
        }

        // Initializes two ArrayLists, one for incomeDataRequests from the front end,
        // and one to store incomeDataRequest ids, to compare to the database
        ArrayList<IncomeStreamDTO> incomeStreamRequests = request.getMyIncomeReportData();
        ArrayList<Integer> ids = new ArrayList<>();

        // for each loop iterates through each IncomeDataRequest object from the request from the front end
        for (IncomeStreamDTO incomeStreamRequest : incomeStreamRequests) {

            // grabs the id of the current IncomeDataRequest and saves it into currentId
            Long currentId = Long.valueOf(incomeStreamRequest.getIncomeStreamId());

            if (incomeStreamRequest.getIncomeStreamId() != 0) {
                if (incomeStreamRepository.existsById(currentId)) {
                    // if an entry in the incomeStreamRepository has the same id as an existing incomeStream coming from the front end
                    // we check if the values are the same,
                    IncomeStream current = incomeStreamRepository.findById(currentId).orElse(null);
                    //System.out.println(current.toString());

                    // each conditional below checks if the current incomeStream's (incomeStream matching the currentId which is the id of the incomeStreamRequest)
                    // field matches the field from the incomeStreamRequest, if they don't match, the current IncomeStream's field data is changed to the incomeStreamRequest data

                    if (!current.getIncomeStreamName().equals(incomeStreamRequest.getIncomeStreamName())) {
                        current.setIncomeStreamName(incomeStreamRequest.getIncomeStreamName());
                    }

                    if (!current.getIncomeStreamAmount().equals(incomeStreamRequest.getIncomeStreamAmount())) {
                        current.setIncomeStreamAmount(incomeStreamRequest.getIncomeStreamAmount());
                    }

                    if (!current.getIncomeStreamDate().equals(incomeStreamRequest.getIncomeStreamDate())) {
                        current.setIncomeStreamDate(incomeStreamRequest.getIncomeStreamDate());
                    }

                    if (!current.getIncomeStreamCategory().equals(incomeStreamRequest.getIncomeStreamCategory())) {
                        current.setIncomeStreamCategory(incomeStreamRequest.getIncomeStreamCategory());
                    }

                    if (!current.getIncomeStreamDescription().equals(incomeStreamRequest.getIncomeStreamDescription())) {
                        current.setIncomeStreamDescription(incomeStreamRequest.getIncomeStreamDescription());
                    }

                    // saves the current IncomeStream with the updated data
                    incomeStreamRepository.save(current);

                    // adds that id to the ids ArrayList
                    ids.add(current.getIncomeStreamId());

                }
            } else {
                // create new incomestream with datarequest information since id = 0 (its a new entry from the front end)
                IncomeStream newIncomeStream = new IncomeStream();

                // sets all values of the newIncomeStream to the current incomeDataRequest values
                newIncomeStream.setIncomeStreamName(incomeStreamRequest.getIncomeStreamName());
                newIncomeStream.setIncomeStreamAmount(incomeStreamRequest.getIncomeStreamAmount());
                newIncomeStream.setIncomeStreamDate(incomeStreamRequest.getIncomeStreamDate());
                newIncomeStream.setIncomeStreamCategory(incomeStreamRequest.getIncomeStreamCategory());
                newIncomeStream.setIncomeStreamDescription(incomeStreamRequest.getIncomeStreamDescription());

                // sets the report of the newIncomeStream to the current report were saving to, and sets the user from userDetails
                newIncomeStream.setIncomeReport(report);
                newIncomeStream.setIncomeStreamUser(authUser);

                // saves newIncomeStream entry to the database
                IncomeStream savedStream = incomeStreamRepository.save(newIncomeStream);

                ids.add(Integer.valueOf(savedStream.getIncomeStreamId()));
            }
        }

        // grabs all income streams associated with the current report were saving to
        List<IncomeStream> allIncomeStreams = incomeStreamRepository.findAllByIncomeReport(report);

        System.out.println(ids);
        // for each loop iterates through each income stream
        for (IncomeStream incomeStream : allIncomeStreams) {

            // checks if the current id of the incomestream does not exist in the ids arraylist,
            //if it doesn't exist it means, the entry in the database no longer needs to be there, so it gets deleted
            if (!ids.contains(incomeStream.getIncomeStreamId())) {
                incomeStreamRepository.delete(incomeStream);
            }
        }

        // sets report last saved date to the current time
        report.setIncomeReportLastSavedDate(new Timestamp(System.currentTimeMillis()));

        // saves updated report
        incomeReportRepository.save(report);

        // returns new IncomeDataResponse with message and incomeStreamIds
        return new ResponseEntity<>(new IncomeDataResponse("Report saved successfully.", ids), HttpStatus.OK);
    }

    /**
     * This method is responsible for deleting an IncomeReport from the database
     * @param request - contains report name
     * @return - GenericResponse which returns a response message back to the client (the user on the front end)
     */
    public ResponseEntity<GenericResponse> deleteIncome(IncomeReportRequest request) {

        User authUser = findAuthenticatedUser();
        IncomeReport report = incomeReportRepository.findByIncomeReportNameAndIncomeReportUser(request.getMyReportName(), authUser).orElse(null);

        if (report == null) {
            return new ResponseEntity<>(new GenericResponse("Report not found."), HttpStatus.BAD_REQUEST);
        }

        incomeReportRepository.delete(report);
        return new ResponseEntity<>(new GenericResponse("Report deleted successfully."), HttpStatus.OK);
    }


    /**
     * This method returns all IncomeReports associated with the authenticated user.
     * @return - IncomeReportsResponse (which contains all associated IncomeReports)
     */
    @Override
    public ResponseEntity<IncomeReportsResponse> getIncomeReports() {

        // fetches authenticated user
        User authUser = findAuthenticatedUser();

        // two ArrayLists are initialized, one stores all reports associated with the authenticated user
        // the other stores IncomeReportDTO's which will be sent back in the response
        ArrayList<IncomeReport> incomeReports = incomeReportRepository.findAllByIncomeReportUser(authUser).orElse(null);

        if (incomeReports == null) {
            return new ResponseEntity<>(new IncomeReportsResponse("No income reports found."), HttpStatus.OK);
        }

        ArrayList<IncomeReportDTO> incomeReportDTOs = new ArrayList<>();

        // for each iterates through each IncomeReport associated with the authenticated user
        for (IncomeReport incomeReport: incomeReports) {

            // formats the report creation date and last saved date to be easier for the user to read
            SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
            String formattedReportDate = formatter.format(incomeReport.getIncomeReportCreationDate());
            String formattedReportLastSavedDate = formatter.format(incomeReport.getIncomeReportLastSavedDate());

            // creates a new IncomeReportDTO called current, and saves the current IncomeReports field data to the matching fields in the IncomeReportDTO
            IncomeReportDTO current = new IncomeReportDTO();

            current.setIncomeReportId(incomeReport.getIncomeReportId());
            current.setIncomeReportName(incomeReport.getIncomeReportName());
            current.setIncomeReportDate(formattedReportDate);
            current.setIncomeReportLastSaved(formattedReportLastSavedDate);
            current.setIncomeReportDescription(incomeReport.getIncomeReportDescription());

            // adds the current to the incomeReportDTOs ArrayList
            incomeReportDTOs.add(current);
        }

        // returns the IncomeReportsResponse response with a message, boolean, and the incomeReportsDTO's
        return new ResponseEntity<>(new IncomeReportsResponse("Reports retrieved successfully.", true, incomeReportDTOs), HttpStatus.OK);
    }

    /**
     * This method returns a specific reports data (which includes the report name and corresponding IncomeStream's tied to the report)
     * @param id - id of the specific report
     * @return - IncomeReportDataResponse (includes message, boolean, report name, and list of IncomeStreams)
     */
    public ResponseEntity<IncomeReportDataResponse> getIncomeReportData(int id) {

        User authUser = findAuthenticatedUser();

        // finds current report based on provided id
        IncomeReport report = incomeReportRepository.findByIncomeReportIdAndIncomeReportUser(id, authUser).orElse(null);

        if (report == null) {
            return new ResponseEntity<>(new IncomeReportDataResponse("Report with specified id does not exist."), HttpStatus.BAD_REQUEST);
        }

        // grabs report name from report
        String reportName = report.getIncomeReportName();

        // initializes list and arraylist, the list stores all IncomeStreams fetched from the database tied to the incomeReport
        // the Arraylist stores all incomeStreamDTO's that will be returned in the response
        List<IncomeStream> incomeStreams = incomeStreamRepository.findAllByIncomeReport(report);
        ArrayList<IncomeStreamDTO> incomeStreamDTOs = new ArrayList<>();

        // for each iterates through each IncomeStream fetched from the database
        for (IncomeStream incomeStream: incomeStreams) {

            // creates a current IncomeStreamDTO, sets all fields equal to the fields in the current IncomeStream
            IncomeStreamDTO current = new IncomeStreamDTO();
            current.setIncomeStreamId(incomeStream.getIncomeStreamId());
            current.setIncomeStreamName(incomeStream.getIncomeStreamName());
            current.setIncomeStreamAmount(incomeStream.getIncomeStreamAmount());
            current.setIncomeStreamDate(incomeStream.getIncomeStreamDate());
            current.setIncomeStreamCategory(incomeStream.getIncomeStreamCategory());
            current.setIncomeStreamDescription(incomeStream.getIncomeStreamDescription());

            // adds the current to the incomeStreamsDTOs ArrayList
            incomeStreamDTOs.add(current);
        }

        // returns incomeReportDataResponse with a message, boolean, report name, and the incomeStreamDTOs
        return new ResponseEntity<>(new IncomeReportDataResponse("Report data retrieved successfully.", true, reportName, incomeStreamDTOs), HttpStatus.OK);
    }

    /**
     * This method checks if the reportName already exists for the authenticated user in the database
     * @param reportName - report name to check
     * @param user - current authenticated user
     * @return
     */
    public boolean checkIfReportNameExists(String reportName, User user) {
        return incomeReportRepository.existsByIncomeReportNameAndIncomeReportUser(reportName, user);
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

    public ResponseEntity<CategoriesResponse<IncomeCategoryDTO>> getIncomeCategories() {

        ArrayList<IncomeCategory> incomeCategories = incomeCategoryRepository.findAllIncomeCategories().orElse(null);

        if (incomeCategories == null) {
            return new ResponseEntity<>(new CategoriesResponse<>("No income categories found."), HttpStatus.OK);
        }

        ArrayList<IncomeCategoryDTO> categories = new ArrayList<>();
        for(IncomeCategory incomeCategory: incomeCategories) {

            IncomeCategoryDTO current = new IncomeCategoryDTO();
            current.setIncomeCategoryName(incomeCategory.getIncomeCategory());
            categories.add(current);
        }

        return new ResponseEntity<>(new CategoriesResponse<>(categories), HttpStatus.OK);

    }


}
