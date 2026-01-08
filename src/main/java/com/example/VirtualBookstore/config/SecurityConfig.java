package com.example.VirtualBookstore.config;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.example.VirtualBookstore.auth.JwtTokenService;
import com.example.VirtualBookstore.repository.UserRepository;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // <-- enables @PreAuthorize on methods
public class SecurityConfig {

  private final UserRepository userRepository;
  private final JwtTokenService jwtTokenService;

  public SecurityConfig(UserRepository userRepository, JwtTokenService jwtTokenService) {
    this.userRepository = userRepository;
    this.jwtTokenService = jwtTokenService;
  }

  @Bean
  public UserDetailsService userDetailsService() {
    return username -> userRepository.findByEmail(username)
        .map(u -> {
          String[] authorities = (u.getRoles() == null ? java.util.Set.<com.example.VirtualBookstore.domain.Role>of() : u.getRoles())
              .stream()
              .map(r -> r.getName())
              .toArray(String[]::new);

          return User.withUsername(u.getEmail())
              .password(u.getPassword())
              .disabled(!u.isEnabled())
              .authorities(authorities)
              .build();
        })
        .orElseThrow(() -> new UsernameNotFoundException("User not found"));
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationManager authenticationManager(UserDetailsService uds, PasswordEncoder encoder) {
    DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
    provider.setUserDetailsService(uds);
    provider.setPasswordEncoder(encoder);
    return new ProviderManager(provider);
  }

  @Bean
  public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
      .csrf(csrf -> csrf.disable())
      .authorizeHttpRequests(auth -> auth
        .requestMatchers(
            "/api/auth/**",        // register / login
            "/v3/api-docs/**",     // OpenAPI JSON
            "/swagger-ui/**",      // Swagger UI assets
            "/swagger-ui.html"     // legacy entry
        ).permitAll()
        .requestMatchers("/api/admin/**").hasRole("ADMIN")
        .anyRequest().authenticated()
      )
      .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
      .httpBasic(Customizer.withDefaults());

    // Add JWT filter before UsernamePasswordAuthenticationFilter
    http.addFilterBefore(new JwtAuthFilter(jwtTokenService, userDetailsService()),
        UsernamePasswordAuthenticationFilter.class);

    return http.build();
  }
}
