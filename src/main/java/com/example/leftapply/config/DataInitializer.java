package com.example.leftapply.config;

import com.example.leftapply.model.User;
import com.example.leftapply.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;

  public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
  }

  @Override
  public void run(String... args) {
    if (userRepository.count() == 0) {
      // Create default users
      User employee = new User();
      employee.setUsername("employee");
      employee.setPassword(passwordEncoder.encode("password"));
      employee.setName("John Employee");
      employee.setRole(User.UserRole.EMPLOYEE);
      userRepository.save(employee);

      User l1Manager = new User();
      l1Manager.setUsername("l1manager");
      l1Manager.setPassword(passwordEncoder.encode("password"));
      l1Manager.setName("Jane L1 Manager");
      l1Manager.setRole(User.UserRole.L1_MANAGER);
      userRepository.save(l1Manager);

      User l2Manager = new User();
      l2Manager.setUsername("l2manager");
      l2Manager.setPassword(passwordEncoder.encode("password"));
      l2Manager.setName("Bob L2 Manager");
      l2Manager.setRole(User.UserRole.L2_MANAGER);
      userRepository.save(l2Manager);

      System.out.println("Default users created:");
      System.out.println("  - employee/password (EMPLOYEE)");
      System.out.println("  - l1manager/password (L1_MANAGER)");
      System.out.println("  - l2manager/password (L2_MANAGER)");
    }
  }
}
