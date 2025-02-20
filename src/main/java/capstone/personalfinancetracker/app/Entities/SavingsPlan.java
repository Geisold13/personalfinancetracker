package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "savings_plans")
public class SavingsPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "savings_plan_id")
    private Long savingsPlanId;

    @Column(name = "savings_plan_name")
    private String savingsPlanName;

    @Column(name = "savings_plan_amount")
    private Double savingsPlanAmount;

    @Column(name = "savings_plan_start_date")
    private Date savingsPlanStartDate;

    @Column(name = "savings_plan_end_date")
    private Date savingsPlanEndDate;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "user_id", nullable = false)
    private User savingsPlanUser;

    public SavingsPlan(Long savingsPlanId, String savingsPlanName, Double savingsPlanAmount, Date savingsPlanStartDate, Date savingsPlanEndDate, User savingsPlanUser) {
        this.savingsPlanId = savingsPlanId;
        this.savingsPlanName = savingsPlanName;
        this.savingsPlanAmount = savingsPlanAmount;
        this.savingsPlanStartDate = savingsPlanStartDate;
        this.savingsPlanEndDate = savingsPlanEndDate;
        this.savingsPlanUser = savingsPlanUser;
    }

    public SavingsPlan() {

    }

    public Long getSavingsPlanId() {
        return savingsPlanId;
    }

    public void setSavingsPlanId(Long savingsPlanId) {
        this.savingsPlanId = savingsPlanId;
    }

    public String getSavingsPlanName() {
        return savingsPlanName;
    }

    public void setSavingsPlanName(String savingsPlanName) {
        this.savingsPlanName = savingsPlanName;
    }

    public Double getSavingsPlanAmount() {
        return savingsPlanAmount;
    }

    public void setSavingsPlanAmount(Double savingsPlanAmount) {
        this.savingsPlanAmount = savingsPlanAmount;
    }

    public Date getSavingsPlanStartDate() {
        return savingsPlanStartDate;
    }

    public void setSavingsPlanStartDate(Date savingsPlanStartDate) {
        this.savingsPlanStartDate = savingsPlanStartDate;
    }

    public Date getSavingsPlanEndDate() {
        return savingsPlanEndDate;
    }

    public void setSavingsPlanEndDate(Date savingsPlanEndDate) {
        this.savingsPlanEndDate = savingsPlanEndDate;
    }

    public User getSavingsPlanUser() {
        return savingsPlanUser;
    }

    public void setSavingsPlanUser(User savingsPlanUser) {
        this.savingsPlanUser = savingsPlanUser;
    }
}
