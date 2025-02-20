package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "expense_reports")
public class ExpenseReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_report_id")
    private Long expenseReportId;

    @Column(name = "expense_report_name")
    private String expenseReportName;

    @Column(name = "expense_report_creation_date")
    private Timestamp expenseReportCreationDate;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User expenseReportUser;

    @OneToMany(mappedBy = "expenseReport")
    private List<ExpenseStream> reportExpenseStreams;

    public ExpenseReport(Long expenseReportId, String expenseReportName, Timestamp expenseReportCreationDate, User expenseReportUser, List<ExpenseStream> reportExpenseStreams) {
        this.expenseReportId = expenseReportId;
        this.expenseReportName = expenseReportName;
        this.expenseReportCreationDate = expenseReportCreationDate;
        this.expenseReportUser = expenseReportUser;
        this.reportExpenseStreams = reportExpenseStreams;
    }

    public ExpenseReport() {

    }

    public Long getExpenseReportId() {
        return expenseReportId;
    }

    public void setExpenseReportId(Long expenseReportId) {
        this.expenseReportId = expenseReportId;
    }

    public String getExpenseReportName() {
        return expenseReportName;
    }

    public void setExpenseReportName(String expenseReportName) {
        this.expenseReportName = expenseReportName;
    }

    public Timestamp getExpenseReportCreationDate() {
        return expenseReportCreationDate;
    }

    public void setExpenseReportCreationDate(Timestamp expenseReportCreationDate) {
        this.expenseReportCreationDate = expenseReportCreationDate;
    }

    public User getExpenseReportUser() {
        return expenseReportUser;
    }

    public void setExpenseReportUser(User expenseReportUser) {
        this.expenseReportUser = expenseReportUser;
    }

    public List<ExpenseStream> getReportExpenseStreams() {
        return reportExpenseStreams;
    }

    public void setReportExpenseStreams(List<ExpenseStream> reportExpenseStreams) {
        this.reportExpenseStreams = reportExpenseStreams;
    }
}
