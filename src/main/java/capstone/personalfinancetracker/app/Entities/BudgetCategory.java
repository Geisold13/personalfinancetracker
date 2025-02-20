package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "budget_categories")
public class BudgetCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "budget_category_id")
    private Long budgetCategoryId;

    @Column(name = "budget_category_name")
    private String budgetCategoryName;

    @OneToMany(mappedBy = "budgetCategory")
    private List<BudgetStream> categoryBudgetStreams;

    public BudgetCategory(Long budgetCategoryId, String budgetCategoryName, List<BudgetStream> categoryBudgetStreams) {
        this.budgetCategoryId = budgetCategoryId;
        this.budgetCategoryName = budgetCategoryName;
        this.categoryBudgetStreams = categoryBudgetStreams;
    }

    public BudgetCategory() {

    }

    public Long getBudgetCategoryId() {
        return budgetCategoryId;
    }

    public void setBudgetCategoryId(Long budgetCategoryId) {
        this.budgetCategoryId = budgetCategoryId;
    }

    public String getBudgetCategoryName() {
        return budgetCategoryName;
    }

    public void setBudgetCategoryName(String budgetCategoryName) {
        this.budgetCategoryName = budgetCategoryName;
    }

    public List<BudgetStream> getCategoryBudgetStreams() {
        return categoryBudgetStreams;
    }

    public void setCategoryBudgetStreams(List<BudgetStream> categoryBudgetStreams) {
        this.categoryBudgetStreams = categoryBudgetStreams;
    }
}
