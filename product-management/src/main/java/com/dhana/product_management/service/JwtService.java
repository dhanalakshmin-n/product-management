package com.dhana.product_management.service;

public interface JwtService {

    String generateToken(String username,
    String role);

    String extractUsername(
            String token);

    String extractUserRole(
            String token);

    boolean isTokenValid(
            String token,
            String username);
}
