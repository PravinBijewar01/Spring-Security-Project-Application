package com.bijewar.uk.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/user/")
public class UserController {

	@GetMapping("/index")
	public String index(Principal principal, Model model) {
		model.addAttribute("userName","USER : "+principal.getName());
		
		return "userhome";
	}
}
