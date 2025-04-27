package capstone.personalfinancetracker.app.DTO;

/**
 * This BudgetStreamDTO DTO Class is responsible for transporting Budget Stream data
 * between layers and processes.
 */
public class BudgetStreamDTO {
    // private fields declared that will store budget stream data
    private int budgetStreamId;
    private String budgetStreamName;
    private double budgetStreamAmount;
    private String budgetStreamCategory;
    private String budgetStreamDescription;

    // all arg constructor
    public BudgetStreamDTO(int budgetStreamId, String budgetStreamName, double budgetStreamAmount, String budgetStreamCategory, String budgetStreamDescription) {
        this.budgetStreamId = budgetStreamId;
        this.budgetStreamName = budgetStreamName;
        this.budgetStreamAmount = budgetStreamAmount;
        this.budgetStreamCategory = budgetStreamCategory;
        this.budgetStreamDescription = budgetStreamDescription;
    }

    // no arg constructor
    public BudgetStreamDTO() {
    }

// GETTERS AND SETTERS BELOW

    public int getBudgetStreamId() {
        return budgetStreamId;
    }

    public void setBudgetStreamId(int budgetStreamId) {
        this.budgetStreamId = budgetStreamId;
    }

    public String getBudgetStreamName() {
        return budgetStreamName;
    }

    public void setBudgetStreamName(String budgetStreamName) {
        this.budgetStreamName = budgetStreamName;
    }

    public double getBudgetStreamAmount() {
        return budgetStreamAmount;
    }

    public void setBudgetStreamAmount(double budgetStreamAmount) {
        this.budgetStreamAmount = budgetStreamAmount;
    }

    public String getBudgetStreamCategory() {
        return budgetStreamCategory;
    }

    public void setBudgetStreamCategory(String budgetStreamCategory) {
        this.budgetStreamCategory = budgetStreamCategory;
    }

    public String getBudgetStreamDescription() {
        return budgetStreamDescription;
    }

    public void setBudgetStreamDescription(String budgetStreamDescription) {
        this.budgetStreamDescription = budgetStreamDescription;
    }

}

