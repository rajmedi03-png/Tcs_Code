//
//  package com.quickcart.demo.config;
//  
//  import org.springframework.boot.CommandLineRunner; import
//  org.springframework.stereotype.Component; import
//  org.springframework.security.crypto.password.PasswordEncoder;
//  
//  import com.quickcart.demo.entity.User; import
//  com.quickcart.demo.repository.UserRepository;
//  
//  @Component public class DataInitializer implements CommandLineRunner {
//  
//  private final UserRepository userRepository; private final PasswordEncoder
//  encoder;
//  
//  public DataInitializer(UserRepository userRepository, PasswordEncoder
//  encoder) { this.userRepository = userRepository; this.encoder = encoder; }
//  
//  @Override public void run(String... args) {
//  
//  if (!userRepository.existsById("admin")) {
//  
//  User user = new User(); user.setUserId("prashant.sharma@gmail.com");
//  user.setPassword(encoder.encode("{noop}Password")); user.setFirstName("Admin");
//  user.setLastName("User");
//  
//  userRepository.save(user); } } }
// 