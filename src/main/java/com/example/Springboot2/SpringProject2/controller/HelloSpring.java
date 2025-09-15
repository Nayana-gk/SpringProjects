package com.example.Springboot2.SpringProject2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloSpring
{
	@GetMapping(value="/hii")
	public String hello()
	{
		return" hello Springboot";
	}

}
