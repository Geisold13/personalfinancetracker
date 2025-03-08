package capstone.personalfinancetracker.app.Controller;

import capstone.personalfinancetracker.app.Payload.Request.AuthenticationRequest;
import capstone.personalfinancetracker.app.Payload.Request.RegisterRequest;
import capstone.personalfinancetracker.app.Payload.Response.AuthenticationResponse;
import capstone.personalfinancetracker.app.Payload.Response.RegisterResponse;
import capstone.personalfinancetracker.app.Service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * This AuthenticationController class is a controller class that handles user authentication
 * http post requests
 * to the endpoints /api/auth/register for registering a new user and
 * /api/auth/authenticate for authenticating a user when they attempt to log-in with
 * email and password. Both http handler methods utilize AuthenticationService class
 * methods to handle business logic of registering a new user and authenticating a login
 * RegisterRequest and AuthenticationRequest are parameters used to store incoming registration data
 * and login data, and the RegisterResponse and AuthenticationResponse hold the data being
 * sent back to the client via ResponseEntity
 *
 */
@RestController // Marks class as a REST controller meaning it will handle HTTP requests and return responses in JSON
@RequestMapping("/api/auth") // sets prefix for all request endpoints
public class AuthenticationController {

    // AuthenticationService field declared that will use its methods
    // to handle authentication logic
    private final AuthenticationService authenticationService;

    // Constructor dependency injection of the AuthenticationService class
    @Autowired
    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    /**
     * This method handles user registration requests to /register endpoint from the front end
     * @param request - registration data from the front end
     * @return - ResponseEntity containing RegisterResponse data and 200 OK response
     */
    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(@RequestBody RegisterRequest request) {

        return ResponseEntity.ok(authenticationService.register(request));

    }

    /**
     * This method handles user login authentication requests to /authenticate end from the front end
     * @param request - login data from the front end (email and password)
     * @return - ResponseEntity containing AuthenticationResponse data (jwt token) and 200 OK response
     */
    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> register(@RequestBody AuthenticationRequest request) {

        return ResponseEntity.ok(authenticationService.authenticate(request));
    }
}
