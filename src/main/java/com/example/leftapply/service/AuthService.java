package com.example.leftapply.service;

import com.example.leftapply.dto.LoginRequest;
import com.example.leftapply.dto.LoginResponse;
import com.example.leftapply.model.User;
import com.example.leftapply.security.JwtTokenProvider;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  private final UserService userService;
  private final PasswordEncoder passwordEncoder;
  private final JwtTokenProvider tokenProvider;

  public AuthService(
      UserService userService,
      PasswordEncoder passwordEncoder,
      JwtTokenProvider tokenProvider) {
    this.userService = userService;
    this.passwordEncoder = passwordEncoder;
    this.tokenProvider = tokenProvider;
  }

  public LoginResponse login(LoginRequest request) {
    User user = userService.findByUsername(request.getUsername());

    if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
      throw new RuntimeException("Invalid username or password");
    }

    String token = tokenProvider.generateToken(user.getUsername(), user.getRole().name());

    return new LoginResponse(
        token,
        user.getUsername(),
        user.getName(),
        user.getRole().name());
  }
}
