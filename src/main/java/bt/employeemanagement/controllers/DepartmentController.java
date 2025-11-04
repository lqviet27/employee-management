package bt.employeemanagement.controllers;

import bt.employeemanagement.dtos.DepartmentDTO;
import bt.employeemanagement.services.DeparmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private DeparmentService deparmentService;
    public DepartmentController(DeparmentService deparmentService) {
        this.deparmentService = deparmentService;
    }
    @PostMapping("/create")
    public ResponseEntity<DepartmentDTO> createDepartment(@RequestParam String name) {
        return ResponseEntity.ok().body(deparmentService.createDepartment(name));
    }
}
