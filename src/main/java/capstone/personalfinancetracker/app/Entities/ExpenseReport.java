package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;

/**
 * This ExpenseReport Entity Class represents the expense_reports table in the database
 * Each instance of the ExpenseReport represents a row in the expense_reports table.
 */
@Entity
@Table(name = "expense_reports")
public class ExpenseReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_report_id")
    private int expenseReportId;

    @Column(name = "expense_report_name")
    private String expenseReportName;

    @Column(name = "expense_report_creation_date")
    private Timestamp expenseReportCreationDate;

    @Column(name = "expense_report_last_saved_date")
    private Timestamp expenseReportLastSavedDate;

    @Column(name = "expense_report_description")
    private String expenseReportDescription;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User expenseReportUser;

    @OneToMany(mappedBy = "expenseReport")
    private List<ExpenseStream> reportExpenseStreams;

    public ExpenseReport(int expenseReportId, String expenseReportName, Timestamp expenseReportCreationDate, Timestamp expenseReportLastSavedDate, String expenseReportDescription, User expenseReportUser, List<ExpenseStream> reportExpenseStreams) {
        this.expenseReportId = expenseReportId;
        this.expenseReportName = expenseReportName;
        this.expenseReportCreationDate = expenseReportCreationDate;
        this.expenseReportLastSavedDate = expenseReportLastSavedDate;
        this.expenseReportDescription = expenseReportDescription;
        this.expenseReportUser = expenseReportUser;
        this.reportExpenseStreams = reportExpenseStreams;
    }

    public ExpenseReport() {

    }

    public int getExpenseReportId() {
        return expenseReportId;
    }

    public void setExpenseReportId(int expenseReportId) {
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

    public Timestamp getExpenseReportLastSavedDate() {
        return expenseReportLastSavedDate;
    }

    public void setExpenseReportLastSavedDate(Timestamp expenseReportLastSavedDate) {
        this.expenseReportLastSavedDate = expenseReportLastSavedDate;
    }

    public String getExpenseReportDescription() {
        return expenseReportDescription;
    }

    public void setExpenseReportDescription(String expenseReportDescription) {
        this.expenseReportDescription = expenseReportDescription;
    }

    @Override
    public String toString() {
        return "ExpenseReport{" +
                "expenseReportId=" + expenseReportId +
                ", expenseReportName='" + expenseReportName + '\'' +
                ", expenseReportCreationDate=" + expenseReportCreationDate +
                ", expenseReportLastSavedDate=" + expenseReportLastSavedDate +
                ", expenseReportDescription='" + expenseReportDescription + '\'' +
                ", expenseReportUser=" + expenseReportUser +
                ", reportExpenseStreams=" + reportExpenseStreams +
                '}';
    }
}
