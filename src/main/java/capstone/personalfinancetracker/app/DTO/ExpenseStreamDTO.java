package capstone.personalfinancetracker.app.DTO;

/**
 * This BudgetStreamDTO DTO Class is responsible for transporting Budget Stream data
 * between layers and processes.
 */
public class ExpenseStreamDTO {
    // private fields declared that will store expense stream data
    private int expenseStreamId;
    private String expenseStreamName;
    private double expenseStreamAmount;
    private String expenseStreamDate;
    private String expenseStreamCategory;
    private String expenseStreamDescription;

    // all arg constructor
    public ExpenseStreamDTO(int expenseStreamId, String expenseStreamName, double expenseStreamAmount, String expenseStreamDate, String expenseStreamCategory, String expenseStreamDescription) {
        this.expenseStreamId = expenseStreamId;
        this.expenseStreamName = expenseStreamName;
        this.expenseStreamAmount = expenseStreamAmount;
        this.expenseStreamDate = expenseStreamDate;
        this.expenseStreamCategory = expenseStreamCategory;
        this.expenseStreamDescription = expenseStreamDescription;
    }

    // no arg constructor
    public ExpenseStreamDTO() {
    }

// GETTERS AND SETTERS BELOW

    public int getExpenseStreamId() {
        return expenseStreamId;
    }

    public void setExpenseStreamId(int expenseStreamId) {
        this.expenseStreamId = expenseStreamId;
    }

    public String getExpenseStreamName() {
        return expenseStreamName;
    }

    public void setExpenseStreamName(String expenseStreamName) {
        this.expenseStreamName = expenseStreamName;
    }

    public double getExpenseStreamAmount() {
        return expenseStreamAmount;
    }

    public void setExpenseStreamAmount(double expenseStreamAmount) {
        this.expenseStreamAmount = expenseStreamAmount;
    }

    public String getExpenseStreamDate() {
        return expenseStreamDate;
    }

    public void setExpenseStreamDate(String expenseStreamDate) {
        this.expenseStreamDate = expenseStreamDate;
    }

    public String getExpenseStreamCategory() {
        return expenseStreamCategory;
    }

    public void setExpenseStreamCategory(String expenseStreamCategory) {
        this.expenseStreamCategory = expenseStreamCategory;
    }

    public String getExpenseStreamDescription() {
        return expenseStreamDescription;
    }

    public void setExpenseStreamDescription(String expenseStreamDescription) {
        this.expenseStreamDescription = expenseStreamDescription;
    }

}
