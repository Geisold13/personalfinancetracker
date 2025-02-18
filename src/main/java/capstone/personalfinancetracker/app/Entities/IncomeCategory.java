package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "income_categories")
public class IncomeCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "income_category_id")
    private Long incomeCategoryId;

    @Column(name = "income_category_name")
    private String incomeCategoryName;

    @OneToMany(mappedBy = "incomeCategory")
    private List<IncomeStream> categoryIncomeStreams;


    public IncomeCategory(Long incomeCategoryId, String incomeCategoryName, List<IncomeStream> categoryIncomeStreams) {
        this.incomeCategoryId = incomeCategoryId;
        this.incomeCategoryName = incomeCategoryName;
        this.categoryIncomeStreams = categoryIncomeStreams;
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

    public List<IncomeStream> getCategoryIncomeStreams() {
        return categoryIncomeStreams;
    }

    public void setCategoryIncomeStreams(List<IncomeStream> categoryIncomeStreams) {
        this.categoryIncomeStreams = categoryIncomeStreams;
    }
}
