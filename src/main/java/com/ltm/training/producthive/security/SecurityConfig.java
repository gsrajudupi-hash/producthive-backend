package com.ltm.training.producthive.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * Author   :rajgs
 * Date     :8 Dec 2026
 * Time     :3:28:26 pm
 * Project  :product-restapi
*/

@Configuration
public class SecurityConfig {
	
	private final JwtAuthenticationFilter jwtAuthenticationFilter;
	private final UserDetailsService userDetailsService;
	
	public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter, UserDetailsService userDetailsService) {
		super();
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
		this.userDetailsService = userDetailsService;
	}
	
	/**
	 * Provides a BCrypt password encoder to hash stored passwords
	 * and verify raw login credentials.
	 */
	@Bean
	public PasswordEncoder passwordEncoder() {
	    return new BCryptPasswordEncoder();
	}

	/**
	 * Configures username/password authentication using the application's
	 * UserDetailsService to load users and the PasswordEncoder to check passwords.
	 */
	@Bean
	public DaoAuthenticationProvider daoAuthenticationProvider() {
	    DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
	    provider.setPasswordEncoder(passwordEncoder());
	    return provider;
	}

	/**
	 * Exposes Spring Security's AuthenticationManager bean so it can be injected
	 * into auth controllers or services to trigger authentication.
	 */
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
	    return configuration.getAuthenticationManager();
	}

	/**
	 * Configures the application's HTTP security filter chain for stateless JWT authentication.
	 *
	 * @param http the {@link HttpSecurity} builder used to configure web-based security
	 * @return the built {@link SecurityFilterChain} bean managed by Spring
	 * @throws Exception if an error occurs while configuring the security chain
	 */
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	    http
	        // Enable Cross-Origin Resource Sharing (CORS) using default MVC/bean settings
	        .cors(Customizer.withDefaults())

	        // Disable CSRF protection since the API is stateless and uses tokens rather than session cookies
	        .csrf(csrf -> csrf.disable())

	        // Enforce stateless session management so Spring Security never creates or uses an HTTP session
	        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

	        // Register the custom DAO authentication provider for validating user credentials
	        .authenticationProvider(daoAuthenticationProvider())

	        // Define URL-level authorization rules
	        .authorizeHttpRequests(auth -> auth
	            // Allow unauthenticated POST requests to registration and login endpoints
	            .requestMatchers(
	                HttpMethod.POST, "/api/auth/register", "/api/auth/login"
	            ).permitAll()

	            // Public product, search, and dealer endpoints (currently disabled/commented out)
	             .requestMatchers(HttpMethod.GET, "/api/products/**").permitAll()
	             .requestMatchers(HttpMethod.GET, "/api/search/**").permitAll()
	             .requestMatchers(HttpMethod.POST, "/api/products/**").permitAll()
	             .requestMatchers(HttpMethod.PUT, "/api/products/**").permitAll()
	             .requestMatchers(HttpMethod.DELETE, "/api/products/**").permitAll()
	             .requestMatchers(HttpMethod.GET, "/api/dealers/**").permitAll()

	            // Require authentication for every other request in the application
	            .anyRequest().authenticated()
	        )

	        // Execute the custom JWT validation filter before the standard username/password filter
	        .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

	    // Finalize and return the configured SecurityFilterChain
	    return http.build();
	}

}
