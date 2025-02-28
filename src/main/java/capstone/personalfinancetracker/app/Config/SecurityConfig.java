package capstone.personalfinancetracker.app.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

/**
 * The SecurityConfig class configures the HTTP security settings of the Spring boot app.
 * It defines how requests to the application should be secured and which routes should be
 * accessible without authentication
 *
 */

// Marks class as a Configuration class
@Configuration
public class SecurityConfig {

    @Bean // indicates method will return a bean that will be managed by spring
    /**
     * This method disables Cross-site Request Forgery, used for testing api's, will be enabled again once site
     * uses cookies and sessions for auth
     */
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable).authorizeHttpRequests(auth -> auth.requestMatchers("/api/userdata").permitAll().anyRequest().authenticated());
        return http.build();
    }
}
