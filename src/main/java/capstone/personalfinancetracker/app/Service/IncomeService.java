package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.IncomeReportRequest;
import capstone.personalfinancetracker.app.Payload.Response.IncomeDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.IncomeReportDataResponse;
import capstone.personalfinancetracker.app.Payload.Response.IncomeReportsResponse;

import java.util.ArrayList;

public interface IncomeService {

    public IncomeDataResponse saveAsIncome(IncomeReportRequest request);

    public IncomeDataResponse saveIncome(IncomeReportRequest request);

    public IncomeReportsResponse getIncomeReports();

    public IncomeReportDataResponse getIncomeReportData(int id);

    public boolean checkIfReportNameExists(String reportName, User user);

    public User findAuthenticatedUser();

}
