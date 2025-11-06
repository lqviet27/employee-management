package bt.employeemanagement.controllers;

import bt.employeemanagement.dtos.EmployeeDTO;
import bt.employeemanagement.dtos.EmployeeRequest;
import bt.employeemanagement.models.Employee;
import bt.employeemanagement.services.DeparmentService;
import bt.employeemanagement.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private DeparmentService deparmentService;

    @GetMapping("/all")
    public String list(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employees/list";
    }

    @GetMapping("/search")
    public String doSearch(@RequestParam(required = false) String name,
                           @RequestParam(required = false) String departmentName,
                           Model model) {
        model.addAttribute("name", name);
        model.addAttribute("departmentName", departmentName);

        boolean noName = (name == null || name.isBlank());
        boolean noDept = (departmentName == null || departmentName.isBlank());

        if (noName && noDept) {
            model.addAttribute("results", null);
            return "employees/search";
        }

        var results = employeeService.findByNameOrDepartment(name, departmentName);
        model.addAttribute("results", results);
        return "employees/search";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new EmployeeRequest());
        model.addAttribute("departments", deparmentService.getAllDepartments());
        return "employees/add";
    }

    @PostMapping("/add")
    public String doAdd(@Valid @ModelAttribute("employee") EmployeeRequest employeeRequest, Model model) {
        employeeService.createEmployee(
                employeeRequest.getName(),
                employeeRequest.getEmail(),
                employeeRequest.getDepartmentId()
        );
        return "redirect:/api/employees/all";
    }


}
