package com.test.hello_world;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CountryController {

	@GetMapping("/select")
	public String showForm(Model model) {
		model.addAttribute("countries", new String[] {"India", "USA", "UK", "Germany", "Canada"});
		return "select";
	}
	
	 @PostMapping("/result")
	  public String handleForm(@RequestParam("country") String selectedCountry, Model model) {
	    model.addAttribute("selectedCountry", selectedCountry);
	    return "result";
	  }
	 
	 @GetMapping("/country-form")
	 public String showCountryForm(Model model) {
		 model.addAttribute("countries", new String[]{"India", "USA", "UK", "Germany", "Canada"});
		 return "country-form";
	 }
	 
	 @PostMapping("/submit-country")
	 public String handelCountry(@RequestParam("country") String country,Model model) {
		 model.addAttribute("selectedCountry", country);
		 return "submit-country";
	 }
	 
	 @GetMapping("/multi-select")
	 public String showMultiSelectForm(Model model) {
		 model.addAttribute("countries", new String[] {"India", "USA", "UK", "Germany", "Canada"});
		 return "multi-select";
	 }
	 
	 @PostMapping("/show-selected")
	 public String showSelected(@RequestParam(value="countries",required=false) List<String> selectedCountries,Model model) {
		 
		 if(selectedCountries==null) {
			 selectedCountries=List.of();
		 }
		 
		 model.addAttribute("selectedCountries", selectedCountries);
		 model.addAttribute("count", selectedCountries.size());
		 
		 return "selected-multi-countries";
	 }
}
	