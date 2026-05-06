package com.quickcart.demo.controller;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.quickcart.demo.dto.JwtResponse;
import com.quickcart.demo.dto.LoginRequest;
import com.quickcart.demo.security.JwtService;

	@RestController
	@RequestMapping("/auth")
	public class AuthController {

	    private final JwtService jwtService;
	    private final AuthenticationManager authenticationManager;

	    public AuthController(JwtService jwtService,
	                          AuthenticationManager authenticationManager) {
	        this.jwtService = jwtService;
	        this.authenticationManager = authenticationManager;
	    }

	    @PostMapping("/login")
	    public JwtResponse login(@RequestBody LoginRequest request) {

	        authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                        request.getUserId(),
	                        request.getPassword()
	                )
	        );

	        String token = jwtService.generateToken(request.getUserId());

	        return new JwtResponse(token);
	    
	}
}
