package com.example.VirtualBookstore.auth;


import java.util.Set;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.VirtualBookstore.domain.Role;
import com.example.VirtualBookstore.domain.User;
import com.example.VirtualBookstore.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class AuthService {

private final UserRepository userRepo;
private final PasswordEncoder encoder;
private final AuthenticationManager authManager;
private final JwtTokenService jwt;

public AuthService(UserRepository userRepo, PasswordEncoder encoder,
                  AuthenticationManager authManager, JwtTokenService jwt) {
 this.userRepo = userRepo; this.encoder = encoder; this.authManager = authManager; this.jwt = jwt;
}

@Transactional
public void register(String email, String rawPassword, String fullName) {
 if (userRepo.existsByEmail(email)) {
   throw new IllegalArgumentException("Email already registered");
 }
 User u = User.builder()
     .email(email)
     .password(encoder.encode(rawPassword))
     .fullName(fullName)
     .roles(Set.of(new Role(1L, "ROLE_USER"))) // attach ROLE_USER by id
     .enabled(true)
     .build();
 userRepo.save(u);
}

public String login(String email, String password) {
 authManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
 return jwt.generateToken(email);
}
}
