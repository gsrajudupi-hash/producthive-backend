package com.ltm.training.producthive.security;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import io.jsonwebtoken.JwtException;

/**
 * Author   :rajgs
 * Date     :8 Dec 2026
 * Time     :3:12:23 pm
 * Project  :product-restapi
 * 
 * * The filter runs for incoming requests, reads the bearer token, validates it, 
 * and establishes the authenticated identity in Spring Security.
 * 
 * A request without a token is not automatically rejected by this filter. 
 * The security configuration in the next step decides whether the requested 
 * endpoint requires authentication.
 * A JWT that is malformed, expired, or has an invalid signature receives an 
 * HTTP 401 Unauthorized response.
*/

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{
	
	private final JwtService jwtService;
	private final UserDetailsService userDetailsService;
	private final JwtBlackListService blackListService;
	
	public JwtAuthenticationFilter(JwtService jwtService, UserDetailsService userDetailsService,
			JwtBlackListService blackListService) {
		super();
		this.jwtService = jwtService;
		this.userDetailsService = userDetailsService;
		this.blackListService = blackListService;
	}



	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		// Retrieve the "Authorization" header from the incoming HTTP request
		String header = request.getHeader(HttpHeaders.AUTHORIZATION);

		// Check if the header is missing or does not start with the "Bearer " prefix
		if (header == null || !header.startsWith("Bearer ")) {
		    // Pass the request and response along to the next filter in the chain without authenticating
		    filterChain.doFilter(request, response);
		    // Exit the current filter method early
		    return;
		}

		// Extract the actual JWT string by removing the first 7 characters ("Bearer ")
		String token = header.substring(7);
		
		if (blackListService.isBlacklisted(token)) {
		    response.sendError(
		        HttpServletResponse.SC_UNAUTHORIZED,
		        "JWT token has been invalidated"
		    );
		    return;
		}

		try {
		    // Decode the JWT to extract the user's email (typically stored as the token's subject)
		    String email = jwtService.extractEmail(token);

		    // Ensure an email was found and that the user is not already authenticated in the current security context
		    if (email != null && SecurityContextHolder.getContext().getAuthentication() == null) {
		        // Load the user's details (such as username, password, and roles) from the database
		        UserDetails userDetails = userDetailsService.loadUserByUsername(email);

		        // Verify that the token is valid, untampered, and not expired for this specific user
		        if (jwtService.isTokenValid(token, email)) {
		            // Create an authentication token containing the user's details and granted authorities (roles/permissions)
		            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
		                    userDetails,
		                    null, // Credentials are set to null because the user is already verified via JWT
		                    userDetails.getAuthorities()
		            );

		            // Attach additional request-specific details (like remote IP address and session ID) to the authentication object
		            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

		            // Register the authentication object in Spring's SecurityContext, marking the user as authenticated for this request
		            SecurityContextHolder.getContext().setAuthentication(authentication);
		        }
		    }
		} catch (JwtException | IllegalArgumentException ex) {
		    // Clear any existing authentication data in the SecurityContext if token parsing or validation fails
		    SecurityContextHolder.clearContext();

		    // Immediately send an HTTP 401 Unauthorized error response to the client
		    response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid or expired JWT");

		    // Stop processing the filter chain so the unauthorized request does not reach the controller
		    return;
		}

		// Continue passing the request and response down the remaining filter chain
		filterChain.doFilter(request, response);

		
	}

}
