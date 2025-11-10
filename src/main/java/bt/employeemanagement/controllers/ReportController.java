package bt.employeemanagement.controllers;

import bt.employeemanagement.dtos.DeptCountView;
import bt.employeemanagement.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/reports")
public class ReportController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/total-employees")
    @Cacheable(cacheNames = "employeeCountCache")
    public long getTotalEmployeeCount() {
        return employeeService.getEmployeeCount();
    }

    @GetMapping("/employees-by-department")
    public List<DeptCountView> getEmployeeCountByDepartment() {
        return employeeService.getEmployeeCountByDepartment();
    }
}
