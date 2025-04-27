package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;


/**
 * This ExpenseStream Entity Class represents the expense_streams table in the database
 * Each instance of the ExpenseStream represents a row in the expense_streams table.
 */
@Entity
@Table(name = "expense_streams")
public class ExpenseStream {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_stream_id")
    private int expenseStreamId;

    @Column(name = "expense_stream_name")
    private String expenseStreamName;

    @Column(name = "expense_stream_amount")
    private Double expenseStreamAmount;

    @Column(name = "expense_stream_date")
    private String expenseStreamDate;

    @Column(name = "expense_stream_category")
    private String expenseStreamCategory;

    @Column(name = "expense_stream_description")
    private String expenseStreamDescription;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User expenseStreamUser;

    @ManyToOne
    @JoinColumn(name = "expense_report_id", referencedColumnName = "expense_report_id", nullable = false)
    private ExpenseReport expenseReport;


    public ExpenseStream(int expenseStreamId, String expenseStreamName, Double expenseStreamAmount, String expenseStreamDate, String expenseStreamCategory, String expenseStreamDescription, User expenseStreamUser, ExpenseReport expenseReport) {
        this.expenseStreamId = expenseStreamId;
        this.expenseStreamName = expenseStreamName;
        this.expenseStreamAmount = expenseStreamAmount;
        this.expenseStreamDate = expenseStreamDate;
        this.expenseStreamCategory = expenseStreamCategory;
        this.expenseStreamDescription = expenseStreamDescription;
        this.expenseStreamUser = expenseStreamUser;
        this.expenseReport = expenseReport;
    }

    public ExpenseStream() {

    }

    public int getExpenseStreamId() {
        return expenseStreamId;
    }

    public void setExpenseStreamId(int expenseStreamId) {
        this.expenseStreamId = expenseStreamId;
    }

    public String getExpenseStreamName() {
        return expenseStreamName;
    }

    public void setExpenseStreamName(String expenseStreamName) {
        this.expenseStreamName = expenseStreamName;
    }

    public Double getExpenseStreamAmount() {
        return expenseStreamAmount;
    }

    public void setExpenseStreamAmount(Double expenseStreamAmount) {
        this.expenseStreamAmount = expenseStreamAmount;
    }

    public String getExpenseStreamDate() {
        return expenseStreamDate;
    }

    public void setExpenseStreamDate(String expenseStreamDate) {
        this.expenseStreamDate = expenseStreamDate;
    }

    public String getExpenseStreamCategory() {
        return expenseStreamCategory;
    }

    public void setExpenseStreamCategory(String expenseStreamCategory) {
        this.expenseStreamCategory = expenseStreamCategory;
    }

    public String getExpenseStreamDescription() {
        return expenseStreamDescription;
    }

    public void setExpenseStreamDescription(String expenseStreamDescription) {
        this.expenseStreamDescription = expenseStreamDescription;
    }

    public User getExpenseStreamUser() {
        return expenseStreamUser;
    }

    public void setExpenseStreamUser(User expenseStreamUser) {
        this.expenseStreamUser = expenseStreamUser;
    }

    public ExpenseReport getExpenseReport() {
        return expenseReport;
    }

    public void setExpenseReport(ExpenseReport expenseReport) {
        this.expenseReport = expenseReport;
    }
}
