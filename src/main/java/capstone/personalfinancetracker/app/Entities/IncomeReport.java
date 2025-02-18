package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "income_reports")
public class IncomeReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "income_report_id")
    private Long incomeReportId;

    @Column(name = "income_report_name")
    private String incomeReportName;

    @Column(name = "income_report_creation_date")
    private String incomeReportCreationDate;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false) // foreign key
    private User user;

    @OneToMany(mappedBy = "incomeReport")
    private List<IncomeStream> reportIncomeStreams;

    public IncomeReport(Long incomeReportId, String incomeReportName, String incomeReportCreationDate, User user, List<IncomeStream> reportIncomeStreams) {
        this.incomeReportId = incomeReportId;
        this.incomeReportName = incomeReportName;
        this.incomeReportCreationDate = incomeReportCreationDate;
        this.user = user;
        this.reportIncomeStreams = reportIncomeStreams;
    }

    public IncomeReport() {

    }

    public Long getIncomeReportId() {
        return incomeReportId;
    }

    public void setIncomeReportId(Long incomeReportId) {
        this.incomeReportId = incomeReportId;
    }

    public String getIncomeReportName() {
        return incomeReportName;
    }

    public void setIncomeReportName(String incomeReportName) {
        this.incomeReportName = incomeReportName;
    }

    public String getIncomeReportCreationDate() {
        return incomeReportCreationDate;
    }

    public void setIncomeReportCreationDate(String incomeReportCreationDate) {
        this.incomeReportCreationDate = incomeReportCreationDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<IncomeStream> getReportIncomeStreams() {
        return reportIncomeStreams;
    }

    public void setReportIncomeStreams(List<IncomeStream> reportIncomeStreams) {
        this.reportIncomeStreams = reportIncomeStreams;
    }
}
