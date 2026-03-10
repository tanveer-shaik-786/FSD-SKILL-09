package com.example.demo2;
import org.springframework.web.bind.annotation.*;
@RestController

public class Hello_Controller {
	@GetMapping("/")
	public String home() {
		return "This is a Home page";
	}
	
	@GetMapping("/cse")
	public String cse() {
		return "CSE Deparment";
	}
	
	@GetMapping("/myurl")
	public String myURL(){
		return "This is my URL page. My Name is Tanveer Shaik";
	}
	
}
