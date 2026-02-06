package com.bijewar.uk.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/")
public class AdminController {
	
	@GetMapping("/index")
	public String index(Principal principal, Model model) {
		model.addAttribute("userName","ADMIN : "+principal.getName());
		
		return "adminhome";
	}

}
