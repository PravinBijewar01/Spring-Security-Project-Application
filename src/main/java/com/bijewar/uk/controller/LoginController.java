package com.bijewar.uk.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bijewar.uk.entity.User;
import com.bijewar.uk.repository.UserRepository;

@Controller
public class LoginController {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	    @GetMapping("/login")
	    public String login(@RequestParam(value = "error", required = false) String error,Model model) {
	    	
	    	  if (error != null) {
	    	        model.addAttribute("errorMsg", "Username and password do not match");
	    	    }
	    	
	        return "login";
	    }
	    
	    @GetMapping("/register")
	    public String register() {
	        //model.addAttribute("user", new User());
	        return "register";
	    }
	   
	    @PostMapping("/register")
	    public String registerUser(@RequestParam String username,@RequestParam String password,Model model) {
			
	    	if(userRepository.findByUsername(username).isPresent()) {
			    model.addAttribute("error", "user is already present");
	    		return "register";	
			}
				User user=new User();
				user.setUsername(username);
				user.setPassword(passwordEncoder.encode(password));
				user.setRole("ROLE_USER");
				userRepository.save(user);
				
				return "redirect:/login";
			
	    	
	    }
	    
	    @GetMapping("/home")
	    public String homepage(Principal principal, Model model) {
	    	model.addAttribute("userName",principal.getName());
	        return "home";
	    }
	    
	    @GetMapping("/403")
	    public String accessDenied() {
	        return "403"; // 403.html
	    }

}
