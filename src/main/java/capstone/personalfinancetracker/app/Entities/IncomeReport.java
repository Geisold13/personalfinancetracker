package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;

/**
 * IncomeReport is a Java Entity Class which is tied to a table in the application database
 * IncomeReport Entity is tied to the 'income_reports' table
 */
@Entity
@Table(name = "income_reports")
public class IncomeReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "income_report_id")
    private int incomeReportId;

    @Column(name = "income_report_name")
    private String incomeReportName;

    @Column(name = "income_report_creation_date")
    private Timestamp incomeReportCreationDate;

    @Column(name = "income_report_last_saved_date")
    private Timestamp incomeReportLastSavedDate;

    @Column(name = "income_report_description")
    private String incomeReportDescription;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false) // foreign key
    private User incomeReportUser;

    @OneToMany(mappedBy = "incomeReport")
    private List<IncomeStream> reportIncomeStreams;

    // all args constructor
    public IncomeReport(int incomeReportId, String incomeReportName, Timestamp incomeReportCreationDate, Timestamp incomeReportLastSavedDate, String incomeReportDescription, User incomeReportUser, List<IncomeStream> reportIncomeStreams) {
        this.incomeReportId = incomeReportId;
        this.incomeReportName = incomeReportName;
        this.incomeReportCreationDate = incomeReportCreationDate;
        this.incomeReportLastSavedDate = incomeReportLastSavedDate;
        this.incomeReportDescription = incomeReportDescription;
        this.incomeReportUser = incomeReportUser;
        this.reportIncomeStreams = reportIncomeStreams;
    }

    // no args constructor
    public IncomeReport() {

    }

    // GETTERS AND SETTERS BELOW
    public int getIncomeReportId() {
        return incomeReportId;
    }

    public void setIncomeReportId(int incomeReportId) {
        this.incomeReportId = incomeReportId;
    }

    public String getIncomeReportName() {
        return incomeReportName;
    }

    public void setIncomeReportName(String incomeReportName) {
        this.incomeReportName = incomeReportName;
    }

    public Timestamp getIncomeReportCreationDate() {
        return incomeReportCreationDate;
    }

    public void setIncomeReportCreationDate(Timestamp incomeReportCreationDate) {
        this.incomeReportCreationDate = incomeReportCreationDate;
    }

    public Timestamp getIncomeReportLastSavedDate() {
        return incomeReportLastSavedDate;
    }

    public void setIncomeReportLastSavedDate(Timestamp incomeReportLastSavedDate) {
        this.incomeReportLastSavedDate = incomeReportLastSavedDate;
    }

    public String getIncomeReportDescription() {
        return incomeReportDescription;
    }

    public void setIncomeReportDescription(String incomeReportDescription) {
        this.incomeReportDescription = incomeReportDescription;
    }

    public User getIncomeReportUser() {
        return incomeReportUser;
    }

    public void setIncomeReportUser(User incomeReportUser) {
        this.incomeReportUser = incomeReportUser;
    }

    public List<IncomeStream> getReportIncomeStreams() {
        return reportIncomeStreams;
    }

    public void setReportIncomeStreams(List<IncomeStream> reportIncomeStreams) {
        this.reportIncomeStreams = reportIncomeStreams;
    }

    @Override
    public String toString() {
        return "IncomeReport{" +
                "incomeReportId=" + incomeReportId +
                ", incomeReportName='" + incomeReportName + '\'' +
                ", incomeReportCreationDate=" + incomeReportCreationDate +
                ", incomeReportLastSavedDate=" + incomeReportLastSavedDate +
                ", incomeReportDescription='" + incomeReportDescription + '\'' +
                ", incomeReportUser=" + incomeReportUser +
                ", reportIncomeStreams=" + reportIncomeStreams +
                '}';
    }
}
