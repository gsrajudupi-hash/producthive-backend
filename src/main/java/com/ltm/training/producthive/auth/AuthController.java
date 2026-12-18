package com.ltm.training.producthive.auth;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ltm.training.producthive.auth.dto.AuthResponse;
import com.ltm.training.producthive.auth.dto.LoginRequest;
import com.ltm.training.producthive.auth.dto.RegisterRequest;
import com.ltm.training.producthive.security.JwtBlackListService;

import jakarta.validation.Valid;

/**
 * Author   :rajgs
 * Date     :8 Dec 2026
 * Time     :4:15:09 pm
 * Project  :product-restapi
*/

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	private final AuthService authService;
	private final JwtBlackListService blackListService;

	public AuthController(AuthService authService,JwtBlackListService blackListService) {
		super();
		this.authService = authService;
		this.blackListService = blackListService;
	}
	
	@PostMapping("/register")
    public ResponseEntity<Map<String, String>> register(
            @Valid @RequestBody RegisterRequest request) {

        authService.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of(
                        "message",
                        "User registered successfully"
                ));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(
                authService.login(request));
    }
    
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestHeader("Authorization") String header) {

        String token = header.substring(7);
        blackListService.blacklistToken(token);
        return ResponseEntity.ok("JWT token invalidated successfully");
    }

}
