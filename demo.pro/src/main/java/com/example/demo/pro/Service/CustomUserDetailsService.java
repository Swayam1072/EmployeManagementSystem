package com.example.demo.pro.Service;



import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.pro.Entity.Employe;
import com.example.demo.pro.Repository.EmployeRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final EmployeRepository repo;

    public CustomUserDetailsService(EmployeRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        Employe emp = repo.findByEmail(email)
                .orElseThrow(() ->
                    new UsernameNotFoundException("Employee not found"));

        return User.withUsername(emp.getEmail())
                .password(emp.getPassword())
                .roles(emp.getRole())
                .build();
    }
}
