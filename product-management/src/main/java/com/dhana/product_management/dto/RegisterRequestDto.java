package com.dhana.product_management.dto;

import com.dhana.product_management.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RegisterRequestDto {

    @NotBlank(
            message = "username is required")
    private String username;

    @Email(
            message = "Invalid email"
    )
    private String email;

    @NotBlank(
            message = "password is required")
    private String password;

    @NotNull(
            message = "role cannot be null"
    )
    private Role role;
}
