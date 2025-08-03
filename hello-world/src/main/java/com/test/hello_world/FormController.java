package com.test.hello_world;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FormController {

	@GetMapping("/form")
	public String showForm(Model model) {
		return "form";
	}
	
	@PostMapping("/result2")
	public String handelCheckRadioForm(@RequestParam("gender") String gender,
			@RequestParam(value="skills",required=false) List<String> skills,
			Model model) {
		model.addAttribute("gender", gender);
		model.addAttribute("skills", skills);
		return "result2";
	}
}
