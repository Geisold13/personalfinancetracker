package capstone.personalfinancetracker.app.DTO;

public class ExpenseCategoryDTO {

    private String expenseCategoryName;

    public ExpenseCategoryDTO(String expenseCategoryName) {
        this.expenseCategoryName = expenseCategoryName;
    }

    public ExpenseCategoryDTO() {

    }

    public String getExpenseCategoryName() {
        return expenseCategoryName;
    }

    public void setExpenseCategoryName(String expenseCategoryName) {
        this.expenseCategoryName = expenseCategoryName;
    }
}

