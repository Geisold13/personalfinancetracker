package capstone.personalfinancetracker.app.DTO;

/**
 * This ExpenseReportDTO DTO Class is responsible for transporting Expense Report data
 * between layers and processes.
 */
public class ExpenseReportDTO {

    // private fields declared that will store expense report data
    private int expenseReportId;
    private String expenseReportName;
    private String expenseReportDate;
    private String expenseReportLastSaved;
    private String expenseReportDescription;

    // all args constructor
    public ExpenseReportDTO(int expenseReportId, String expenseReportName, String expenseReportDate, String expenseReportLastSaved, String expenseReportDescription) {
        this.expenseReportId = expenseReportId;
        this.expenseReportName = expenseReportName;
        this.expenseReportDate = expenseReportDate;
        this.expenseReportLastSaved = expenseReportLastSaved;
        this.expenseReportDescription = expenseReportDescription;
    }

    // no args constructor
    public ExpenseReportDTO() {

    }

// GETTERS AND SETTERS BELOW

    public int getExpenseReportId() {
        return expenseReportId;
    }

    public void setExpenseReportId(int expenseReportId) {
        this.expenseReportId = expenseReportId;
    }

    public String getExpenseReportName() {
        return expenseReportName;
    }

    public void setExpenseReportName(String expenseReportName) {
        this.expenseReportName = expenseReportName;
    }

    public String getExpenseReportDate() {
        return expenseReportDate;
    }

    public void setExpenseReportDate(String expenseReportDate) {
        this.expenseReportDate = expenseReportDate;
    }

    public String getExpenseReportLastSaved() {
        return expenseReportLastSaved;
    }

    public void setExpenseReportLastSaved(String expenseReportLastSaved) {
        this.expenseReportLastSaved = expenseReportLastSaved;
    }

    public String getExpenseReportDescription() {
        return expenseReportDescription;
    }

    public void setExpenseReportDescription(String expenseReportDescription) {
        this.expenseReportDescription = expenseReportDescription;
    }

}
