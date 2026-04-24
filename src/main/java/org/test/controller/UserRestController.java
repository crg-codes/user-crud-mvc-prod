package org.test.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserRestController {

	@RequestMapping("/test")
	public String testMethod()
	{
		return "It works!!";
	}
}
