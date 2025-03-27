package capstone.personalfinancetracker.app.Payload.Response;

/**
 * This AuthenticationResponse Class is a Data Transfer Object (DTO) for sending
 * response data back to the client (front end). This response sends back a JSON Web Token
 * boolean if successful or not, and a response message
 */
public class AuthenticationResponse {

    // declaring token field to be sent
    private String token;
    private boolean success;
    private String message;

    // all arg constructor
    public AuthenticationResponse(String token, boolean success, String message) {
        this.token = token;
        this.success = success;
        this.message = message;
    }

    // constructor for just sending a message (used if there's an error)
    public AuthenticationResponse(String message) {
        this.message = message;
    }

    /*
        GETTER AND SETTER
     */
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
