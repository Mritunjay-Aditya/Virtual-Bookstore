package com.example.VirtualBookstore.auth.dto;


//RegisterRequest.java
import jakarta.validation.constraints.*;

public record RegisterRequest(
 @Email @NotBlank String email,
 @NotBlank @Size(min = 6) String password,
 @NotBlank String fullName
) {}
