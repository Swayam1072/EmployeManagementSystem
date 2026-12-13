package com.example.demo.pro.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.pro.Entity.Employe;

public interface EmployeRepository extends JpaRepository<Employe,Integer> {
	
	
	public List<Employe> findByRole(String role);

    Optional<Employe> findByEmail(String email);
    
    List<Employe> findByNameContainingIgnoreCase(String name);

}


