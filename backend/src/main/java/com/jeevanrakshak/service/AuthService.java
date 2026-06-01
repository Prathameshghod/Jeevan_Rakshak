package com.jeevanrakshak.service;

import com.jeevanrakshak.dto.AuthDtos;
import com.jeevanrakshak.entity.User;
import com.jeevanrakshak.repository.UserRepository;
import com.jeevanrakshak.security.JwtService;
import com.jeevanrakshak.security.UserPrincipal;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        }

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setRole(request.role());
        user.setZone(request.zone());
        userRepository.save(user);

        UserPrincipal principal = new UserPrincipal(user);
        return buildAuthResponse(principal);
    }

    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password()));

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials"));

        return buildAuthResponse(new UserPrincipal(user));
    }

    public AuthDtos.UserResponse getCurrentUser(UserPrincipal principal) {
        User user = principal.getUser();
        return new AuthDtos.UserResponse(user.getId(), user.getEmail(), user.getName(), user.getRole(), user.getZone());
    }

    private AuthDtos.AuthResponse buildAuthResponse(UserPrincipal principal) {
        User user = principal.getUser();
        String token = jwtService.generateToken(principal);
        return new AuthDtos.AuthResponse(token, user.getId(), user.getEmail(), user.getName(), user.getRole(), user.getZone());
    }
}
