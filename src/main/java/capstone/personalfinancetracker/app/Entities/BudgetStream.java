package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

/**
 * This BudgetStreams Entity Class represents the budget_streams table in the database
 * Each instance of the BudgetStream represents a row in the budget_streams table.
 */
@Entity
@Table(name = "budget_streams")
public class BudgetStream {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "budget_stream_id")
    private int budgetStreamId;

    @Column(name = "budget_stream_name")
    private String budgetStreamName;

    @Column(name = "budget_stream_amount")
    private Double budgetStreamAmount;

    @Column(name = "budget_stream_category")
    private String budgetStreamCategory;

    @Column(name = "budget_stream_description")
    private String budgetStreamDescription;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User budgetStreamUser;

    @ManyToOne
    @JoinColumn(name = "budget_report_id", referencedColumnName = "budget_report_id", nullable = false)
    private BudgetReport budgetReport;


    public BudgetStream(int budgetStreamId, String budgetStreamName, Double budgetStreamAmount, String budgetStreamCategory, String budgetStreamDescription, User budgetStreamUser, BudgetReport budgetReport) {
        this.budgetStreamId = budgetStreamId;
        this.budgetStreamName = budgetStreamName;
        this.budgetStreamAmount = budgetStreamAmount;
        this.budgetStreamCategory = budgetStreamCategory;
        this.budgetStreamDescription = budgetStreamDescription;
        this.budgetStreamUser = budgetStreamUser;
        this.budgetReport = budgetReport;
    }

    public BudgetStream() {

    }

    public int getBudgetStreamId() {
        return budgetStreamId;
    }

    public void setBudgetStreamId(int budgetStreamId) {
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

    public String getBudgetStreamCategory() {
        return budgetStreamCategory;
    }

    public void setBudgetStreamCategory(String budgetStreamCategory) {
        this.budgetStreamCategory = budgetStreamCategory;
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
}
