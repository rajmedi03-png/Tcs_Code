package com.quickcart.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.quickcart.demo.security.CustomUserDetailsService;
import com.quickcart.demo.security.JwtService;


@Configuration

public class SecurityConfig {

	private final JwtService jwtService;
	private final CustomUserDetailsService userDetailsService;
	
	 public SecurityConfig(JwtService jwtService,
             	CustomUserDetailsService customUserDetailsService) {
				this.jwtService = jwtService;
				this.userDetailsService = customUserDetailsService;
				}

	     // fields + constructor

	     @Bean
	     SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	         // Configure your static resources with public access
	         http.authorizeHttpRequests(auth ->
	                 auth.requestMatchers("/h2-console", "/api/authenticate/*","/swagger-ui/","/v3/api-docs/","/actuator/health/*")
	                 .permitAll().requestMatchers(HttpMethod.OPTIONS).permitAll().anyRequest().authenticated());
	         http.cors(c->c.disable());
	         http.csrf(c->c.disable());

	         http.httpBasic(Customizer.withDefaults());
	         http.formLogin(Customizer.withDefaults());
	         http.sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
	        // http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

	         return http.build();
	     }

	     @Bean
	     public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
	         return config.getAuthenticationManager();
	     }

	 }
