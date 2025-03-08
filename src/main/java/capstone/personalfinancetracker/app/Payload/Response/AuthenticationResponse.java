package capstone.personalfinancetracker.app.Payload.Response;

/**
 * This AuthenticationResponse Class is a Data Transfer Object (DTO) for sending
 * response data back to the client (front end). This response sends back a JSON Web Token
 */
public class AuthenticationResponse {

    // declaring token field to be sent
    private String token;

    /**
     * Constructor initializing AuthenticationResponse object and token field
     * @param token - JSON web token being sent to front end
     */
    public AuthenticationResponse(String token) {
        this.token = token;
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
}
