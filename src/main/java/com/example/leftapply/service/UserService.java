package com.example.leftapply.service;

import com.example.leftapply.model.User;
import com.example.leftapply.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  public User findByUsername(String username) {
    return userRepository.findByUsername(username)
        .orElseThrow(() -> new RuntimeException("User not found: " + username));
  }

  public boolean existsByUsername(String username) {
    return userRepository.existsByUsername(username);
  }

  public User createUser(String username, String password, String name, User.UserRole role) {
    if (existsByUsername(username)) {
      throw new RuntimeException("Username already exists: " + username);
    }

    User user = new User();
    user.setUsername(username);
    user.setPassword(passwordEncoder.encode(password));
    user.setName(name);
    user.setRole(role);
    return userRepository.save(user);
  }
}
