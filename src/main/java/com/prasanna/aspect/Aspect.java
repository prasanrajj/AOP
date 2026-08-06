package com.prasanna.aspect;

import java.lang.System.Logger;

import org.aopalliance.intercept.Joinpoint;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Before;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@org.aspectj.lang.annotation.Aspect
@Component
public class Aspect {
	private static final org.slf4j.Logger logger = LoggerFactory.getLogger(Aspect.class);
	
	@Before("execution (* com.prasanna.controller.Controller.hiMethod(..))")
	public void logBefore() {
		logger.info("before entering a method");
	}
	
	@Before("execution (* com.prasanna.controller.Controller.hiMethod(..))")//with JoinPoint
	public void logBeforeWithJoinPoint(JoinPoint joinpoint) {
		logger.info("before entering a method, {}", joinpoint.getSignature().getName());
	}
	
	@After("execution (* com.prasanna.controller.Controller.hiMethod(..))")
	public void logAfter() {
		logger.info("after exiting a method");
	}
	
	@After("execution (* com.prasanna.controller.Controller.hiMethod(..))")//with JoinPoint
	public void logAfterWithJoinPoint(JoinPoint joinpoint) {
		logger.info("after exiting a method, {}", joinpoint.getSignature().getName());//placeholder
	}
//												package.Class.allMethods(..)
	@AfterThrowing(pointcut =  "execution (* com.prasanna.controller.Controller.*(..))", throwing = "exx")
	public void logAfterWithJoinPoint(Exception exx) {
		logger.error("some error occured <------> {}", exx.getMessage());
	}
	
	@Around("execution (* com.prasanna.controller.Controller.*(..))")
	public String logAround(ProceedingJoinPoint proceedingJoinPoint) {
		logger.info("entered the {} method", proceedingJoinPoint.getSignature().getName());
		Object obj = null;
		try {
			 obj = proceedingJoinPoint.proceed();
		} catch (Throwable e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		logger.info("exited the {} method", proceedingJoinPoint.getSignature().getName());
		//return type unte type cast the Object accordingly and change the void
		
		return (String) obj;
	}
	
	
	
		
}
