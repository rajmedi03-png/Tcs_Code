package com.practice.jwt.config;

import com.practice.jwt.entity.Student;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.practice.jwt.entity.User;
import com.quickcart.demo.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


@Configuration
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner{

    private final UserRepository userRepository = null;

    @Override
    public void run(String... args) throws Exception {

        // Create demo user if not exists
        if (!userRepository.existsById("prashant.sharma")) {
        	User user = new User();

            user.setUserId("prashant.sharma");
            user.setFirstName("Prashant");
            user.setLastName("Sharma");
            // Parse date from string
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMMM-yyyy");
            LocalDate dob = LocalDate.parse("05-August-1997", formatter);
            user.setDateOfBirth(dob);
            PasswordEncoder passwordEncoder = null;
			// Hash password (default: password = "password")
            user.setPassword(passwordEncoder.encode("password"));
            userRepository.save(user);
        }


        System.out.println("Demo user initialized ✅");
    }
}
