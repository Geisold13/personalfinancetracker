package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "budget_streams")
public class BudgetStream {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "budget_stream_id")
    private Long budgetStreamId;

    @Column(name = "budget_stream_name")
    private String budgetStreamName;

    @Column(name = "budget_stream_amount")
    private Double budgetStreamAmount;

    @Column(name = "budget_stream_description")
    private String budgetStreamDescription;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User budgetStreamUser;

    @ManyToOne
    @JoinColumn(name = "budget_report_id", referencedColumnName = "budget_report_id", nullable = false)
    private BudgetReport budgetReport;

    @ManyToOne
    @JoinColumn(name = "budget_category_id", referencedColumnName = "budget_category_id", nullable = false)
    private BudgetCategory budgetCategory;

    public BudgetStream(Long budgetStreamId, String budgetStreamName, Double budgetStreamAmount, String budgetStreamDescription, User budgetStreamUser, BudgetReport budgetReport, BudgetCategory budgetCategory) {
        this.budgetStreamId = budgetStreamId;
        this.budgetStreamName = budgetStreamName;
        this.budgetStreamAmount = budgetStreamAmount;
        this.budgetStreamDescription = budgetStreamDescription;
        this.budgetStreamUser = budgetStreamUser;
        this.budgetReport = budgetReport;
        this.budgetCategory = budgetCategory;
    }

    public BudgetStream() {

    }

    public Long getBudgetStreamId() {
        return budgetStreamId;
    }

    public void setBudgetStreamId(Long budgetStreamId) {
        this.budgetStreamId = budgetStreamId;
    }

    public String getBudgetStreamName() {
        return budgetStreamName;
    }

    public void setBudgetStreamName(String budgetStreamName) {
        this.budgetStreamName = budgetStreamName;
    }

    public Double getBudgetStreamAmount() {
        return budgetStreamAmount;
    }

    public void setBudgetStreamAmount(Double budgetStreamAmount) {
        this.budgetStreamAmount = budgetStreamAmount;
    }

    public String getBudgetStreamDescription() {
        return budgetStreamDescription;
    }

    public void setBudgetStreamDescription(String budgetStreamDescription) {
        this.budgetStreamDescription = budgetStreamDescription;
    }

    public User getBudgetStreamUser() {
        return budgetStreamUser;
    }

    public void setBudgetStreamUser(User budgetStreamUser) {
        this.budgetStreamUser = budgetStreamUser;
    }

    public BudgetReport getBudgetReport() {
        return budgetReport;
    }

    public void setBudgetReport(BudgetReport budgetReport) {
        this.budgetReport = budgetReport;
    }

    public BudgetCategory getBudgetCategory() {
        return budgetCategory;
    }

    public void setBudgetCategory(BudgetCategory budgetCategory) {
        this.budgetCategory = budgetCategory;
    }
}
