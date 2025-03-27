package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

/**
 * IncomeStream is a Java Entity Class which is tied to a table in the application database
 * IncomeStream Entity is tied to the 'income_streams' table
 */
@Entity
@Table(name = "income_streams")
public class IncomeStream {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "income_stream_id")
    private int incomeStreamId;

    @Column(name = "income_stream_name")
    private String incomeStreamName;

    @Column(name = "income_stream_amount")
    private Double incomeStreamAmount;

    @Column(name = "income_stream_date")
    private String incomeStreamDate;

    @Column(name = "income_stream_category")
    private String incomeStreamCategory;

    @Column(name = "income_stream_description")
    private String incomeStreamDescription;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false) // foreign key
    private User incomeStreamUser;

    @ManyToOne
    @JoinColumn(name = "income_report_id", referencedColumnName = "income_report_id", nullable = false) // foreign key
    private IncomeReport incomeReport;

    // all args constructor
    public IncomeStream(int incomeStreamId, String incomeStreamName, Double incomeStreamAmount, String incomeStreamDate, String incomeStreamCategory, String incomeStreamDescription, User incomeStreamUser, IncomeReport incomeReport) {
        this.incomeStreamId = incomeStreamId;
        this.incomeStreamName = incomeStreamName;
        this.incomeStreamAmount = incomeStreamAmount;
        this.incomeStreamDate = incomeStreamDate;
        this.incomeStreamCategory = incomeStreamCategory;
        this.incomeStreamDescription = incomeStreamDescription;
        this.incomeStreamUser = incomeStreamUser;
        this.incomeReport = incomeReport;
    }

    // no args constructor
    public IncomeStream() {

    }

    // GETTERS AND SETTERS BELOW

    public int getIncomeStreamId() {
        return incomeStreamId;
    }

    public void setIncomeStreamId(int incomeStreamId) {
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

    public String getIncomeStreamDate() {
        return incomeStreamDate;
    }

    public void setIncomeStreamDate(String incomeStreamDate) {
        this.incomeStreamDate = incomeStreamDate;
    }

    public String getIncomeStreamCategory() {
        return incomeStreamCategory;
    }

    public void setIncomeStreamCategory(String incomeStreamCategory) {
        this.incomeStreamCategory = incomeStreamCategory;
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

    @Override
    public String toString() {
        return "IncomeStream{" +
                "incomeStreamId=" + incomeStreamId +
                ", incomeStreamName='" + incomeStreamName + '\'' +
                ", incomeStreamAmount=" + incomeStreamAmount +
                ", incomeStreamDate='" + incomeStreamDate + '\'' +
                ", incomeStreamCategory='" + incomeStreamCategory + '\'' +
                ", incomeStreamDescription='" + incomeStreamDescription + '\'' +
                ", incomeStreamUser=" + incomeStreamUser +
                //", incomeReport=" + incomeReport +
                '}';
    }
}
