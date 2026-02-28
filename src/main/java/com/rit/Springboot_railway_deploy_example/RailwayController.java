package com.rit.Springboot_railway_deploy_example;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RailwayController {
	
	@RequestMapping("/test")
	public String test()
	{
		return"this is railway test";
	}
	
	@RequestMapping("/rail")
	public String test2()
	{
		return"hello railway";
		
	}
	
	@RequestMapping("/way")
	public String test3() {
		return "this is the way testing";
	}
	

}
