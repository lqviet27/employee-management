package bt.employeemanagement.controllers;

import bt.employeemanagement.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reports")
public class ReportWebController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/statistics")
    public String statistics(Model model) {
        model.addAttribute("totalEmployees", employeeService.getEmployeeCount());
        model.addAttribute("employeesByDepartment", employeeService.getEmployeeCountByDepartment());
        return "employees/statistics";
    }
}
