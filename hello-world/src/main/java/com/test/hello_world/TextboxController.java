package com.test.hello_world;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class TextboxController {

	@GetMapping("/input")
	public String showInputForm() {
		return "input";
	}
	
	@PostMapping("/display")
	public String DisplayName(@RequestParam("username") String username,Model model) {
		model.addAttribute("username", username);
		return "display";
	}
}
