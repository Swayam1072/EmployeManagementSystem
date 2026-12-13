package com.example.demo.pro.Service;

import org.springframework.stereotype.Service;

import com.example.demo.pro.Entity.Employe;
import com.example.demo.pro.Entity.Password;
import com.example.demo.pro.Repository.EmployeRepository;

@Service
public class UserService {

	private EmployeRepository emprepo;
	
	public UserService(EmployeRepository emprepo) {
		this.emprepo=emprepo;
	}
	
	public Employe getEmployeeByID(int id) {
		
		Employe obj = emprepo.findById(id).orElseThrow(()
				-> new RuntimeException("USer not found"+id));
		
		return obj;
		
	}
	public String changePassword(int id, Password password) {
		Employe existingEmp = this.getEmployeeByID(id);
		
		if(existingEmp == null) {
			
			return "Employe not found";
		}
		System.out.println("Employee found");
		
		if(!existingEmp.getPassword().equals(password.getOld_password()))
		{
			return "Old password doesnot match";
		}
		System.out.println("Password matches");
		
		existingEmp.setPassword(password.getNew_password());
		emprepo.save(existingEmp);
		
		return "Password changed";
		
	}

	
	
}
