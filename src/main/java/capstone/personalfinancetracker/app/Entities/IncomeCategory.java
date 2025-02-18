package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "income_categories")
public class IncomeCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "income_category_id")
    private Long incomeCategoryId;

    @Column(name = "income_category_name")
    private String incomeCategoryName;

    public IncomeCategory(Long incomeCategoryId, String incomeCategoryName) {
        this.incomeCategoryId = incomeCategoryId;
        this.incomeCategoryName = incomeCategoryName;
    }

    public IncomeCategory() {

    }

    public Long getIncomeCategoryId() {
        return incomeCategoryId;
    }

    public void setIncomeCategoryId(Long incomeCategoryId) {
        this.incomeCategoryId = incomeCategoryId;
    }

    public String getIncomeCategoryName() {
        return incomeCategoryName;
    }

    public void setIncomeCategoryName(String incomeCategoryName) {
        this.incomeCategoryName = incomeCategoryName;
    }
}
