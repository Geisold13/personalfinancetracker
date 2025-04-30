package capstone.personalfinancetracker.app.service;

import capstone.personalfinancetracker.app.DTO.ExpenseStreamDTO;
import capstone.personalfinancetracker.app.Entities.ExpenseReport;
import capstone.personalfinancetracker.app.Entities.ExpenseStream;
import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.ExpenseReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.ExpenseDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.ExpenseReportDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.ExpenseReportsResponse;
import capstone.personalfinancetracker.app.Payload.Response.GenericResponse;
import capstone.personalfinancetracker.app.Repository.ExpenseReportRepository;
import capstone.personalfinancetracker.app.Repository.ExpenseStreamRepository;
import capstone.personalfinancetracker.app.Repository.UserRepository;
import capstone.personalfinancetracker.app.Service.ExpenseServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ExpenseServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private ExpenseReportRepository expenseReportRepository;

    @Mock
    private ExpenseStreamRepository expenseStreamRepository;

    @InjectMocks
    private ExpenseServiceImpl expenseService;


    @BeforeEach
    void setUp() {

        UserDetails mockUserDetails = new org.springframework.security.core.userdetails.User("john_doe", "password", List.of(new SimpleGrantedAuthority("ROLE_USER")));

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        Authentication authentication = new UsernamePasswordAuthenticationToken(mockUserDetails, "password", mockUserDetails.getAuthorities());
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void saveAsExpense_reportNameAlreadyExists_shouldReturnErrorResponse() {
        // arrange
        String reportName = "ReportNameThatExists";
        String reportDescription = "ReportDescription";
        ArrayList<ExpenseStreamDTO> expenseStreams = new ArrayList<>();

        ExpenseReportRequest request = new ExpenseReportRequest(reportName, reportDescription, expenseStreams);
        User mockUser = expenseService.findAuthenticatedUser();
        when(expenseReportRepository.existsByExpenseReportNameAndExpenseReportUser(reportName, mockUser)).thenReturn(true);

        // act
        ResponseEntity<ExpenseDataResponse> response = expenseService.saveAsExpense(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat((response.getBody()).getResponseMessage()).isEqualTo("Report already exists.");
        assertThat((response.getStatusCode())).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void saveAsExpense_reportNameDoesNotExistAndHasReportData_shouldReturnSuccessResponse() {
        // arrange
        String reportName = "ReportNameThatDoesNotExist";
        String reportDescription = "ReportDescription";
        ArrayList<ExpenseStreamDTO> expenseStreams = new ArrayList<>();
        expenseStreams.add(new ExpenseStreamDTO());

        ExpenseReportRequest request = new ExpenseReportRequest(reportName, reportDescription, expenseStreams);
        User mockUser = expenseService.findAuthenticatedUser();
        when(expenseReportRepository.existsByExpenseReportNameAndExpenseReportUser(reportName, mockUser)).thenReturn(false);

        // act
        ResponseEntity<ExpenseDataResponse> response = expenseService.saveAsExpense(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report saved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void saveAsExpense_reportNameDoesNotExistAndExpenseReportDataIsEmpty_shouldReturnErrorResponse() {
        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<ExpenseStreamDTO> expenseStreams = new ArrayList<>();

        ExpenseReportRequest request = new ExpenseReportRequest(reportName, reportDescription, expenseStreams);
        User mockUser = expenseService.findAuthenticatedUser();
        when(expenseReportRepository.existsByExpenseReportNameAndExpenseReportUser(reportName, mockUser)).thenReturn(false);

        // act
        ResponseEntity<ExpenseDataResponse> response = expenseService.saveAsExpense(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report is empty. Needs a minimum of 1 entry to save as.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void saveExpense_reportDoesNotExist_shouldReturnErrorResponse() {
        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<ExpenseStreamDTO> expenseStreams = new ArrayList<>();

        ExpenseReportRequest request = new ExpenseReportRequest(reportName, reportDescription, expenseStreams);
        User mockUser = expenseService.findAuthenticatedUser();
        when(expenseReportRepository.findByExpenseReportNameAndExpenseReportUser(reportName, mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<ExpenseDataResponse> response = expenseService.saveExpense(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report not found.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);

    }

    @Test
    void saveExpense_reportExists_shouldReturnSuccessResponse() {
        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<ExpenseStreamDTO> expenseStreams = new ArrayList<>();

        ExpenseReportRequest request = new ExpenseReportRequest(reportName, reportDescription, expenseStreams);
        User mockUser = expenseService.findAuthenticatedUser();
        when(expenseReportRepository.findByExpenseReportNameAndExpenseReportUser(reportName, mockUser)).thenReturn(Optional.of(new ExpenseReport()));

        // act
        ResponseEntity<ExpenseDataResponse> response = expenseService.saveExpense(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report saved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

    }

    @Test
    void deleteExpense_reportDoesNotExist_shouldReturnErrorResponse() {

        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<ExpenseStreamDTO> expenseStreams = new ArrayList<>();

        ExpenseReportRequest request = new ExpenseReportRequest(reportName, reportDescription, expenseStreams);
        User mockUser = expenseService.findAuthenticatedUser();
        when(expenseReportRepository.findByExpenseReportNameAndExpenseReportUser(reportName, mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<GenericResponse> response = expenseService.deleteExpense(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponse()).isEqualTo("Report not found.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void deleteExpense_reportExists_shouldReturnSuccessResponse() {

        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<ExpenseStreamDTO> expenseStreams = new ArrayList<>();

        ExpenseReportRequest request = new ExpenseReportRequest(reportName, reportDescription, expenseStreams);
        User mockUser = expenseService.findAuthenticatedUser();
        when(expenseReportRepository.findByExpenseReportNameAndExpenseReportUser(reportName, mockUser)).thenReturn(Optional.of(new ExpenseReport()));

        // act
        ResponseEntity<GenericResponse> response = expenseService.deleteExpense(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponse()).isEqualTo("Report deleted successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getExpenseReports_NoReportsFound_shouldReturnSuccessResponse() {

        // arrange
        User mockUser = expenseService.findAuthenticatedUser();
        when(expenseReportRepository.findAllByExpenseReportUser(mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<ExpenseReportsResponse> response = expenseService.getExpenseReports();

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("No expense reports found.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getExpenseReports_ReportsFound_shouldReturnSuccessResponse() {

        // arrange
        User mockUser = expenseService.findAuthenticatedUser();

        List<ExpenseStream> streams = new ArrayList<>();
        streams.add(new ExpenseStream());

        ArrayList<ExpenseReport> reports = new ArrayList<>();

        ExpenseReport report = new ExpenseReport();

        report.setExpenseReportName("ReportName");
        report.setExpenseReportDescription("ReportDescription");
        report.setExpenseReportCreationDate(new Timestamp(System.currentTimeMillis()));
        report.setExpenseReportLastSavedDate(new Timestamp(System.currentTimeMillis()));
        report.setExpenseReportUser(mockUser);
        report.setReportExpenseStreams(streams);

        reports.add(report);
        when(expenseReportRepository.findAllByExpenseReportUser(mockUser)).thenReturn(Optional.of(reports));

        // act
        ResponseEntity<ExpenseReportsResponse> response = expenseService.getExpenseReports();

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Reports retrieved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getExpenseReportData_idExists_shouldReturnSuccessResponse() {
        // arrange
        User mockUser = expenseService.findAuthenticatedUser();
        int reportId = 1;
        ExpenseReport report = new ExpenseReport();

        when(expenseReportRepository.findByExpenseReportIdAndExpenseReportUser(reportId, mockUser)).thenReturn(Optional.of(report));

        // act
        ResponseEntity<ExpenseReportDataResponse> response = expenseService.getExpenseReportData(reportId);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getMessage()).isEqualTo("Report data retrieved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

    }

    @Test
    void getExpenseReportData_idDoesNotExist_shouldReturnErrorResponse() {

        // arrange
        User mockUser = expenseService.findAuthenticatedUser();
        int reportId = 1;
        when(expenseReportRepository.findByExpenseReportIdAndExpenseReportUser(reportId, mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<ExpenseReportDataResponse> response = expenseService.getExpenseReportData(reportId);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getMessage()).isEqualTo("Report with specified id does not exist.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);

    }

    @Test
    void checkIfReportNameExists_reportExists_shouldReturnTrue() {
        // arrange
        User mockUser = expenseService.findAuthenticatedUser();
        String reportName = "ReportName";

        when(expenseReportRepository.existsByExpenseReportNameAndExpenseReportUser(reportName, mockUser)).thenReturn(true);

        // act
        boolean exists = expenseService.checkIfReportNameExists(reportName, mockUser);

        // assert
        assertThat(exists).isTrue();
    }

    @Test
    void checkIfReportNameExists_reportDoesNotExist_shouldReturnFalse() {
        // arrange
        User mockUser = expenseService.findAuthenticatedUser();
        String reportName = "ReportName";

        when(expenseReportRepository.existsByExpenseReportNameAndExpenseReportUser(reportName, mockUser)).thenReturn(false);

        // act
        boolean exists = expenseService.checkIfReportNameExists(reportName, mockUser);

        // assert
        assertThat(exists).isFalse();
    }
}

