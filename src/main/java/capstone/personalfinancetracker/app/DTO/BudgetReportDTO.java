package capstone.personalfinancetracker.app.DTO;

/**
 * This BudgetReportDTO DTO Class is responsible for transporting Budget Report data
 * between layers and processes.
 */
public class BudgetReportDTO {

    // private fields declared that will store budget report data
    private int budgetReportId;
    private String budgetReportName;
    private String budgetReportDate;
    private String budgetReportLastSaved;
    private String budgetReportDescription;

    // all args constructor
    public BudgetReportDTO(int budgetReportId, String budgetReportName, String budgetReportDate, String budgetReportLastSaved, String budgetReportDescription) {
        this.budgetReportId = budgetReportId;
        this.budgetReportName = budgetReportName;
        this.budgetReportDate = budgetReportDate;
        this.budgetReportLastSaved = budgetReportLastSaved;
        this.budgetReportDescription = budgetReportDescription;
    }

    // no args constructor
    public BudgetReportDTO() {

    }

// GETTERS AND SETTERS BELOW

    public int getBudgetReportId() {
        return budgetReportId;
    }

    public void setBudgetReportId(int budgetReportId) {
        this.budgetReportId = budgetReportId;
    }

    public String getBudgetReportName() {
        return budgetReportName;
    }

    public void setBudgetReportName(String budgetReportName) {
        this.budgetReportName = budgetReportName;
    }

    public String getBudgetReportDate() {
        return budgetReportDate;
    }

    public void setBudgetReportDate(String budgetReportDate) {
        this.budgetReportDate = budgetReportDate;
    }

    public String getBudgetReportLastSaved() {
        return budgetReportLastSaved;
    }

    public void setBudgetReportLastSaved(String budgetReportLastSaved) {
        this.budgetReportLastSaved = budgetReportLastSaved;
    }

    public String getBudgetReportDescription() {
        return budgetReportDescription;
    }

    public void setBudgetReportDescription(String budgetReportDescription) {
        this.budgetReportDescription = budgetReportDescription;
    }

}

