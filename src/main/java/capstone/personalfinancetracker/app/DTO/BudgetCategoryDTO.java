package capstone.personalfinancetracker.app.DTO;

public class BudgetCategoryDTO {

    private String budgetCategoryName;

    public BudgetCategoryDTO(String budgetCategoryName) {
        this.budgetCategoryName = budgetCategoryName;
    }

    public BudgetCategoryDTO() {

    }

    public String getBudgetCategoryName() {
        return budgetCategoryName;
    }

    public void setBudgetCategoryName(String budgetCategoryName) {
        this.budgetCategoryName = budgetCategoryName;
    }
}
