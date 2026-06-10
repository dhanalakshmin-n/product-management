package com.dhana.product_management.controller;

import com.dhana.product_management.dto.*;
import com.dhana.product_management.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(
            AuthService service){
        this.service = service;
    }

    @PostMapping("/register")
    GenericResponse<RegisterResponseDto> register(
            @Valid
            @RequestBody RegisterRequestDto dto){

        RegisterResponseDto response =
                service.register(dto);

        return GenericResponse
                .<RegisterResponseDto>builder()
                .success(true)
                .message("User created.")
                .data(response)
                .build();
    }

    @PostMapping("/login")
    GenericResponse<LoginResponseDto> login(
            @Valid
            @RequestBody LoginRequestDto dto){

        LoginResponseDto response =
                service.login(dto);

        return GenericResponse
                .<LoginResponseDto>builder()
                .success(true)
                .message("Login successful")
                .data(response)
                .build();
    }
}
