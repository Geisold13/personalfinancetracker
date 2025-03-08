package capstone.personalfinancetracker.app.Payload.Request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * This RegisterRequest is a DTO (Data Transfer Object) that handles storing data from user registration requests
 * from the front end.
 */
public class RegisterRequest {

    // private field declared that are needed for the request object
    private String firstname;
    private String lastname;
    private String email;
    private String password;

    /**
     * Constructor for RegisterRequest, uses @JsonProperty to map incoming JSON key's to fields in the RegisterResponse class
     * @param firstname - first name of the user registering
     * @param lastname - last name of the user registering
     * @param email - email of the user registering
     * @param password - password of the user registering
     */
    @JsonCreator // specifies constructor for deserializing JSON into RegisterRequest object
    public RegisterRequest(@JsonProperty("userFirstName") String firstname, @JsonProperty("userLastName") String lastname, @JsonProperty("userEmail") String email, @JsonProperty("userPassword") String password) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.password = password;
    }

    /*
     GETTERS AND SETTERS BELOW
     */
    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
