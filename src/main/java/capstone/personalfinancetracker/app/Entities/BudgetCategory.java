package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "budget_categories")
public class BudgetCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "budget_category_id")
    private int budgetCategoryId;

    @Column(name = "budget_category")
    private String budgetCategory;

    public BudgetCategory(int budgetCategoryId, String budgetCategory) {
        this.budgetCategoryId = budgetCategoryId;
        this.budgetCategory = budgetCategory;
    }

    public BudgetCategory() {

    }

    public int getBudgetCategoryId() {
        return budgetCategoryId;
    }

    public void setBudgetCategoryId(int budgetCategoryId) {
        this.budgetCategoryId = budgetCategoryId;
    }

    public String getBudgetCategory() {
        return budgetCategory;
    }

    public void setBudgetCategory(String budgetCategory) {
        this.budgetCategory = budgetCategory;
    }
}

