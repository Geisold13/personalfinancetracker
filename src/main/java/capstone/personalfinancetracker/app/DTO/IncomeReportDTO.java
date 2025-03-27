package capstone.personalfinancetracker.app.DTO;

/**
 * IncomeReportDTO is a Data Transfer Object class responsible for transporting
 * IncomeReport data between data layers in the Spring Boot backend and to the client.
 */
public class IncomeReportDTO {

    // private fields declared that will store income report data
    private int incomeReportId;
    private String incomeReportName;
    private String incomeReportDate;
    private String incomeReportLastSaved;
    private String incomeReportDescription;

    // all args constructor
    public IncomeReportDTO(int incomeReportId, String incomeReportName, String incomeReportDate, String incomeReportLastSaved, String incomeReportDescription) {
        this.incomeReportId = incomeReportId;
        this.incomeReportName = incomeReportName;
        this.incomeReportDate = incomeReportDate;
        this.incomeReportLastSaved = incomeReportLastSaved;
        this.incomeReportDescription = incomeReportDescription;
    }

    // no args constructor
    public IncomeReportDTO() {

    }

    // GETTERS AND SETTERS BELOW

    public int getIncomeReportId() {
        return incomeReportId;
    }

    public void setIncomeReportId(int incomeReportId) {
        this.incomeReportId = incomeReportId;
    }

    public String getIncomeReportName() {
        return incomeReportName;
    }

    public void setIncomeReportName(String incomeReportName) {
        this.incomeReportName = incomeReportName;
    }

    public String getIncomeReportDate() {
        return incomeReportDate;
    }

    public void setIncomeReportDate(String incomeReportDate) {
        this.incomeReportDate = incomeReportDate;
    }

    public String getIncomeReportLastSaved() {
        return incomeReportLastSaved;
    }

    public void setIncomeReportLastSaved(String incomeReportLastSaved) {
        this.incomeReportLastSaved = incomeReportLastSaved;
    }

    public String getIncomeReportDescription() {
        return incomeReportDescription;
    }

    public void setIncomeReportDescription(String incomeReportDescription) {
        this.incomeReportDescription = incomeReportDescription;
    }
}
