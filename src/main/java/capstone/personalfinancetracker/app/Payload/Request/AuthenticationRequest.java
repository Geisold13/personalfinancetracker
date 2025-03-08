package capstone.personalfinancetracker.app.Payload.Request;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * This AuthenticationRequest is a DTO (Data Transfer Object) that handles storing data from user login requests
 *  * from the front end.
 */
public class AuthenticationRequest {

    // declaring email and password fields to store data
    private String email;
    private String password;

    /**
     * Constructor for AuthenticationRequest, uses @JsonProperty to map incoming JSON key's to fields in the AuthenticationRequest class
     * @param email - email of user attempting to log in
     * @param password - password of user attempting to log in
     */
    @JsonCreator  // specifies constructor for deserializing JSON into AuthenticationRequest object
    public AuthenticationRequest(@JsonProperty("userEmail") String email, @JsonProperty("userPassword") String password) {
        this.email = email;
        this.password = password;
    }

    /*
            GETTERS AND SETTERS BELOW
     */

    public String getEmail() {return email;}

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
