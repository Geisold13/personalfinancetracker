package capstone.personalfinancetracker.app.service;

import capstone.personalfinancetracker.app.DTO.BudgetStreamDTO;
import capstone.personalfinancetracker.app.Entities.BudgetReport;
import capstone.personalfinancetracker.app.Entities.BudgetStream;
import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.BudgetReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.BudgetDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.BudgetReportDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.BudgetReportsResponse;
import capstone.personalfinancetracker.app.Payload.Response.GenericResponse;
import capstone.personalfinancetracker.app.Repository.BudgetReportRepository;
import capstone.personalfinancetracker.app.Repository.BudgetStreamRepository;
import capstone.personalfinancetracker.app.Repository.UserRepository;
import capstone.personalfinancetracker.app.Service.BudgetServiceImpl;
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
public class BudgetServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private BudgetReportRepository budgetReportRepository;

    @Mock
    private BudgetStreamRepository budgetStreamRepository;

    @InjectMocks
    private BudgetServiceImpl budgetService;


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
    void saveAsBudget_reportNameAlreadyExists_shouldReturnErrorResponse() {
        // arrange
        String reportName = "ReportNameThatExists";
        String reportDescription = "ReportDescription";
        ArrayList<BudgetStreamDTO> budgetStreams = new ArrayList<>();

        BudgetReportRequest request = new BudgetReportRequest(reportName, reportDescription, budgetStreams);
        User mockUser = budgetService.findAuthenticatedUser();
        when(budgetReportRepository.existsByBudgetReportNameAndBudgetReportUser(reportName, mockUser)).thenReturn(true);

        // act
        ResponseEntity<BudgetDataResponse> response = budgetService.saveAsBudget(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat((response.getBody()).getResponseMessage()).isEqualTo("Report already exists.");
        assertThat((response.getStatusCode())).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void saveAsBudget_reportNameDoesNotExistAndHasReportData_shouldReturnSuccessResponse() {
        // arrange
        String reportName = "ReportNameThatDoesNotExist";
        String reportDescription = "ReportDescription";
        ArrayList<BudgetStreamDTO> budgetStreams = new ArrayList<>();
        budgetStreams.add(new BudgetStreamDTO());

        BudgetReportRequest request = new BudgetReportRequest(reportName, reportDescription, budgetStreams);
        User mockUser = budgetService.findAuthenticatedUser();
        when(budgetReportRepository.existsByBudgetReportNameAndBudgetReportUser(reportName, mockUser)).thenReturn(false);

        // act
        ResponseEntity<BudgetDataResponse> response = budgetService.saveAsBudget(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report saved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void saveAsBudget_reportNameDoesNotExistAndBudgetReportDataIsEmpty_shouldReturnErrorResponse() {
        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<BudgetStreamDTO> budgetStreams = new ArrayList<>();

        BudgetReportRequest request = new BudgetReportRequest(reportName, reportDescription, budgetStreams);
        User mockUser = budgetService.findAuthenticatedUser();
        when(budgetReportRepository.existsByBudgetReportNameAndBudgetReportUser(reportName, mockUser)).thenReturn(false);

        // act
        ResponseEntity<BudgetDataResponse> response = budgetService.saveAsBudget(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report is empty. Needs a minimum of 1 entry to save as.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void saveBudget_reportDoesNotExist_shouldReturnErrorResponse() {
        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<BudgetStreamDTO> budgetStreams = new ArrayList<>();

        BudgetReportRequest request = new BudgetReportRequest(reportName, reportDescription, budgetStreams);
        User mockUser = budgetService.findAuthenticatedUser();
        when(budgetReportRepository.findByBudgetReportNameAndBudgetReportUser(reportName, mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<BudgetDataResponse> response = budgetService.saveBudget(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report not found.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);

    }

    @Test
    void saveBudget_reportExists_shouldReturnSuccessResponse() {
        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<BudgetStreamDTO> budgetStreams = new ArrayList<>();

        BudgetReportRequest request = new BudgetReportRequest(reportName, reportDescription, budgetStreams);
        User mockUser = budgetService.findAuthenticatedUser();
        when(budgetReportRepository.findByBudgetReportNameAndBudgetReportUser(reportName, mockUser)).thenReturn(Optional.of(new BudgetReport()));

        // act
        ResponseEntity<BudgetDataResponse> response = budgetService.saveBudget(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report saved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

    }

    @Test
    void deleteBudget_reportDoesNotExist_shouldReturnErrorResponse() {

        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<BudgetStreamDTO> budgetStreams = new ArrayList<>();

        BudgetReportRequest request = new BudgetReportRequest(reportName, reportDescription, budgetStreams);
        User mockUser = budgetService.findAuthenticatedUser();
        when(budgetReportRepository.findByBudgetReportNameAndBudgetReportUser(reportName, mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<GenericResponse> response = budgetService.deleteBudget(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponse()).isEqualTo("Report not found.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void deleteBudget_reportExists_shouldReturnSuccessResponse() {

        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<BudgetStreamDTO> budgetStreams = new ArrayList<>();

        BudgetReportRequest request = new BudgetReportRequest(reportName, reportDescription, budgetStreams);
        User mockUser = budgetService.findAuthenticatedUser();
        when(budgetReportRepository.findByBudgetReportNameAndBudgetReportUser(reportName, mockUser)).thenReturn(Optional.of(new BudgetReport()));

        // act
        ResponseEntity<GenericResponse> response = budgetService.deleteBudget(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponse()).isEqualTo("Report deleted successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getBudgetReports_NoReportsFound_shouldReturnSuccessResponse() {

        // arrange
        User mockUser = budgetService.findAuthenticatedUser();
        when(budgetReportRepository.findAllByBudgetReportUser(mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<BudgetReportsResponse> response = budgetService.getBudgetReports();

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("No budget reports found.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getBudgetReports_ReportsFound_shouldReturnSuccessResponse() {

        // arrange
        User mockUser = budgetService.findAuthenticatedUser();

        List<BudgetStream> streams = new ArrayList<>();
        streams.add(new BudgetStream());

        ArrayList<BudgetReport> reports = new ArrayList<>();

        BudgetReport report = new BudgetReport();

        report.setBudgetReportName("ReportName");
        report.setBudgetReportDescription("ReportDescription");
        report.setBudgetReportCreationDate(new Timestamp(System.currentTimeMillis()));
        report.setBudgetReportLastSavedDate(new Timestamp(System.currentTimeMillis()));
        report.setBudgetReportUser(mockUser);
        report.setReportBudgetStreams(streams);

        reports.add(report);
        when(budgetReportRepository.findAllByBudgetReportUser(mockUser)).thenReturn(Optional.of(reports));

        // act
        ResponseEntity<BudgetReportsResponse> response = budgetService.getBudgetReports();

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Reports retrieved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getBudgetReportData_idExists_shouldReturnSuccessResponse() {
        // arrange
        User mockUser = budgetService.findAuthenticatedUser();
        int reportId = 1;
        BudgetReport report = new BudgetReport();

        when(budgetReportRepository.findByBudgetReportIdAndBudgetReportUser(reportId, mockUser)).thenReturn(Optional.of(report));

        // act
        ResponseEntity<BudgetReportDataResponse> response = budgetService.getBudgetReportData(reportId);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getMessage()).isEqualTo("Report data retrieved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

    }

    @Test
    void getBudgetReportData_idDoesNotExist_shouldReturnErrorResponse() {

        // arrange
        User mockUser = budgetService.findAuthenticatedUser();
        int reportId = 1;
        when(budgetReportRepository.findByBudgetReportIdAndBudgetReportUser(reportId, mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<BudgetReportDataResponse> response = budgetService.getBudgetReportData(reportId);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getMessage()).isEqualTo("Report with specified id does not exist.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);

    }

    @Test
    void checkIfReportNameExists_reportExists_shouldReturnTrue() {
        // arrange
        User mockUser = budgetService.findAuthenticatedUser();
        String reportName = "ReportName";

        when(budgetReportRepository.existsByBudgetReportNameAndBudgetReportUser(reportName, mockUser)).thenReturn(true);

        // act
        boolean exists = budgetService.checkIfReportNameExists(reportName, mockUser);

        // assert
        assertThat(exists).isTrue();
    }

    @Test
    void checkIfReportNameExists_reportDoesNotExist_shouldReturnFalse() {
        // arrange
        User mockUser = budgetService.findAuthenticatedUser();
        String reportName = "ReportName";

        when(budgetReportRepository.existsByBudgetReportNameAndBudgetReportUser(reportName, mockUser)).thenReturn(false);

        // act
        boolean exists = budgetService.checkIfReportNameExists(reportName, mockUser);

        // assert
        assertThat(exists).isFalse();
    }
}

