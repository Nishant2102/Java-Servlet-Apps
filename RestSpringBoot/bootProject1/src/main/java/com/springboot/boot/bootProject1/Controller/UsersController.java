package com.springboot.boot.bootProject1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.boot.bootProject1.services.UsersService;

@RestController
public class UsersController {
	
	@Autowired
	private UsersService usersService;
	
	@PostMapping("/authenticate")
	public boolean authenticate(@RequestParam("username")String userName, @RequestParam("password")String password) {
		if(usersService.authenticateUser(userName, password)){
			return true;
		}
		else {
			return false;
		}
	}
	
	@GetMapping("/welcome")
	public String welcome() {
	    return "Welcome";
	}
	
}
