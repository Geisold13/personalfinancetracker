package capstone.personalfinancetracker.app.service;

import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Payload.Request.AuthenticationRequest;
import capstone.personalfinancetracker.app.Payload.Request.RegisterRequest;
import capstone.personalfinancetracker.app.Payload.Response.AuthenticationResponse;
import capstone.personalfinancetracker.app.Payload.Response.RegisterResponse;
import capstone.personalfinancetracker.app.Repository.UserRepository;
import capstone.personalfinancetracker.app.Service.AuthenticationService;
import capstone.personalfinancetracker.app.Utility.JwtUtil;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AuthenticationServiceTest {

    @Mock
    UserRepository userRepository;

    @Mock
    JwtUtil jwtUtil;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    AuthenticationManager authenticationManager;

    @InjectMocks
    AuthenticationService authenticationService;


    @BeforeEach
    void setUp() {

        UserDetails mockUserDetails = new org.springframework.security.core.userdetails.User("john_doe", "password", List.of(new SimpleGrantedAuthority("ROLE_USER")));

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        Authentication authentication = new UsernamePasswordAuthenticationToken(mockUserDetails, "password", mockUserDetails.getAuthorities());
        context.setAuthentication(authentication);
        SecurityContextHolder.setContext(context);
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    @ParameterizedTest
    @ValueSource(strings = {"John", "Mary Jane", "Alice", "Robert", "Anna Marie", "Leonardo", "Eva", "Christopher", "Jean Claude"})
    void register_validFirstNames_shouldReturnSuccess(String firstName) {

        RegisterRequest request = new RegisterRequest(firstName, "Johnson", "joejohnson123@gmail.com", "13131414");

        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        assertThat(response.getBody().getMessage()).isEqualTo("User Created Successfully!");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

    }

    @ParameterizedTest
    @ValueSource(strings = {"J", "John3", "Mary!", "An_na", "O'Connor", "Joe-Momma", "1234", "@joe", "''", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"})
    void register_invalidFirstnames_shouldReturnErrorResponse(String firstName) {

        RegisterRequest request = new RegisterRequest(firstName, "Johnson", "joejohnson123@gmail.com", "13131414");

        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        assertThat(response.getBody().getMessage()).isEqualTo("Invalid first name. ");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @ParameterizedTest
    @ValueSource(strings = {"John", "Mary Jane", "Alice", "Robert", "Anna Marie", "Leonardo", "Eva", "Christopher", "Jean Claude"})
    void register_validLastNames_shouldReturnSuccess(String lastName) {

        RegisterRequest request = new RegisterRequest("Joe", lastName, "joejohnson123@gmail.com", "13131414");

        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        assertThat(response.getBody().getMessage()).isEqualTo("User Created Successfully!");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @ParameterizedTest
    @ValueSource(strings = {"J", "John3", "Mary!", "An_na", "O'Connor", "Joe-Momma", "1234", "@joe", "''", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"})
    void register_invalidLastnames_shouldReturnErrorResponse(String lastName) {

        RegisterRequest request = new RegisterRequest("Joe", lastName, "joejohnson123@gmail.com", "13131414");

        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        assertThat(response.getBody().getMessage()).isEqualTo("Invalid last name. ");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @ParameterizedTest
    @ValueSource(strings = {"john.doe@example.com", "alice_smith99@sub.domain.co.uk", "user.name+tag@domain.org", "my-email123@startup.io", "hello.world@edu.school", "firstname.lastname@company-name.com"})
    void register_validEmails_shouldReturnSuccess(String email) {
        RegisterRequest request = new RegisterRequest("Joe", "Johnson", email, "13131414");

        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        assertThat(response.getBody().getMessage()).isEqualTo("User Created Successfully!");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @ParameterizedTest
    @ValueSource(strings = {"plainaddress", "@no-local-part.com", "user@.com", "user@domain", "user@domain.c", "user@domain.123", "user@domain..com", "user@-domain.com", "user@domain-.com","user name@domain.com", "user@domain,com", "user@domain@domain.com", ".user@domain.com", "user.@domain.com", "user@domain.commmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmm"})
    void register_invalidEmails_shouldReturnErrorResponse(String email) {

        RegisterRequest request = new RegisterRequest("Joe", "Johnson", email, "13131414");

        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        assertThat(response.getBody().getMessage()).isEqualTo("Invalid email. ");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Password123!", "My_Secure-Password@2024", "abcDEF123$%", "P@55w0rd!@#", "Qwerty!@#$%^&*()_+=", "Zxcvbnm123456!@", "StrongPass_1", "ValidPass2025*", "A1b2C3d4E5!", "Simple123!"})
    void register_validPasswords_shouldReturnSuccess(String password) {
        RegisterRequest request = new RegisterRequest("Joe", "Johnson", "joejohnson123@gmail.com", password);

        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        assertThat(response.getBody().getMessage()).isEqualTo("User Created Successfully!");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @ParameterizedTest
    @ValueSource(strings = {"aa", "a!", "Password!@~", "Secure$%^?", "Valid*123{}", "Hello123,", "Hack@2024#.", "Pass word1!", " MyPass123!", "Tab\tChar1!", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"})
    void register_invalidPasswords_shouldReturnErrorResponse(String pwd) {

        RegisterRequest request = new RegisterRequest("Joe", "Johnson", "joejohnson@gmail.com", pwd);

        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        assertThat(response.getBody().getMessage()).isEqualTo("Invalid password. ");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);

    }

    @Test
    void register_validEmailButEmailIsAlreadyTaken_shouldReturnErrorResponse() {

        // arrange
        RegisterRequest request = new RegisterRequest("joe", "johnson", "joejohnson123@gmail.com", "13131414");
        String userEmail = "joejohnson123@gmail.com";

        when(userRepository.existsByUserEmail(userEmail)).thenReturn(true);

        // act
        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        // assert
        assertThat(response.getBody().getMessage()).isEqualTo("Email already tied to another user account.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);

    }

    @Test
    void register_allInputsAreValidAndEmailIsNotTaken_shouldReturnSuccessResponse() {

        RegisterRequest request = new RegisterRequest("Joe", "Johnson", "joejohnson123@gmail.com", "13131414");
        when(userRepository.existsByUserEmail("joejohnson123@gmail.com")).thenReturn(false);

        ResponseEntity<RegisterResponse> response = authenticationService.register(request);

        assertThat(response.getBody().getMessage()).isEqualTo("User Created Successfully!");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @ParameterizedTest
    @ValueSource(strings = {"john.doe@example.com", "alice_smith99@sub.domain.co.uk", "user.name+tag@domain.org", "my-email123@startup.io", "hello.world@edu.school", "firstname.lastname@company-name.com"})
    void authenticate_validEmails_shouldReturnSuccess(String email) {
        AuthenticationRequest request = new AuthenticationRequest(email, "13131414");
        User mockUser = new User();
        mockUser.setUserEmail(email);

        when(userRepository.findByUserEmail(email)).thenReturn(Optional.of(mockUser));
        ResponseEntity<AuthenticationResponse> response = authenticationService.authenticate(request);

        assertThat(response.getBody().getMessage()).isEqualTo("Login Successful!");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @ParameterizedTest
    @ValueSource(strings = {"plainaddress", "@no-local-part.com", "user@.com", "user@domain", "user@domain.c", "user@domain.123", "user@domain..com", "user@-domain.com", "user@domain-.com","user name@domain.com", "user@domain,com", "user@domain@domain.com", ".user@domain.com", "user.@domain.com", "user@domain.commmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmmm"})
    void authenticate_invalidEmails_shouldReturnErrorResponse(String email) {

        AuthenticationRequest request = new AuthenticationRequest(email, "13131414");

        ResponseEntity<AuthenticationResponse> response = authenticationService.authenticate(request);

        assertThat(response.getBody().getMessage()).isEqualTo("Invalid email format. ");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
    }

    @ParameterizedTest
    @ValueSource(strings = {"Password123!", "My_Secure-Password@2024", "abcDEF123$%", "P@55w0rd!@#", "Qwerty!@#$%^&*()_+=", "Zxcvbnm123456!@", "StrongPass_1", "ValidPass2025*", "A1b2C3d4E5!", "Simple123!"})
    void authenticate_validPasswords_shouldReturnSuccess(String password) {
        AuthenticationRequest request = new AuthenticationRequest("joejohnson123@gmail.com", password);
        User mockUser = new User();
        String email = "joejohnson123@gmail.com";
        mockUser.setUserEmail(email);
        when(userRepository.findByUserEmail(email)).thenReturn(Optional.of(mockUser));

        ResponseEntity<AuthenticationResponse> response = authenticationService.authenticate(request);

        assertThat(response.getBody().getMessage()).isEqualTo("Login Successful!");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    @ParameterizedTest
    @ValueSource(strings = {"aa", "a!", "Password!@~", "Secure$%^?", "Valid*123{}", "Hello123,", "Hack@2024#.", "Pass word1!", " MyPass123!", "Tab\tChar1!", "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa"})
    void authenticate_invalidPasswords_shouldReturnErrorResponse(String password) {

        AuthenticationRequest request = new AuthenticationRequest("joejohnson123@gmail.com", password);

        ResponseEntity<AuthenticationResponse> response = authenticationService.authenticate(request);

        assertThat(response.getBody().getMessage()).isEqualTo("Invalid password format. ");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);

    }

    @Test
    void authenticate_validCredentials_shouldReturnSuccess() {

        // arrange
        AuthenticationRequest request = new AuthenticationRequest("joejohnson123@gmail.com", "password");

        User mockUser = new User();
        mockUser.setUserEmail("joejohnson123@gmail.com");

        when(authenticationManager.authenticate(any())).thenReturn(mock(Authentication.class));
        when(userRepository.findByUserEmail(request.getEmail())).thenReturn(Optional.of(mockUser));
        when(jwtUtil.generateJwt(mockUser)).thenReturn("mock-jwt");

        // act
        ResponseEntity<AuthenticationResponse> response = authenticationService.authenticate(request);

        // assert
        assertThat(response.getBody().getMessage()).isEqualTo("Login Successful!");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().getToken()).isEqualTo("mock-jwt");
    }

    @Test
    void authenticate_invalidCredentials_shouldReturnUnAuthorizedResponse() {

        AuthenticationRequest request = new AuthenticationRequest("joejohnson123@gmail.com", "password");

        when(authenticationManager.authenticate(any())).thenThrow(new BadCredentialsException("Bad credentials."));

        ResponseEntity<AuthenticationResponse> response = authenticationService.authenticate(request);

        assertThat(response.getBody().getMessage()).isEqualTo("Invalid username and/or password.");
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.UNAUTHORIZED);
    }
}
