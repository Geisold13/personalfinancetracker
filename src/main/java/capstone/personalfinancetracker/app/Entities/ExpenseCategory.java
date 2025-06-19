package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "expense_categories")
public class ExpenseCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_category_id")
    private int expenseCategoryId;

    @Column(name = "expense_category")
    private String expenseCategory;

    public ExpenseCategory(int expenseCategoryId, String expenseCategory) {
        this.expenseCategoryId = expenseCategoryId;
        this.expenseCategory = expenseCategory;
    }

    public ExpenseCategory() {

    }

    public int getExpenseCategoryId() {
        return expenseCategoryId;
    }

    public void setExpenseCategoryId(int expenseCategoryId) {
        this.expenseCategoryId = expenseCategoryId;
    }

    public String getExpenseCategory() {
        return expenseCategory;
    }

    public void setExpenseCategory(String expenseCategory) {
        this.expenseCategory = expenseCategory;
    }
}

