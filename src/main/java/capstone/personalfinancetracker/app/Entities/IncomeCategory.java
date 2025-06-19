package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "income_categories")
public class IncomeCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "income_category_id")
    private int incomeCategoryId;

    @Column(name = "income_category")
    private String incomeCategory;

    public IncomeCategory(int incomeCategoryId, String incomeCategory) {
        this.incomeCategoryId = incomeCategoryId;
        this.incomeCategory = incomeCategory;
    }

    public IncomeCategory() {

    }

    public int getIncomeCategoryId() {
        return incomeCategoryId;
    }

    public void setIncomeCategoryId(int incomeCategoryId) {
        this.incomeCategoryId = incomeCategoryId;
    }

    public String getIncomeCategory() {
        return incomeCategory;
    }

    public void setIncomeCategory(String incomeCategory) {
        this.incomeCategory = incomeCategory;
    }
}
