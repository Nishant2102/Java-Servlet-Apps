package com.springboot.boot.bootProject1.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import com.springboot.boot.bootProject1.entity.Users;

@Configuration
public class AppConfigurator {
	
	@Bean
	@Primary
	public Users ObjUser() {
		Users objUser = new Users();
		objUser.setPassword(System.getenv("DEMO_PASSWORD"));
		objUser.setUsername("cdac");
		return objUser;
	}
}
