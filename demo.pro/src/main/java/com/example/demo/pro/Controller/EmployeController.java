package com.example.demo.pro.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.pro.Entity.Employe;
import com.example.demo.pro.Entity.Password;
import com.example.demo.pro.Service.UserService;

@RestController
@RequestMapping("api/user")
public class EmployeController {
	
	public UserService userservice;
	
	public EmployeController(UserService userservice) {
		this.userservice=userservice;
	}
	
	
	@GetMapping("/{id}")
	public Employe profile(@PathVariable int id) {
		
		return userservice.getEmployeeByID(id);
		
	}

	@GetMapping("/password/{id}")
	public String profiles(@PathVariable int id,@RequestBody Password password) {
		return userservice.changePassword(id, password);
	
	}
}
