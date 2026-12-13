package com.example.demo.pro.Controller;





import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.pro.Entity.Employe;
import com.example.demo.pro.Service.EmployeService;

@Controller
@RequestMapping("/user")
public class UserDashboardController {

    private final EmployeService employeService;

    public UserDashboardController(EmployeService employeService) {
        this.employeService = employeService;
    }

    @GetMapping("/dashboard")
    public String userDashboard(
            Authentication authentication,
            Model model) {

        // Get logged-in user's email
        String email = authentication.getName();

        // Find the logged-in employee
        Optional<Employe> employee =
                employeService.getEmployeByEmail(email);

        if (employee.isEmpty()) {
            return "redirect:/login?error";
        }

        model.addAttribute("employee", employee.get());
        return "UserDashboard";
    }
 //   .formLogin(form -> form
//          .defaultSuccessUrl("/hi/dashboard", true)
//          .permitAll()
//      )
      //////
}
