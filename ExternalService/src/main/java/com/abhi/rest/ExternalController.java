package com.abhi.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class ExternalController {

	@GetMapping("/name")
	public String getName() {
		return "Abhishek Tiwari";
	}
	
	@GetMapping("/address")
	public String getAddress() {
		return "Bendow, Allahabad";
	}
}

