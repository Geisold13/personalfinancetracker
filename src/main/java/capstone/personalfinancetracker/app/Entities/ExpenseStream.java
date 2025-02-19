package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

@Entity
@Table(name = "expense_streams")
public class ExpenseStream {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "expense_stream_id")
    private Long expenseStreamId;

    @Column(name = "expense_stream_name")
    private String expenseStreamName;

    @Column(name = "expense_stream_amount")
    private Double expenseStreamAmount;

    @Column(name = "expense_stream_description")
    private String expenseStreamDescription;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User expenseStreamUser;

    @ManyToOne
    @JoinColumn(name = "expense_report_id", referencedColumnName = "expense_report_id", nullable = false)
    private ExpenseReport expenseReport;

    @ManyToOne
    @JoinColumn(name = "expense_category_id", referencedColumnName = "expense_category_id", nullable = false)
    private ExpenseCategory expenseCategory;

    public ExpenseStream(Long expenseStreamId, String expenseStreamName, Double expenseStreamAmount, String expenseStreamDescription, User expenseStreamUser, ExpenseReport expenseReport, ExpenseCategory expenseCategory) {
        this.expenseStreamId = expenseStreamId;
        this.expenseStreamName = expenseStreamName;
        this.expenseStreamAmount = expenseStreamAmount;
        this.expenseStreamDescription = expenseStreamDescription;
        this.expenseStreamUser = expenseStreamUser;
        this.expenseReport = expenseReport;
        this.expenseCategory = expenseCategory;
    }

    public ExpenseStream() {

    }

    public Long getExpenseStreamId() {
        return expenseStreamId;
    }

    public void setExpenseStreamId(Long expenseStreamId) {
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

    public User getExpenseStreamUser() {
        return expenseStreamUser;
    }

    public void setExpenseStreamUser(User expenseStreamUser) {
        this.expenseStreamUser = expenseStreamUser;
    }

    public String getExpenseStreamDescription() {
        return expenseStreamDescription;
    }

    public void setExpenseStreamDescription(String expenseStreamDescription) {
        this.expenseStreamDescription = expenseStreamDescription;
    }

    public ExpenseReport getExpenseReport() {
        return expenseReport;
    }

    public void setExpenseReport(ExpenseReport expenseReport) {
        this.expenseReport = expenseReport;
    }

    public ExpenseCategory getExpenseCategory() {
        return expenseCategory;
    }

    public void setExpenseCategory(ExpenseCategory expenseCategory) {
        this.expenseCategory = expenseCategory;
    }
}
