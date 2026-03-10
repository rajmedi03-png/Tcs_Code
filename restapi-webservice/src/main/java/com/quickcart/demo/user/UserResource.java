package com.quickcart.demo.user;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserResource {

	private UserDAO userdao;
	
	public UserResource(UserDAO userdao) {
		this.userdao = userdao;
	}
	
	@GetMapping("/users")
	private UserDAO retrieveUSer(){
		
		return userdao;
		
	}
	
}
