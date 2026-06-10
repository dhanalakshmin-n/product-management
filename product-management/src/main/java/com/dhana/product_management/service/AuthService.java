package com.dhana.product_management.service;

import com.dhana.product_management.dto.LoginRequestDto;
import com.dhana.product_management.dto.LoginResponseDto;
import com.dhana.product_management.dto.RegisterRequestDto;
import com.dhana.product_management.dto.RegisterResponseDto;

public interface AuthService {
   RegisterResponseDto register(
           RegisterRequestDto dto);

   LoginResponseDto login(
           LoginRequestDto dto);
}
