package com.springboot.boot.bootProject1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
		"com.springboot.boot.bootProject1.Controller",
		"com.springboot.boot.bootProject1.Dao",
		"com.springboot.boot.bootProject1.services",
		"com.springboot.boot.bootProject1.aop"
})
@EnableAspectJAutoProxy
@EntityScan(basePackages = {"com.springboot.boot.bootProject1.entity"})
@EnableJpaRepositories(basePackages = {"com.springboot.boot.bootProject1.repository"})
public class BootProject1Application {

	public static void main(String[] args) {
		SpringApplication.run(BootProject1Application.class, args);
	}

}
