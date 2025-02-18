package capstone.personalfinancetracker.app.Entities;

import jakarta.persistence.*;

import java.sql.Timestamp;
import java.util.List;

/**
 *  User is a Java Entity Class which is tied to a table in the application database
 *  User Entity is tied to the 'users' table
 */
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "user_first_name")
    private String userFirstName;

    @Column(name = "user_last_name")
    private String userLastName;

    @Column(name = "user_email")
    private String userEmail;

    @Column(name = "user_password_hash")
    private String userPasswordHash;

    @Column(name = "user_creation_date")
    private Timestamp userCreationDate;

    @OneToMany(mappedBy = "user")
    private List<IncomeReport> userIncomeReports; // maps to the foreign key in IncomeReport

    @OneToMany(mappedBy = "user")
    private List<IncomeStream> userIncomeStreams;

    // CONSTRUCTOR
    public User(Long userId, String userFirstName, String userLastName, String userEmail, String userPasswordHash, Timestamp userCreationDate, List<IncomeReport> userIncomeReports, List<IncomeStream> userIncomeStreams) {
        this.userId = userId;
        this.userFirstName = userFirstName;
        this.userLastName = userLastName;
        this.userEmail = userEmail;
        this.userPasswordHash = userPasswordHash;
        this.userCreationDate = userCreationDate;
        this.userIncomeReports = userIncomeReports;
        this.userIncomeStreams = userIncomeStreams;
    }

    // NO ARG CONSTRUCTOR
    public User() {

    }


    // GETTERS AND SETTERS BELOW
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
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

    public String getUserPasswordHash() {
        return userPasswordHash;
    }

    public void setUserPasswordHash(String userPasswordHash) {
        this.userPasswordHash = userPasswordHash;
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
}
