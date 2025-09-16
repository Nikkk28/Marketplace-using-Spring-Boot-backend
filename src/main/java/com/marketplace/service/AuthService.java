package com.marketplace.service;

import com.marketplace.dto.UserDto;
import com.marketplace.dto.auth.LoginRequest;
import com.marketplace.dto.auth.LoginResponse;
import com.marketplace.dto.auth.RegisterRequest;
import com.marketplace.entity.User;
import com.marketplace.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class AuthService {

    @Autowired
    private UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    public UUID register(RegisterRequest request) {
        if (userService.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setName(request.getName());

        User savedUser = userService.save(user);
        return savedUser.getId();
    }

    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        User user = userService.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String accessToken = tokenProvider.generateAccessToken(user.getId(), user.getRole().name());
        String refreshToken = tokenProvider.generateRefreshToken(user.getId());

        // Store refresh token in Redis with expiration
        redisTemplate.opsForValue().set(
                "refresh_token:" + user.getId().toString(),
                refreshToken,
                7, TimeUnit.DAYS
        );

        UserDto userDto = new UserDto(user.getId(), user.getEmail(), user.getName(), user.getRole());
        return new LoginResponse(accessToken, refreshToken, userDto);
    }

    public String refreshAccessToken(String refreshToken) {
        if (!tokenProvider.validateToken(refreshToken)) {
            throw new RuntimeException("Invalid refresh token");
        }

        UUID userId = tokenProvider.getUserIdFromToken(refreshToken);
        String storedToken = redisTemplate.opsForValue().get("refresh_token:" + userId.toString());

        if (storedToken == null || !storedToken.equals(refreshToken)) {
            throw new RuntimeException("Refresh token not found or invalid");
        }

        User user = userService.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate new tokens
        String newAccessToken = tokenProvider.generateAccessToken(user.getId(), user.getRole().name());
        String newRefreshToken = tokenProvider.generateRefreshToken(user.getId());

        // Update refresh token in Redis
        redisTemplate.opsForValue().set(
                "refresh_token:" + userId.toString(),
                newRefreshToken,
                7, TimeUnit.DAYS
        );

        return newAccessToken;
    }

    public void logout(UUID userId) {
        redisTemplate.delete("refresh_token:" + userId.toString());
    }
}
