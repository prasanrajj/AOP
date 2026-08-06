package com.prasanna.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prasannaException.CustomException;

@RestController
public class Controller {
	
	@GetMapping("/hi")
	public String hiMethod() {
		return "Actual Method Call";
	}
	
	@GetMapping("/ex")
	public String exceptionMethod() {
		throw new CustomException("sorry not working");
	}
	
	@GetMapping("/around")
	public String aroundMethod() {
		return "Around Method Call";
	}
}
