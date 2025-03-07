package capstone.personalfinancetracker.app.Utility;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * This JwtUtil Class is responsible for generating a JSON Web Token
 * for stateless authentication and authorization
 * This JwtUtil Class also has helper methods such as:
 * isTokenValid, extractUsername, extractClaim, extractAllClaims,
 * getSignInKey, isTokenExpired, and extractExpirationDate
 */
@Component
public class JwtUtil {

    // pulls the 256 bit, 32 character key from the user environmental variable name JWT_SECRET_KEY
    private static final String JWT_SECRET = System.getenv("JWT_SECRET_KEY");

    public String generateJwt(UserDetails userDetails) {
        return generateJwt(new HashMap<>(), userDetails);
    }

    /**
     * This method acts as a blueprint for making the JSON Web Token
     * @param extraClaims all claims user wants to add onto the JSON Web Token
     * @param userDetails contains necessary user details to be put in the JSON Web Token
     *  userDetails is an interface implemented by the User Entity, it adds methods to the User entity that are overwritten
     * @return
     */
    public String generateJwt(Map<String, Object> extraClaims, UserDetails userDetails) {

        // Factory builder pattern to create the JSON web token
        return Jwts.builder()
                .claims(extraClaims) // adds claims
                .subject(userDetails.getUsername()) // represents the identity of the user
                .issuedAt(new Date(System.currentTimeMillis())) // time that token is issues
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // time the token expires
                .signWith(getSignInKey()) // signs the token with a signing algorithm and secret key
                .compact();
    }

    /**
     * This method checks if the JSON Web Token is valid or not
     * @param token - the JSON Web Token being checked
     * @param userDetails - user details to check against the details in the JSON Web Token
     * @return - true username in token equals username provided and that token isn't expired, false if not
     */
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token); // extracts username from token

        // checks if username extracted from token equals username provided by user, and if the token is expired
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    /**
     * This method extracts the username from the token
     * @param token - the JSON Web token provided
     * @return - the username inside the token
     */
    public String extractUsername(String token) {

        return extractClaim(token, Claims::getSubject);
    }

    /**
     * This method extracts a specific claim from the JSON Web token
     * @param token - the JSON Web token provided
     * @param claimsResolver - functional interface used to extract specific claims
     * @return - claimResolver function that takes claims object to extract specific claim
     * @param <T> - generic type parameter
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        // calls extractAllClaims to grab all claims and store in Claims object
        final Claims claims = extractAllClaims(token);
        // returns claimsResolver function that takes the claims object to extract a specific claim
        return claimsResolver.apply(claims);
    }

    /**
     * This method extracts all claims fromt the JSON Web token
     * @param token - the token being extracted from
     * @return
     */
    private Claims extractAllClaims(String token) {

        // returns parser to decode and verify token
        return Jwts.parser()
                .verifyWith(getSignInKey()) // Verifies JWT signature with the secret key
                .build().parseSignedClaims(token)// Parses token and extracts claims
                .getPayload(); // returns the Claims object
    }

    /**
     * This method generates a secret key for signing and verifying JSON Web Tokens using HMAC-SHA256
     * @return
     */
    private SecretKey getSignInKey() {
        // decodes the Base64-encoded secret key into a byte array
        byte[] keyBytes = Decoders.BASE64.decode(JWT_SECRET);
        // creates new SecretKey using keyBytes and the HMAC-SHA256 algorithm
        return new SecretKeySpec(keyBytes, "HmacSHA256");
    }

    /**
     * This method checks to see if token is expired or not
     * @param token - the JSON Web Token to be checked
     * @return - true, if token is expired, false if not
     */
    private boolean isTokenExpired(String token) {
        // calls extractExpiration method to get the expiration date and using .before(new Date()) to check if its before (true) or not (false)
        return extractExpiration(token).before(new Date());
    }

    /**
     * This method extracts the expiration date claim from the token
     * @param token - token to be extracting the getExpiration claim from
     * @return - the expiration date
     */
    private Date extractExpiration(String token) {
        // calls extractClaim with token and Claims::getExpiration as arguments
        return extractClaim(token, Claims::getExpiration);
    }


}
