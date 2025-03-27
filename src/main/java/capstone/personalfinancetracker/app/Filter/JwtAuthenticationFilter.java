package capstone.personalfinancetracker.app.Filter;


import capstone.personalfinancetracker.app.Entities.User;
import capstone.personalfinancetracker.app.Service.UserService;
import capstone.personalfinancetracker.app.Utility.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

/**
 * The JwtAuthenticationFilter is a customer filter Java Class that intercepts
 * incoming HTTP requests, extracts the JSON Web Token, ensures its validity,
 * and sets authentication in the Spring Security Context if it is valid.
 */
// extending the Class oncePerRequestFilter ensures the filter executes once per request.
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    // jwtUtil field (for generating jwt token and helper methods) and UserDetailsService (loads user details from the database)
    // are declared
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

    // Constructor dependency injection of the final class fields from above
    @Autowired
    public JwtAuthenticationFilter(JwtUtil jwtUtil, UserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    /**
     * This method extracts the JSON Web Token from the incoming HTTP Request, makes sure its valid and sets the security context
     * This method also handles if there's no authorization header or JWT, or if there's already an authenticated user
     * @param request - Represents the incoming HTTP request
     * @param response - Represents the HTTP response being sent back to the client
     * @param filterChain - Represents the chain of filters that the request will go through
     * @throws ServletException
     * @throws IOException
     */
    @Override
    protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain) throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization"); // retrieves Authorization header from incoming HTTP request
        String jwt = " "; // declares String jwt to store incoming JSON Web token
        final String userEmail; // declares String userEmail to store userEmail from JSON Web token

        // conditional checks if Authorization header is missing OR if the authorization header doesn't start with Bearer (Bearer is the start of the JWT)
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            // forwards request and response to the next filter chain, since JWT isn't present
           filterChain.doFilter(request, response);
            return; // exits the method
        }

        // if that conditional is false, that means a JSON Web token exists

        // this extracts the JSON Web token, by skipping the first 7 characters (Bearer ) and saving it into the Jwt String
        jwt = authHeader.substring(7);
        userEmail = jwtUtil.extractUsername(jwt); // extracts username from the token, by calling the method .extractUsername() from the jwtUtil class with the jwt as the argument passed into the method

        // conditional checks if email extracted is not null and that the SecurityContextHolder doesn't already have an authenticated user
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // users userDetailsService method .loadUserByUsername with the email extracted from the token and grabs the user data associated with it and saves into userDetails
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

            // conditional checks if the token extracted is valid by calling the .isTokenValid helper method that takes the token and see if the claims match the userDetails
            if (jwtUtil.isTokenValid(jwt, userDetails)) {
                // if valid, creates a new UsernamePasswordAuthenticationToken that contains the userDetails and authorities
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request)); //sets details for the authToken

                // sets the authToken in the SecurityContextHolder, so Spring now recognizes the user as authenticated
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }
        // after token is authenticated, calls filterChain.doFilter which passes the request to the next filter in Spring Securities filter chain.
        filterChain.doFilter(request, response);
    }
}
