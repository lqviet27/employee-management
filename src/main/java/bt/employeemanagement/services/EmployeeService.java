package bt.employeemanagement.services;

import bt.employeemanagement.dtos.EmployeeDTO;
import bt.employeemanagement.models.Department;
import bt.employeemanagement.models.Employee;
import bt.employeemanagement.repositories.EmployeeRepository;
import bt.employeemanagement.utils.UtilityService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private EmployeeRepository employeeRepository;
    private UtilityService utilityService;
    private ModelMapper modelMapper;

    private DeparmentService deparmentService;

    public EmployeeService(EmployeeRepository employeeRepository,
                           UtilityService utilityService,
                           ModelMapper modelMapper,
                           DeparmentService deparmentService
    ) {
        this.employeeRepository = employeeRepository;
        this.utilityService = utilityService;
        this.modelMapper = modelMapper;
        this.deparmentService = deparmentService;
    }

    public EmployeeDTO createEmployee(String name, String email, Integer departmentId) {
        Department department = deparmentService.getDepartmentById(departmentId);
        Employee employee = employeeRepository.save(new Employee(name, email));
        employee.setDepartment(department);
        employee.setEmployeeCode(utilityService.autoGenerateEmployeeCode(employee.getId()));
        employeeRepository.save(employee);
        return modelMapper.map(employee, EmployeeDTO.class);
    }

    public List<EmployeeDTO> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeDTO> employeeDTOs = new ArrayList<>();
        for (Employee employee : employees) {
            EmployeeDTO employeeDTO = modelMapper.map(employee, EmployeeDTO.class);
            employeeDTOs.add(employeeDTO);
        }
        return employeeDTOs;
    }

    public List<EmployeeDTO> findByNameOrDepartment(String name, String departmentName) {
        List<Employee> employees = employeeRepository.findByNameOrDepartmentName(name, departmentName);
        List<EmployeeDTO> employeeDTOs = new ArrayList<>();
        for (Employee employee : employees) {
            EmployeeDTO employeeDTO = modelMapper.map(employee, EmployeeDTO.class);
            employeeDTOs.add(employeeDTO);
        }
        return employeeDTOs;
    }
}
