package capstone.personalfinancetracker.app.Entities;


import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "expense_categories")
public class ExpenseCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_category_id")
    private int expenseCategoryId;

    @Column(name = "expense_category_name")
    private String expenseCategoryName;

    @OneToMany(mappedBy = "expenseCategory")
    private List<ExpenseStream> categoryExpenseStreams;

    public ExpenseCategory(int expenseCategoryId, String expenseCategoryName, List<ExpenseStream> categoryExpenseStreams) {
        this.expenseCategoryId = expenseCategoryId;
        this.expenseCategoryName = expenseCategoryName;
        this.categoryExpenseStreams = categoryExpenseStreams;
    }

    public ExpenseCategory() {

    }

    public int getExpenseCategoryId() {
        return expenseCategoryId;
    }

    public void setExpenseCategoryId(int expenseCategoryId) {
        this.expenseCategoryId = expenseCategoryId;
    }

    public String getExpenseCategoryName() {
        return expenseCategoryName;
    }

    public void setExpenseCategoryName(String expenseCategoryName) {
        this.expenseCategoryName = expenseCategoryName;
    }

    public List<ExpenseStream> getCategoryExpenseStreams() {
        return categoryExpenseStreams;
    }

    public void setCategoryExpenseStreams(List<ExpenseStream> categoryExpenseStreams) {
        this.categoryExpenseStreams = categoryExpenseStreams;
    }
}
