package capstone.personalfinancetracker.app.Controller;

import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Exception.EmailAlreadyExistsException;
import capstone.personalfinancetracker.app.Payload.Response.ApiResponse;
import capstone.personalfinancetracker.app.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController// marks class as a REST controller, will handle HTTP requests and return JSON data
@RequestMapping("/api") // Sets base URL for all endpoints in the controller
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * This method handles http post requests from the front end to create a new user.
     * @RequestBody User user - Tells Spring to Parse incoming JSON from the front end into a user object
     * @param user - is the user account attempted to be created.
     * @return - returns a relevant ResponseEntity HTTP response to the front end depending on if user is created or not
     */
    @PostMapping("/userauth")
    // <?> means response body can be of any type, ex (ApiResponse DTO)
    public ResponseEntity<?> createUser(@RequestBody User user) {

        // Try Catch surrounds entire logic to catch Exceptions
        try {
            // boolean stores the return value of the validateUserCreation method provided by the userService
            boolean isNewUserRegistered = userService.validateUserCreation(user);

            // if true, returns a response entity, with ApiResponse that sends true and a success message to the front end
            if (isNewUserRegistered) {
                return ResponseEntity.ok(new ApiResponse(true, "User registered successfully!"));
            } else {
                // if false, sends a http bad request status code, failed, and a failed message
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false, "User registration failed. Email already exists."));
            }
            // catches any exceptions that occur
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }

    }

    @PostMapping("/loginauth")
    public ResponseEntity<?> login(@RequestBody User user) {

        try {
            boolean isUserValid = userService.validateUserLogin(user);

            if (isUserValid) {
                return ResponseEntity.ok(new ApiResponse(true, "User logged in successfully!"));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false, "User login failed. Email or password, or both are incorrect."));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, e.getMessage()));
        }
    }

}
