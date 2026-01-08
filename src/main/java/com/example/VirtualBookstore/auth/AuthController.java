package com.example.VirtualBookstore.auth;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.VirtualBookstore.auth.dto.LoginRequest;
import com.example.VirtualBookstore.auth.dto.RegisterRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService authService;

	public AuthController(AuthService authService) {
		this.authService = authService;
	}

	@PostMapping("/register")
	public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
		authService.register(req.email(), req.password(), req.fullName());
// return ResponseEntity.ok().build();

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(java.util.Map.of("message", "User created", "email", req.email()));

	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
		String token = authService.login(req.email(), req.password());
		return ResponseEntity.ok().body(java.util.Map.of("token", token));
	}
}
