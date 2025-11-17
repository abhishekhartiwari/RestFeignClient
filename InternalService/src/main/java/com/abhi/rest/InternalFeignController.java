package com.abhi.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@EnableFeignClients
@RequestMapping("/demo")
public class InternalFeignController {
	
	@Autowired
	FeignServiceUtil feignUtil;
	
	@GetMapping("/user-name")
	public String getUserName() {
		return feignUtil.getName();
	}
	
	@GetMapping("/user-address")
	public String getUserAddress() {
		return feignUtil.getAddress();
	}
	
	

}
