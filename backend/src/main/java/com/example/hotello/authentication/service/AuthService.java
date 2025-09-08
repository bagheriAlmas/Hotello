package com.example.hotello.authentication.service;

import com.example.hotello.authentication.entity.AppUser;
import com.example.hotello.authentication.entity.dto.LoginRequest;
import com.example.hotello.authentication.entity.dto.AuthenticationResponse;
import com.example.hotello.authentication.entity.dto.RegisterRequest;
import com.example.hotello.authentication.entity.enums.Role;
import com.example.hotello.authentication.repository.AppUserRepository;
import com.example.hotello.common.exception.UsernameAlreadyExistsException;
import com.example.hotello.common.exception.UsernameNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final JwtService jwtService;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(RegisterRequest request) {
        if (appUserRepository.findByUsername(request.username()).isPresent())
            throw new UsernameAlreadyExistsException();

        final var user = AppUser.of(request.username(), passwordEncoder.encode(request.password()), Role.USER);
        appUserRepository.save(user);

        final var token = jwtService.generateToken(user);
        return new AuthenticationResponse(token);
    }

    public AuthenticationResponse authenticate(LoginRequest request) {
        var user = appUserRepository.findByUsername(request.username()).orElseThrow(UsernameNotFoundException::new);

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(), request.password()));

        var token = jwtService.generateToken(user);
        return new AuthenticationResponse(token);
    }

}
