package bt.employeemanagement.controllers;

import bt.employeemanagement.dtos.EmployeeDTO;
import bt.employeemanagement.dtos.EmployeeRequest;
import bt.employeemanagement.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/all")
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        List<EmployeeDTO> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok().body(employees);
    }

    @GetMapping("/search")
    public ResponseEntity<List<EmployeeDTO>> findByNameOrDepartment(
            @RequestParam("name") String name,
            @RequestParam("departmentName") String departmentName) {
        List<EmployeeDTO> employees = employeeService.findByNameOrDepartment(name, departmentName);
        return ResponseEntity.ok().body(employees);
    }

    @PostMapping("/create")
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody EmployeeRequest request) {
        EmployeeDTO employeeDTO = employeeService.createEmployee(request.getName(), request.getEmail(), request.getDepartmentId());
        return ResponseEntity.ok().body(employeeDTO);
    }
}
