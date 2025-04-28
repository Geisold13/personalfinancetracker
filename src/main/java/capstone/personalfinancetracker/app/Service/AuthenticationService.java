package capstone.personalfinancetracker.app.Service;

import capstone.personalfinancetracker.app.Payload.Request.RegisterRequest;
import capstone.personalfinancetracker.app.Payload.Response.RegisterResponse;
import capstone.personalfinancetracker.app.Entities.Role;
import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.AuthenticationRequest;
import capstone.personalfinancetracker.app.Payload.Response.AuthenticationResponse;
import capstone.personalfinancetracker.app.Repository.UserRepository;
import capstone.personalfinancetracker.app.Utility.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *  This AuthenticationService class is responsible for handling user authentication and registration logic.
 *  It interacts with the database, encodes passwords, verifies credentials, and generates JWT tokens for authenticated users
 *  using the injected userRepository, PasswordEncoder, JwtUtil, and Authentication manager classes.
 */
@Service
public class AuthenticationService {

    // Declaring dependencies needed for service
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    // Constructor injection to inject the dependencies
    @Autowired
    public AuthenticationService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    /**
     * This method creates a new user object with provided information from the RegisterRequest (user provided registration data)
     * // and then saves that user to the database
     * @param request - contains registration data from the user
     * @return - Returns response message in RegisterResponse saying user has been created.
     */
    public ResponseEntity<RegisterResponse> register(RegisterRequest request) {

        // StringBuilder created to store validation error messages
        StringBuilder validationResponse = new StringBuilder();

        // conditional checks if first name is not valid, and appends an error message to the StringBuilder
        if (request.getFirstname() == null || request.getFirstname().trim().isEmpty() || !request.getFirstname().matches("^[a-zA-Z ]{2,50}$") || request.getFirstname().length() < 2 || request.getFirstname().length() > 50) {
            validationResponse.append("Invalid first name. ");
        }

        // conditional checks if last name is not valid, and appends an error message to the StringBuilder
        if (request.getLastname() == null || request.getLastname().trim().isEmpty() || !request.getLastname().matches("^[a-zA-Z ]{2,50}$") || request.getLastname().length() < 2 || request.getLastname().length() > 50) {
            validationResponse.append("Invalid last name. ");
        }

        // conditional checks if email is not valid, and appends an error message to the StringBuilder
        if (request.getEmail() == null || request.getEmail().trim().isEmpty() || !request.getEmail().matches("^(?!\\.)(?!.*\\.\\.)(?!.*\\.$)[a-zA-Z0-9._%+-]{1,64}(?<!\\.)@[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?(?:\\.[a-zA-Z]{2,100})+$") || request.getEmail().length() > 100) {
            validationResponse.append("Invalid email. ");
        }

        // conditional checks if password is not valid, and appends an error message to the StringBuilder
        if (request.getPassword() == null || request.getPassword().trim().isEmpty() || !request.getPassword().matches("^[a-zA-Z0-9!@#$%^&*()\\-_=+]{8,255}$") || request.getPassword().length() < 8 || request.getPassword().length() > 255) {
            validationResponse.append("Invalid password. ");
        }

        // checks if the StringBuilder is empty, negates the boolean, so if it's not empty, a response will be returned to the user with all errors
        if (!validationResponse.isEmpty()) {
            return new ResponseEntity<>(new RegisterResponse(validationResponse.toString()), HttpStatus.BAD_REQUEST);
        }

        // below is if there are no validation errors with user registration data.


        // checks if email is already tied to another user (not allowed), if so, returns a response saying email is already tied to another account with appropriate response code.
        if (userRepository.existsByUserEmail(request.getEmail())) {
            return new ResponseEntity<>(new RegisterResponse("Email already tied to another user account."), HttpStatus.CONFLICT);
        }


        // creates new user with provided data inside request and saves to database
        User newUser = new User(request.getFirstname(), request.getLastname(), request.getEmail(), passwordEncoder.encode(request.getPassword()), Role.USER);
        userRepository.save(newUser);

        // returns response
        return new ResponseEntity<>(new RegisterResponse("User Created Successfully!"), HttpStatus.OK);
    }

    /**
     * This method authenticates a user by calling the .authenticate method with an authentication token as an argument
     * @param request - contains login data from the user
     * @return - Returns response message in AuthenticationResponse with generated JSON Web Token
     */
    public ResponseEntity<AuthenticationResponse> authenticate(AuthenticationRequest request) {

        // StringBuilder created to store validation error messages
        StringBuilder validationResponse = new StringBuilder();

        // conditional checks if email is not valid, and appends an error message to the StringBuilder
        if (request.getEmail() == null || request.getEmail().trim().isEmpty() || !request.getEmail().matches("^(?!\\.)(?!.*\\.\\.)(?!.*\\.$)[a-zA-Z0-9._%+-]{1,64}(?<!\\.)@[a-zA-Z0-9](?:[a-zA-Z0-9-]*[a-zA-Z0-9])?(?:\\.[a-zA-Z]{2,100})+$") || request.getEmail().length() > 100 || request.getEmail().length() < 3) {
            validationResponse.append("Invalid email format. ");
        }

        // conditional checks if password is not valid, and appends an error message to the StringBuilder
        if (request.getPassword() == null || request.getPassword().trim().isEmpty() || !request.getPassword().matches("^[a-zA-Z0-9!@#$%^&*()\\-_=+]{8,255}$") || request.getPassword().length() < 8 || request.getPassword().length() > 255) {
            validationResponse.append("Invalid password format. ");
        }

        // checks if the StringBuilder is empty, negates the boolean, so if it's not empty, a response will be returned to the user with all errors
        if (!validationResponse.isEmpty()) {
            return new ResponseEntity<>(new AuthenticationResponse(validationResponse.toString()), HttpStatus.BAD_REQUEST);
        }


        try {
            // authenticates the request using .authenticate from the AuthenticationManager and creates a new UsernamePasswordAuthenticationToken as an argument passed with user email and password
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        } catch (AuthenticationException e) {
            return new ResponseEntity<>(new AuthenticationResponse("Invalid username and/or password."), HttpStatus.UNAUTHORIZED);
        }

        var user = userRepository.findByUserEmail(request.getEmail()).orElseThrow();

        // generates new JSON web token using .generateJwt method from the jwtUtil class. Inserts user data as an argument, then returns AuthenticationResponse with the generated token
        var jwtToken = jwtUtil.generateJwt(user);

        return new ResponseEntity<>(new AuthenticationResponse(jwtToken, true, "Login Successful!"), HttpStatus.OK);
    }
}
