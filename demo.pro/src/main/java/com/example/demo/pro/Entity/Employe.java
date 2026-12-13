package com.example.demo.pro.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class Employe {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(nullable=false)
	private String name;
	
	@Column(nullable=false)
	private String email;
	private String password;
	
	@Column(nullable=false)
	private String role;
	@Column(nullable=false)
	private String designation;
	@Column(nullable=false)
	private String department;
	
	public Employe() {	
	}
	
	public Employe(String name, String email, String password, String designation, String department,String role) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.designation = designation;
		this.department = department;
		this.role=role;
	}
	
	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getDesignation() {
		return designation;
	}
	
	public void setDesignation(String designation) {
		this.designation = designation;
	}
	
	public String getDepartment() {
		return department;
	}
	
	public void setDepartment(String department) {
		this.department = department;
	}
	
	@Override
	public String toString() {
		return "Employe [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", designation="
				+ designation + ", department=" + department + "]";
	}
	
	
	

}
