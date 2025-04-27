package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;

/**
 * This BudgetReport Entity Class represents the budget_reports table in the database
 * Each instance of the BudgetReport represents a row in the budget_reports table.
 */
@Entity
@Table(name = "budget_reports")
public class BudgetReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "budget_report_id")
    private int budgetReportId;

    @Column(name = "budget_report_name")
    private String budgetReportName;

    @Column(name = "budget_report_creation_date")
    private Timestamp budgetReportCreationDate;

    @Column(name = "budget_report_last_saved_date")
    private Timestamp budgetReportLastSavedDate;

    @Column(name = "budget_report_description")
    private String budgetReportDescription;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User budgetReportUser;

    @OneToMany(mappedBy = "budgetReport")
    private List<BudgetStream> reportBudgetStreams;

    public BudgetReport(int budgetReportId, String budgetReportName, Timestamp budgetReportCreationDate, Timestamp budgetReportLastSavedDate, String budgetReportDescription, User budgetReportUser, List<BudgetStream> reportBudgetStreams) {
        this.budgetReportId = budgetReportId;
        this.budgetReportName = budgetReportName;
        this.budgetReportCreationDate = budgetReportCreationDate;
        this.budgetReportLastSavedDate = budgetReportLastSavedDate;
        this.budgetReportDescription = budgetReportDescription;
        this.budgetReportUser = budgetReportUser;
        this.reportBudgetStreams = reportBudgetStreams;
    }

    public BudgetReport() {

    }

    public int getBudgetReportId() {
        return budgetReportId;
    }

    public void setBudgetReportId(int budgetReportId) {
        this.budgetReportId = budgetReportId;
    }

    public String getBudgetReportName() {
        return budgetReportName;
    }

    public void setBudgetReportName(String budgetReportName) {
        this.budgetReportName = budgetReportName;
    }

    public Timestamp getBudgetReportCreationDate() {
        return budgetReportCreationDate;
    }

    public void setBudgetReportCreationDate(Timestamp budgetReportCreationDate) {
        this.budgetReportCreationDate = budgetReportCreationDate;
    }

    public User getBudgetReportUser() {
        return budgetReportUser;
    }

    public void setBudgetReportUser(User budgetReportUser) {
        this.budgetReportUser = budgetReportUser;
    }

    public List<BudgetStream> getReportBudgetStreams() {
        return reportBudgetStreams;
    }

    public void setReportBudgetStreams(List<BudgetStream> reportBudgetStreams) {
        this.reportBudgetStreams = reportBudgetStreams;
    }

    public Timestamp getBudgetReportLastSavedDate() {
        return budgetReportLastSavedDate;
    }

    public void setBudgetReportLastSavedDate(Timestamp budgetReportLastSavedDate) {
        this.budgetReportLastSavedDate = budgetReportLastSavedDate;
    }

    public String getBudgetReportDescription() {
        return budgetReportDescription;
    }

    public void setBudgetReportDescription(String budgetReportDescription) {
        this.budgetReportDescription = budgetReportDescription;
    }
}
