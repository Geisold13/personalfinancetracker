package capstone.personalfinancetracker.app.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 *  This WebConfig class configures Cross-Origin Resource Sharing (CORS) in the Spring boot app.
 *  It ensures the angular front end at "http://localhost:4200" for local development
 *  and "https://personalfinancetracker.org" for production can make requests to the spring boot
 *  backend
 */


@Configuration // Marks as a configuration class, which means it will contain beans or settings that spring will use to configure the app
// WebMvcConfigurer is an interface that allows you to customize the default configuration of the spring MVC
public class WebConfig implements WebMvcConfigurer {

    /**
     * This is an overridden method from WebMvcConfigurer use to configure CORS settings
     * .addMapping - specifies the URL pattern for which CORS should be enabled (/**) means all backend paths
     * .allowedOrigins - Defines which origins are allowed to make requests to the backend (only http://localhost:4200 for dev and https://personalfinancetracker.org for production is allowed)
     * .allowedMethods - Defines which HTTP methods are allowed from the frontend.
     * .allowedHeaders - Defines the allowed HTTP headers to be sent in the request.
     * @param registry
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry.addMapping("/**")
                .allowedOrigins("https://personalfinancetracker.org", "http://localhost:4200")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}
