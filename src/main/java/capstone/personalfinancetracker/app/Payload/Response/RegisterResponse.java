package capstone.personalfinancetracker.app.Payload.Response;

/**
 * This RegisterResponse Class is a Data Transfer Object (DTO) for sending
 * response data back to the client (front end). This response sends back a registration message back.
 */
public class RegisterResponse {

    // declared message field
    private String message;

    // Initializing RegisterResponse object and message field
    public RegisterResponse(String message) {
        this.message = message;
    }

    /*
        GETTER AND SETTER
     */
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
