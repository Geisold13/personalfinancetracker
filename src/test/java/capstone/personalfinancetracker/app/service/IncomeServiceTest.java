package capstone.personalfinancetracker.app.service;


import capstone.personalfinancetracker.app.DTO.IncomeStreamDTO;
import capstone.personalfinancetracker.app.Entities.IncomeReport;
import capstone.personalfinancetracker.app.Entities.IncomeStream;
import capstone.personalfinancetracker.app.Entities.Role;
import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.IncomeReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.GenericResponse;
import capstone.personalfinancetracker.app.Payload.Response.IncomeDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.IncomeReportDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.IncomeReportsResponse;
import capstone.personalfinancetracker.app.Repository.IncomeReportRepository;
import capstone.personalfinancetracker.app.Repository.IncomeStreamRepository;
import capstone.personalfinancetracker.app.Repository.UserRepository;
import capstone.personalfinancetracker.app.Service.IncomeService;
import capstone.personalfinancetracker.app.Service.IncomeServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.TestExecutionListeners;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.when;



@ExtendWith(MockitoExtension.class)
public class IncomeServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private IncomeReportRepository incomeReportRepository;

    @Mock
    private IncomeStreamRepository incomeStreamRepository;

    @InjectMocks
    private IncomeServiceImpl incomeService;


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
    void saveAsIncome_reportNameAlreadyExists_shouldReturnErrorResponse() {
        // arrange
        String reportName = "ReportNameThatExists";
        String reportDescription = "ReportDescription";
        ArrayList<IncomeStreamDTO> incomeStreams = new ArrayList<>();

        IncomeReportRequest request = new IncomeReportRequest(reportName, reportDescription, incomeStreams);
        User mockUser = incomeService.findAuthenticatedUser();
        when(incomeReportRepository.existsByIncomeReportNameAndIncomeReportUser(reportName, mockUser)).thenReturn(true);

        // act
        ResponseEntity<IncomeDataResponse> response = incomeService.saveAsIncome(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat((response.getBody()).getResponseMessage()).isEqualTo("Report already exists.");
        assertThat((response.getStatusCode())).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void saveAsIncome_reportNameDoesNotExistAndHasReportData_shouldReturnSuccessResponse() {
        // arrange
        String reportName = "ReportNameThatDoesNotExist";
        String reportDescription = "ReportDescription";
        ArrayList<IncomeStreamDTO> incomeStreams = new ArrayList<>();
        incomeStreams.add(new IncomeStreamDTO());

        IncomeReportRequest request = new IncomeReportRequest(reportName, reportDescription, incomeStreams);
        User mockUser = incomeService.findAuthenticatedUser();
        when(incomeReportRepository.existsByIncomeReportNameAndIncomeReportUser(reportName, mockUser)).thenReturn(false);

        // act
        ResponseEntity<IncomeDataResponse> response = incomeService.saveAsIncome(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report saved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void saveAsIncome_reportNameDoesNotExistAndIncomeReportDataIsEmpty_shouldReturnErrorResponse() {
        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<IncomeStreamDTO> incomeStreams = new ArrayList<>();

        IncomeReportRequest request = new IncomeReportRequest(reportName, reportDescription, incomeStreams);
        User mockUser = incomeService.findAuthenticatedUser();
        when(incomeReportRepository.existsByIncomeReportNameAndIncomeReportUser(reportName, mockUser)).thenReturn(false);

        // act
        ResponseEntity<IncomeDataResponse> response = incomeService.saveAsIncome(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report is empty. Needs a minimum of 1 entry to save as.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void saveIncome_reportDoesNotExist_shouldReturnErrorResponse() {
        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<IncomeStreamDTO> incomeStreams = new ArrayList<>();

        IncomeReportRequest request = new IncomeReportRequest(reportName, reportDescription, incomeStreams);
        User mockUser = incomeService.findAuthenticatedUser();
        when(incomeReportRepository.findByIncomeReportNameAndIncomeReportUser(reportName, mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<IncomeDataResponse> response = incomeService.saveIncome(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report not found.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);

    }

    @Test
    void saveIncome_reportExists_shouldReturnSuccessResponse() {
        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<IncomeStreamDTO> incomeStreams = new ArrayList<>();

        IncomeReportRequest request = new IncomeReportRequest(reportName, reportDescription, incomeStreams);
        User mockUser = incomeService.findAuthenticatedUser();
        when(incomeReportRepository.findByIncomeReportNameAndIncomeReportUser(reportName, mockUser)).thenReturn(Optional.of(new IncomeReport()));

        // act
        ResponseEntity<IncomeDataResponse> response = incomeService.saveIncome(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Report saved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

    }

    @Test
    void deleteIncome_reportDoesNotExist_shouldReturnErrorResponse() {

        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<IncomeStreamDTO> incomeStreams = new ArrayList<>();

        IncomeReportRequest request = new IncomeReportRequest(reportName, reportDescription, incomeStreams);
        User mockUser = incomeService.findAuthenticatedUser();
        when(incomeReportRepository.findByIncomeReportNameAndIncomeReportUser(reportName, mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<GenericResponse> response = incomeService.deleteIncome(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponse()).isEqualTo("Report not found.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @Test
    void deleteIncome_reportExists_shouldReturnSuccessResponse() {

        // arrange
        String reportName = "ReportName";
        String reportDescription = "ReportDescription";
        ArrayList<IncomeStreamDTO> incomeStreams = new ArrayList<>();

        IncomeReportRequest request = new IncomeReportRequest(reportName, reportDescription, incomeStreams);
        User mockUser = incomeService.findAuthenticatedUser();
        when(incomeReportRepository.findByIncomeReportNameAndIncomeReportUser(reportName, mockUser)).thenReturn(Optional.of(new IncomeReport()));

        // act
        ResponseEntity<GenericResponse> response = incomeService.deleteIncome(request);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponse()).isEqualTo("Report deleted successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getIncomeReports_NoReportsFound_shouldReturnSuccessResponse() {

        // arrange
        User mockUser = incomeService.findAuthenticatedUser();
        when(incomeReportRepository.findAllByIncomeReportUser(mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<IncomeReportsResponse> response = incomeService.getIncomeReports();

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("No income reports found.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getIncomeReports_ReportsFound_shouldReturnSuccessResponse() {

        // arrange
        User mockUser = incomeService.findAuthenticatedUser();

        List<IncomeStream> streams = new ArrayList<>();
        streams.add(new IncomeStream());

        ArrayList<IncomeReport> reports = new ArrayList<>();

        IncomeReport report = new IncomeReport();

        report.setIncomeReportName("ReportName");
        report.setIncomeReportDescription("ReportDescription");
        report.setIncomeReportCreationDate(new Timestamp(System.currentTimeMillis()));
        report.setIncomeReportLastSavedDate(new Timestamp(System.currentTimeMillis()));
        report.setIncomeReportUser(mockUser);
        report.setReportIncomeStreams(streams);

        reports.add(report);
        when(incomeReportRepository.findAllByIncomeReportUser(mockUser)).thenReturn(Optional.of(reports));

        // act
        ResponseEntity<IncomeReportsResponse> response = incomeService.getIncomeReports();

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getResponseMessage()).isEqualTo("Reports retrieved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @Test
    void getIncomeReportData_idExists_shouldReturnSuccessResponse() {
        // arrange
        User mockUser = incomeService.findAuthenticatedUser();
        int reportId = 1;
        IncomeReport report = new IncomeReport();

        when(incomeReportRepository.findByIncomeReportIdAndIncomeReportUser(reportId, mockUser)).thenReturn(Optional.of(report));

        // act
        ResponseEntity<IncomeReportDataResponse> response = incomeService.getIncomeReportData(reportId);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getMessage()).isEqualTo("Report data retrieved successfully.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

    }

    @Test
    void getIncomeReportData_idDoesNotExist_shouldReturnErrorResponse() {

        // arrange
        User mockUser = incomeService.findAuthenticatedUser();
        int reportId = 1;
        when(incomeReportRepository.findByIncomeReportIdAndIncomeReportUser(reportId, mockUser)).thenReturn(Optional.empty());

        // act
        ResponseEntity<IncomeReportDataResponse> response = incomeService.getIncomeReportData(reportId);

        // assert
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getMessage()).isEqualTo("Report with specified id does not exist.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);

    }

    @Test
    void checkIfReportNameExists_reportExists_shouldReturnTrue() {
        // arrange
        User mockUser = incomeService.findAuthenticatedUser();
        String reportName = "ReportName";

        when(incomeReportRepository.existsByIncomeReportNameAndIncomeReportUser(reportName, mockUser)).thenReturn(true);

        // act
        boolean exists = incomeService.checkIfReportNameExists(reportName, mockUser);

        // assert
        assertThat(exists).isTrue();
    }

    @Test
    void checkIfReportNameExists_reportDoesNotExist_shouldReturnFalse() {
        // arrange
        User mockUser = incomeService.findAuthenticatedUser();
        String reportName = "ReportName";

        when(incomeReportRepository.existsByIncomeReportNameAndIncomeReportUser(reportName, mockUser)).thenReturn(false);

        // act
        boolean exists = incomeService.checkIfReportNameExists(reportName, mockUser);

        // assert
        assertThat(exists).isFalse();
    }
}
