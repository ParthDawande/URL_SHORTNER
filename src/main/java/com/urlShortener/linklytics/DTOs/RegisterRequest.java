package com.urlShortener.linklytics.DTOs;

import jakarta.persistence.SecondaryTable;
import lombok.Data;

import java.util.Set;

@Data
public class RegisterRequest {
    private String username;
    private String email;
    private Set<String> roles;
    private String password;
}
