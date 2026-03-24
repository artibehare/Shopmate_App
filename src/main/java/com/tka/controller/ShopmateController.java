package com.tka.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.tka.model.User;

@Controller
public class ShopmateController {
	
	@GetMapping("/")
	public String getIndexPage() {
		return "index.jsp"; // ViewResolver -->
	}

	@GetMapping("/home-page")
	public String getHomePage() {
		return "home";
	}

	@GetMapping("/login-page")
	public String getLoginPage() {
		return "login";
	}

	@GetMapping("/register-page")
	public String getRegisterPage() {
		return "register";
	}

	@GetMapping("/logout")
	public String logout() {
	    return "login";
	}
}


