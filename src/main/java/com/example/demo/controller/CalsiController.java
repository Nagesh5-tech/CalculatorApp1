package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.example.demo.Service.CalsiService;
@Controller
@RequestMapping("/api")
public class CalsiController {
	
	
	
	CalsiService ref;

	public CalsiController(CalsiService ref) {
		super();
		this.ref = ref;
	}
	
	

	@GetMapping("/")
	public String get() {
		return "index";
	}
	
	@GetMapping("/calculate")
	public String getPage(@RequestParam int a,@RequestParam  int b,Model m) {
		int e=ref.add(a, b);
		int f=ref.subtract(a, b);
		int g=ref.multiplication(a, b);
		int h=ref.division(a, b);
		m.addAttribute("sum",e);
		m.addAttribute("minus",f);
		m.addAttribute("multiply",g);
		m.addAttribute("division",h);
		return "result";
	}
	
	
	

}
