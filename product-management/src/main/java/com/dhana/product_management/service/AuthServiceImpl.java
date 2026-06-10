package com.dhana.product_management.service;

import com.dhana.product_management.dto.LoginRequestDto;
import com.dhana.product_management.dto.LoginResponseDto;
import com.dhana.product_management.dto.RegisterRequestDto;
import com.dhana.product_management.dto.RegisterResponseDto;
import com.dhana.product_management.entity.User;
import com.dhana.product_management.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl
    implements AuthService{

    private final UserRepository repository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;


    public AuthServiceImpl(
            UserRepository repository,
            BCryptPasswordEncoder passwordEncoder,
            JwtService jwtservice){
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtservice;
    }


    @Override
    public RegisterResponseDto register(RegisterRequestDto dto) {

        if(repository.existsByUsername(
                dto.getUsername())){
            throw new RuntimeException
                    ("username already exists");
        }

        if(repository.existsByEmail(
                dto.getEmail())){
            throw new RuntimeException
                    ("email already exists");
        }

        User user =
                User.builder()
                        .username(dto.getUsername())
                        .email(dto.getEmail())
                        .password(passwordEncoder.encode(dto.getPassword()))
                        .role(dto.getRole())
                        .build();

        User saved =
                repository.save(user);

        return RegisterResponseDto
                .builder()
                .id(saved.getId())
                .username(saved.getUsername())
                .email(saved.getEmail())
                .role(saved.getRole())
                .build();
    }

    @Override
    public LoginResponseDto login(LoginRequestDto dto) {

        User user =
                repository.findByUsername(dto
                        .getUsername())
                        .orElseThrow(
                                ()-> new RuntimeException
                                        ("Invalid username or password"));

        boolean matches =
                passwordEncoder.matches(
                        dto.getPassword(),user.getPassword());

        if(!matches){
            throw new RuntimeException(
                    "Invalid username or password");
        }

        String token =
                jwtService.generateToken(
                        user.getUsername(),
                        user.getRole().name());
        return LoginResponseDto
                .builder()
                .token(token)
                .build();
    }
}
