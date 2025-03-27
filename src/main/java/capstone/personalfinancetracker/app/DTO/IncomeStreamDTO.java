package capstone.personalfinancetracker.app.DTO;

/**
 * IncomeStreamDTO is a Data Transfer Object class responsible for transporting
 * IncomeStream data between data layers in the Spring Boot backend and to the client.
 */
public class IncomeStreamDTO {

    // private fields declared that will store income stream data
    private int incomeStreamId;
    private String incomeStreamName;
    private double incomeStreamAmount;
    private String incomeStreamDate;
    private String incomeStreamCategory;
    private String incomeStreamDescription;

    // all arg constructor
    public IncomeStreamDTO(int incomeStreamId, String incomeStreamName, double incomeStreamAmount, String incomeStreamDate, String incomeStreamCategory, String incomeStreamDescription) {
        this.incomeStreamId = incomeStreamId;
        this.incomeStreamName = incomeStreamName;
        this.incomeStreamAmount = incomeStreamAmount;
        this.incomeStreamDate = incomeStreamDate;
        this.incomeStreamCategory = incomeStreamCategory;
        this.incomeStreamDescription = incomeStreamDescription;
    }

    // no arg constructor
    public IncomeStreamDTO() {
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

    public double getIncomeStreamAmount() {
        return incomeStreamAmount;
    }

    public void setIncomeStreamAmount(double incomeStreamAmount) {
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
}
