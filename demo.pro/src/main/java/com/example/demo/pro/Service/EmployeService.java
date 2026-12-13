package com.example.demo.pro.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.pro.Entity.Employe;
import com.example.demo.pro.Repository.EmployeRepository;

@Service
public class EmployeService {
	
	private EmployeRepository emprepo;
	private Employe id;
	private PasswordEncoder passwordencoder;
	
	public EmployeService(EmployeRepository emprepo,PasswordEncoder passwordencoder) {
		
		this.emprepo = emprepo;
		this.passwordencoder=passwordencoder;
		}

	public List<Employe> getAllEmployee() {
		List<Employe> employees = emprepo.findByRole("USER");
		return employees;
		
	}
	
	public Employe getEmployeByID(int id) {
		
		Optional<Employe> obj = emprepo.findById(id);
		
		if(obj.isPresent()) {
			if(obj.get().getRole().equals("ADMIN")) {
				
				return null;
				
			}
			return obj.get();
		}
		return null;
	}
	public Optional<Employe> getEmployeByEmail(String email) {
		
		return emprepo.findByEmail(email);
		
	}
	
//	public Employe addEmploye(Employe emp) {
//		
//		return emprepo.save(emp);
//	}
//	@Autowired
//	private PasswordEncoder passwordEncoder;

	public Employe addEmploye(Employe emp) {

	    String encodedPassword =
	            passwordencoder.encode(emp.getPassword());

	    emp.setPassword(encodedPassword);

	    return emprepo.save(emp);
	}
	public String deleteEmployee(int id) {
			
		Employe emp = this.getEmployeByID(id);
	
		if(emp != null) {
			if(emp.getRole().equals("ADMIN")) {
				return "Employee not deleted";
				
			}
			emprepo.delete(emp);
			
			return "Employe deleted";
		}
		
		return "No employe found";

		
	}
	
	
	public Employe updateEmploye(int id, Employe emp) {

	    Employe existing = emprepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));

	    existing.setName(emp.getName());
	    existing.setEmail(emp.getEmail());
	    existing.setDesignation(emp.getDesignation());
	    existing.setDepartment(emp.getDepartment());

	    return emprepo.save(existing);
	}
//	public Employe updateEmployes(int id, Employe emp) {
//
//	    Employe existingEmp = emprepo.findById(id)
//	            .orElseThrow(() ->
//	                new RuntimeException("Employee not found"));
//
//	    existingEmp.setName(emp.getName());
//	    existingEmp.setEmail(emp.getEmail());
//	    existingEmp.setDesignation(emp.getDesignation());
//	    existingEmp.setDepartment(emp.getDepartment());
//
//	    System.out.println(emprepo.save(existingEmp));
//	    return emprepo.save(existingEmp);
//	}
	
	public Employe updateEmployes(int id, Employe emp) {

	    Employe existingEmp = emprepo.findById(id)
	            .orElseThrow(() ->
	                new RuntimeException("Employee not found"));

	    existingEmp.setName(emp.getName());
	    existingEmp.setEmail(emp.getEmail());
	    existingEmp.setDesignation(emp.getDesignation());
	    existingEmp.setDepartment(emp.getDepartment());

	    return emprepo.save(existingEmp);
	}
	public List<Employe> searchEmployee(String name) {

	    return emprepo.findByNameContainingIgnoreCase(name);

	}
}
