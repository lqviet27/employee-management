package bt.employeemanagement.controllers;

import bt.employeemanagement.dtos.EmployeeDTO;
import bt.employeemanagement.dtos.EmployeeRequest;
import bt.employeemanagement.models.Employee;
import bt.employeemanagement.services.DeparmentService;
import bt.employeemanagement.services.EmployeeService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/employees")
public class EmployeeController {
    private static final Logger logger = LoggerFactory.getLogger(EmployeeController.class);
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

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new EmployeeRequest());
        model.addAttribute("departments", deparmentService.getAllDepartments());
        return "employees/add";
    }

    @PostMapping("/add")
    public String doAdd(@Valid @ModelAttribute("employee") EmployeeRequest employeeRequest, Model model) {
        logger.info("Đang thêm nhân viên: name={}, email={}, departmentId={}",
                employeeRequest.getName(),
                employeeRequest.getEmail(),
                employeeRequest.getDepartmentId());
        try {
            employeeService.createEmployee(
                    employeeRequest.getName(),
                    employeeRequest.getEmail(),
                    employeeRequest.getDepartmentId()
            );
            logger.info("Thêm thành công");
        } catch (Exception e) {
            logger.error("Lỗi khi thêm nhân viên:", employeeRequest.getName(), e);
        }

        return "redirect:/api/employees/all";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/delete/{id}")
    public String doDelete(@PathVariable Integer id) {
        logger.info("Đang xóa nhân viên với id={}", id);
        try {
            employeeService.deleteEmployeeById(id);
            logger.info("Xóa thành công");
        } catch (Exception e) {
            logger.error("Lỗi khi xóa nhân viên với id={}", id, e);
        }
        return "redirect:/api/employees/all";
    }

}
