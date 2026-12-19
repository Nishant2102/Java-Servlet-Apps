package com.springboot.boot.bootProject1.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoginAspect {
	@Before("execution(public * com.springboot.boot.bootProject1.services.UsersService.authenticateUser(..))")
	public void auditUserLogin(JoinPoint point) {
		System.err.println("The user is trying to login");
	}
	
	@After("execution(public * com.springboot.boot.bootProject1.services.UsersService.authenticateUser(..))")
	public void auditUserLoginCompleted(JoinPoint point) {
		System.err.println("The user is trying after login");
	}
	
	@AfterThrowing(throwing="authException",pointcut = "execution(public * com.springboot.boot.bootProject1.services.UsersService.authenticateUser(..))")
	public void handleLoginException(JoinPoint point, Throwable authException) {
		System.err.println(authException);
	}
}
