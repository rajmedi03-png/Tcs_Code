package com.practice.jwt.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.practice.jwt.dto.JwtResponse;
import com.practice.jwt.dto.LoginRequest;
import com.practice.jwt.security.JwtService;


@RestController
@RequiredArgsConstructor

public class AuthController {


	private final JwtService jwtService;
	private final AuthenticationManager authenticationManager;
	private AuthController (AuthenticationManager authenticationManager, JwtService jwtService) {
		this.jwtService = jwtService;
		this.authenticationManager = authenticationManager;
	}
	
	@PostMapping("/auth/login")
    public JwtResponse login(@RequestBody LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                		request.getUserId(),
                        request.getPassword()
                )
        );
        
        String token = jwtService.generateToken(request.getUserId());

        return new JwtResponse(token);	
	
}}
