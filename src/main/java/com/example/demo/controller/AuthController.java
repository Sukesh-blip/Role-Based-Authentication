package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.entity.Users;
import com.example.demo.service.AuthService;

@Controller
@ResponseBody
public class AuthController {
	
	@Autowired
	AuthService authServ;
	
	@PostMapping("/verify")
	public String verify(@RequestParam String name, @RequestParam String password) {
		Users user = authServ.verify(name);
		String uName = user.getName();
		String uPwd = user.getPassword();
		if(uName.equals(name) && uPwd.equals(password)) {
			String role = user.getRole();
			if(role.equals("admin")) {
				return "Welcome Admin";
			} else {
				return "Welcome User";
			}
		} else {
			return "Invalid credentials";
		}
	}
}
