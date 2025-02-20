package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@Entity
@Table(name = "income_streams")
public class IncomeStream {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "income_stream_id")
    private Long incomeStreamId;

    @Column(name = "income_stream_name")
    private String incomeStreamName;

    @Column(name = "income_stream_amount")
    private Double incomeStreamAmount;

    @Column(name = "income_stream_description")
    private String incomeStreamDescription;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false) // foreign key
    private User incomeStreamUser;

    @ManyToOne
    @JoinColumn(name = "income_report_id", referencedColumnName = "income_report_id", nullable = false) // foreign key
    private IncomeReport incomeReport;

    @ManyToOne
    @JoinColumn(name = "income_category_id", referencedColumnName = "income_category_id", nullable = false) // foreign key
    private IncomeCategory incomeCategory;

    public IncomeStream(Long incomeStreamId, String incomeStreamName, Double incomeStreamAmount, String incomeStreamDescription, User incomeStreamUser, IncomeReport incomeReport, IncomeCategory incomeCategory) {
        this.incomeStreamId = incomeStreamId;
        this.incomeStreamName = incomeStreamName;
        this.incomeStreamAmount = incomeStreamAmount;
        this.incomeStreamDescription = incomeStreamDescription;
        this.incomeStreamUser = incomeStreamUser;
        this.incomeReport = incomeReport;
        this.incomeCategory = incomeCategory;
    }

    public IncomeStream() {

    }

    public Long getIncomeStreamId() {
        return incomeStreamId;
    }

    public void setIncomeStreamId(Long incomeStreamId) {
        this.incomeStreamId = incomeStreamId;
    }

    public String getIncomeStreamName() {
        return incomeStreamName;
    }

    public void setIncomeStreamName(String incomeStreamName) {
        this.incomeStreamName = incomeStreamName;
    }

    public Double getIncomeStreamAmount() {
        return incomeStreamAmount;
    }

    public void setIncomeStreamAmount(Double incomeStreamAmount) {
        this.incomeStreamAmount = incomeStreamAmount;
    }

    public String getIncomeStreamDescription() {
        return incomeStreamDescription;
    }

    public void setIncomeStreamDescription(String incomeStreamDescription) {
        this.incomeStreamDescription = incomeStreamDescription;
    }

    public User getIncomeStreamUser() {
        return incomeStreamUser;
    }

    public void setIncomeStreamUser(User incomeStreamUser) {
        this.incomeStreamUser = incomeStreamUser;
    }

    public IncomeReport getIncomeReport() {
        return incomeReport;
    }

    public void setIncomeReport(IncomeReport incomeReport) {
        this.incomeReport = incomeReport;
    }

    public IncomeCategory getIncomeCategory() {
        return incomeCategory;
    }

    public void setIncomeCategory(IncomeCategory incomeCategory) {
        this.incomeCategory = incomeCategory;
    }
}
