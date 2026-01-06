package com.example.VirtualBookstore.auth.dto;



//LoginRequest.java
import jakarta.validation.constraints.*;

public record LoginRequest(
 @Email @NotBlank String email,
 @NotBlank String password
) {}
