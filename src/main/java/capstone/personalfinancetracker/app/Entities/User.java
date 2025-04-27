package capstone.personalfinancetracker.app.Entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.sql.Timestamp;
import java.util.Collection;
import java.util.List;

/**
 *  User is a Java Entity Class which is tied to a table in the application database
 *  User Entity is tied to the 'users' table
 *  This Entity implements the UserDetails interface which helps with authentication
 *  and authorization in the spring security context.
 */
@Entity
@Table(name = "users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private int userId;

    @Column(name = "user_first_name")
    private String userFirstName;

    @Column(name = "user_last_name")
    private String userLastName;

    @Column(name = "user_email")
    private String userEmail;

    @Column(name = "user_password_hash")
    @JsonProperty("userPassword")
    private String userPassword;

    @Column(name = "user_role")
    @Enumerated(EnumType.STRING)
    private Role userRole;

    @Column(name = "user_creation_date")
    private Timestamp userCreationDate;

    @OneToMany(mappedBy = "incomeReportUser")
    private List<IncomeReport> userIncomeReports;

    @OneToMany(mappedBy = "incomeStreamUser")
    private List<IncomeStream> userIncomeStreams;

    @OneToMany(mappedBy = "expenseReportUser")
    private List<ExpenseReport> userExpenseReports;

    @OneToMany(mappedBy = "expenseStreamUser")
    private List<ExpenseStream> userExpenseStreams;

    @OneToMany(mappedBy = "budgetReportUser")
    private List<BudgetReport> userBudgetReports;

    @OneToMany(mappedBy = "budgetStreamUser")
    private List<BudgetStream> userBudgetStreams;


    // CONSTRUCTOR
    public User(int userId, String userFirstName, String userLastName, String userEmail, String userPassword, Timestamp userCreationDate, List<IncomeReport> userIncomeReports, List<IncomeStream> userIncomeStreams, List<ExpenseReport> userExpenseReports, List<ExpenseStream> userExpenseStreams, List<BudgetReport> userBudgetReports, List<BudgetStream> userBudgetStreams) {
        this.userId = userId;
        this.userFirstName = userFirstName;
        this.userLastName = userLastName;
        this.userEmail = userEmail;
        this.userPassword = userPassword;
        this.userCreationDate = userCreationDate;
        this.userIncomeReports = userIncomeReports;
        this.userIncomeStreams = userIncomeStreams;
        this.userExpenseReports = userExpenseReports;
        this.userExpenseStreams = userExpenseStreams;
        this.userBudgetReports = userBudgetReports;
        this.userBudgetStreams = userBudgetStreams;
    }

    public User(String userFirstName, String userLastName, String userEmail, String userPassword, Role userRole) {
        this.userFirstName = userFirstName;
        this.userLastName = userLastName;
        this.userEmail = userEmail;
        this.userPassword = userPassword;
        this.userRole = userRole;
        userCreationDate = new Timestamp(System.currentTimeMillis());
    }

    public User(String userEmail, String userPassword) {
        this.userEmail = userEmail;
        this.userPassword = userPassword;
    }

    // NO ARG CONSTRUCTOR
    public User() {

    }


    // GETTERS AND SETTERS BELOW
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserFirstName() {
        return userFirstName;
    }

    public void setUserFirstName(String userFirstName) {
        this.userFirstName = userFirstName;
    }

    public String getUserLastName() {
        return userLastName;
    }

    public void setUserLastName(String userLastName) {
        this.userLastName = userLastName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public Timestamp getUserCreationDate() {
        return userCreationDate;
    }

    public void setUserCreationDate(Timestamp userCreationDate) {
        this.userCreationDate = userCreationDate;
    }

    public List<IncomeReport> getUserIncomeReports() {
        return userIncomeReports;
    }

    public void setUserIncomeReports(List<IncomeReport> userIncomeReports) {
        this.userIncomeReports = userIncomeReports;
    }

    public List<IncomeStream> getUserIncomeStreams() {
        return userIncomeStreams;
    }

    public void setUserIncomeStreams(List<IncomeStream> userIncomeStreams) {
        this.userIncomeStreams = userIncomeStreams;
    }

    public List<ExpenseReport> getUserExpenseReports() {
        return userExpenseReports;
    }

    public void setUserExpenseReports(List<ExpenseReport> userExpenseReports) {
        this.userExpenseReports = userExpenseReports;
    }

    public List<ExpenseStream> getUserExpenseStreams() {
        return userExpenseStreams;
    }

    public void setUserExpenseStreams(List<ExpenseStream> userExpenseStreams) {
        this.userExpenseStreams = userExpenseStreams;
    }

    public List<BudgetReport> getUserBudgetReports() {
        return userBudgetReports;
    }

    public void setUserBudgetReports(List<BudgetReport> userBudgetReports) {
        this.userBudgetReports = userBudgetReports;
    }

    public List<BudgetStream> getUserBudgetStreams() {
        return userBudgetStreams;
    }

    public void setUserBudgetStreams(List<BudgetStream> userBudgetStreams) {
        this.userBudgetStreams = userBudgetStreams;
    }


    public void setUserRole(Role userRole) {
        this.userRole = userRole;
    }

    public Role getUserRole() {
        return userRole;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(userRole.name()));

    }

    @Override
    public String getPassword() {
        return this.userPassword;
    }

    @Override
    public String getUsername() {
        return this.userEmail;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
