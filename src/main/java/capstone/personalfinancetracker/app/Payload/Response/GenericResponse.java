package capstone.personalfinancetracker.app.Payload.Response;

/**
 * GenericResponse is a response class that acts as a generic object to send a message through a http request back to the front end.
 */
public class GenericResponse {

    private String response;
    private boolean success;

    public GenericResponse(String response, boolean success) {
        this.response = response;
        this.success = success;
    }

    public GenericResponse(String response) {
        this.response = response;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
