package capstone.personalfinancetracker.app.Entities;


import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "expense_categories")
public class ExpenseCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_category_id")
    private Long expenseCategoryId;

    @Column(name = "expense_category_name")
    private String expenseCategoryName;

    @OneToMany(mappedBy = "expenseCategory")
    private List<IncomeStream> categoryIncomeStreams;

    public ExpenseCategory(Long expenseCategoryId, String expenseCategoryName, List<IncomeStream> categoryIncomeStreams) {
        this.expenseCategoryId = expenseCategoryId;
        this.expenseCategoryName = expenseCategoryName;
        this.categoryIncomeStreams = categoryIncomeStreams;
    }

    public ExpenseCategory() {

    }

    public Long getExpenseCategoryId() {
        return expenseCategoryId;
    }

    public void setExpenseCategoryId(Long expenseCategoryId) {
        this.expenseCategoryId = expenseCategoryId;
    }

    public String getExpenseCategoryName() {
        return expenseCategoryName;
    }

    public void setExpenseCategoryName(String expenseCategoryName) {
        this.expenseCategoryName = expenseCategoryName;
    }

    public List<IncomeStream> getCategoryIncomeStreams() {
        return categoryIncomeStreams;
    }

    public void setCategoryIncomeStreams(List<IncomeStream> categoryIncomeStreams) {
        this.categoryIncomeStreams = categoryIncomeStreams;
    }
}
