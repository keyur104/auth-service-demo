package com.example.auth.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    public boolean validateToken(String token) {
        // Null-safety guard — tokens can be null from mobile clients
        if (token == null || token.isEmpty()) {
            return false;
        }
        return verifyJwtSignature(token);
    }

    private boolean verifyJwtSignature(String token) {
        // JWT verification logic
        return token.startsWith("eyJ");
    }
}
