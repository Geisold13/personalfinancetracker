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
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 *  This AuthenticationService class is responsible for handling user authentication and registration logic.
 *  It interacts with the database, encodes passwords, verifies credentials, and generates JWT tokens for authenticated users
 *  using the injected userRepository, PasswordEncoder, JwtUtil, and Authentication manager classes.
 *
 *
 *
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
    public RegisterResponse register(RegisterRequest request) {

        // creates new user with provided data inside request and saves to database
        User newUser = new User(request.getFirstname(), request.getLastname(), request.getEmail(), passwordEncoder.encode(request.getPassword()), Role.USER);
        userRepository.save(newUser);
        // returns response
        return new RegisterResponse("User Created Successfully!");
    }

    /**
     * This method authenticates a user by calling the .authenticate method with an authentication token as an argument
     * @param request - contains login data from the user
     * @return - Returns response message in AuthenticationResponse with generated JSON Web Token
     */
    public AuthenticationResponse authenticate(AuthenticationRequest request) {

        // authenticates the request using .authenticate from the AuthenticationManager and creates a new UsernamePasswordAuthenticationToken as an argument passed with user email and password
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        var user = userRepository.findByUserEmail(request.getEmail()).orElseThrow();

        // generates new JSON web token using .generateJwt method from the jwtUtil class. Inserts user data as an argument, then returns AuthenticationResponse with the generated token
        var jwtToken = jwtUtil.generateJwt(user);
        return new AuthenticationResponse(jwtToken);
    }
}
