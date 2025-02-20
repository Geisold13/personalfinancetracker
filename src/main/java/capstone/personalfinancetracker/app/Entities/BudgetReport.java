package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "budget_reports")
public class BudgetReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "budget_report_id")
    private Long budgetReportId;

    @Column(name = "budget_report_name")
    private String budgetReportName;

    @Column(name = "budget_report_creation_date")
    private Timestamp budgetReportCreationDate;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User budgetReportUser;

    @OneToMany(mappedBy = "budgetReport")
    private List<BudgetStream> reportBudgetStreams;

    public BudgetReport(Long budgetReportId, String budgetReportName, Timestamp budgetReportCreationDate, User budgetReportUser, List<BudgetStream> reportBudgetStreams) {
        this.budgetReportId = budgetReportId;
        this.budgetReportName = budgetReportName;
        this.budgetReportCreationDate = budgetReportCreationDate;
        this.budgetReportUser = budgetReportUser;
        this.reportBudgetStreams = reportBudgetStreams;
    }

    public BudgetReport() {

    }

    public Long getBudgetReportId() {
        return budgetReportId;
    }

    public void setBudgetReportId(Long budgetReportId) {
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
}
