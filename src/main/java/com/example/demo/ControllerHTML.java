package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class ControllerHTML {
	@RequestMapping("/sampleHtml")
	public String display()
	{
		return "Sample";
	}
	@RequestMapping("/mvc2")
	public String display2(Model model)
	{
		model.addAttribute("name", "James");
		return "Second";
	}
}
