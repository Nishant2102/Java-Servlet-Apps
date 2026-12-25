package com.springboot.boot.bootProject1.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsersController {

	@PostMapping("/authenticate")
	public boolean authenticate(@RequestParam("username")String userName, @RequestParam("password")String password) {
		if(userName.equals("cdac") && password.equals(System.getenv("DEMO_PASSWORD"))){
			return true;
		}
		else {
			return false;
		}
	}
	
	
	
}
