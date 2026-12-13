

package com.example.demo.pro.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.pro.Entity.Employe;
import com.example.demo.pro.Service.EmployeService;

@Controller
@RequestMapping("/hi")
public class DashboardController {

    private final EmployeService empservice;

    public DashboardController(EmployeService empservice) {
        this.empservice = empservice;
    }

    // Display dashboard
//    @GetMapping("/dashboard")
//    public String dashboard(Model model) {
//
//        List<Employe> employees =
//                empservice.getAllEmployee();
//
//        model.addAttribute("employees", employees);
//        
//        
//
//        return "Dashboard";
//    }

    // Open edit page
    @GetMapping("/dashboard/edit/{id}")
    public String editEmployee(
            @PathVariable int id,
            Model model) {

        Employe emp = empservice.getEmployeByID(id);

        if (emp == null) {
            return "redirect:/dashboard";
        }

        model.addAttribute("employee", emp);

        return "EditEmployees";
    }

    // Save updated employee
    @PostMapping("/dashboard/update/{id}")
    public String updateEmployee(
            @PathVariable int id,
            @ModelAttribute("employee") Employe emp) {

        empservice.updateEmploye(id, emp);

        return "redirect:/hi/dashboard"; 
    }
//    @PutMapping("/dashboard/update/{id}")
//    public String updateEmployee(
//            @PathVariable int id,
//            @ModelAttribute("employee") Employe emp) {
//
//        empservice.updateEmploye(id, emp);
//
//        return "redirect:/hi/dashboard";
//    }
 // Open Add Employee page
    @GetMapping("/dashboard/add")
    public String showAddForm(Model model) {

        model.addAttribute("employee", new Employe());

        return "ADD";
    }

    // Save new employee in database
    @PostMapping("/dashboard/add")
    public String addEmployee(
            @ModelAttribute("employee") Employe emp) {

        empservice.addEmploye(emp);

        return "redirect:/hi/dashboard";
    }
    @GetMapping("/dashboard")
    public String dashboard(
            @RequestParam(required = false) String keyword,
            Model model) {

        List<Employe> employees;

        if (keyword == null || keyword.trim().isEmpty()) {
            employees = empservice.getAllEmployee();
        } else {
            employees = empservice.searchEmployee(keyword);
        }

        model.addAttribute("employees", employees); // This line sends the employee list from your Java Controller to your Thymeleaf HTML page.
        model.addAttribute("keyword", keyword);  // it sends the search text from controller to hml page and specify that only show data which is search

        return "Dashboard";
    }
    
    
    @PostMapping("/dashboard/delete/{id}")
	public String deleteEmploye(@PathVariable int id) {
		
		empservice.deleteEmployee(id);
		
		return "redirect:/hi/dashboard";
		
	}
    @GetMapping("dashboard/view/{id}")
    public String view(@PathVariable int id, Model model) {
    	
    	Employe emp = empservice.getEmployeByID(id);
    	
    	if(emp == null) {
    		
    		return "redirect:/hi/dashboard";
    	}
    	
    	model.addAttribute("employee",emp);
    	
		return "EmpDetails";
    	
    }
}


