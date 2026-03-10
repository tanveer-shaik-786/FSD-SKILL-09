package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class Demo_Controller {
	@GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot";
    }

	@GetMapping("/greet")
	public String greet(@RequestParam String name) {
	    return "Hello " + name;
	}

	@GetMapping("/square/{number}")
	public int square(@PathVariable int number) {
	    return number * number;
	}
	
	@GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return a + b;
    }

}
