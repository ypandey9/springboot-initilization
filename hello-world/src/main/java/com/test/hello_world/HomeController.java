package com.test.hello_world;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
	
	@GetMapping("/")
	public String hello(Model model) {
		model.addAttribute("message","Hello world program by Yogesh Pandey!!");
		return "hello";
	}

}
