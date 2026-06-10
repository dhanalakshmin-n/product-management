package com.dhana.product_management.dto;

import com.dhana.product_management.enums.Role;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterResponseDto {

    private Long id;

    private String username;

    private String email;

    private Role role;
}
