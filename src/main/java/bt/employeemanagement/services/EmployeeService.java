package bt.employeemanagement.services;

import bt.employeemanagement.dtos.DeptCountView;
import bt.employeemanagement.dtos.EmployeeDTO;
import bt.employeemanagement.exceptions.ResourceAlreadyExistsException;
import bt.employeemanagement.exceptions.ResourceNotFoundException;
import bt.employeemanagement.models.Department;
import bt.employeemanagement.models.Employee;
import bt.employeemanagement.repositories.EmployeeRepository;
import bt.employeemanagement.utils.UtilityService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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
        Employee exitingEmployee = employeeRepository.findByEmail(email);
        if (exitingEmployee != null) {
            throw new ResourceAlreadyExistsException(exitingEmployee.getClass().toString(), "email", email);
        }
        Department department = deparmentService.getDepartmentById(departmentId);
        Employee employee = employeeRepository.save(new Employee(name, email));
        employee.setDepartment(department);
        employee.setEmployeeCode(utilityService.autoGenerateEmployeeCode(employee.getId()));
        employeeRepository.save(employee);
        return modelMapper.map(employee, EmployeeDTO.class);
    }

    public List<Employee> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return employees;
    }

    public List<EmployeeDTO> findByNameOrDepartment(String name, String departmentName) {
        List<Employee> employees = new ArrayList<>();
        if ((name == null || name.isBlank()) && (departmentName == null || departmentName.isBlank())) {
            throw new IllegalArgumentException("Cần cung cấp ít nhất tên nhân viên hoặc tên bộ phận để tìm kiếm.");
        }
        if ((name != null || !name.isBlank()) && (departmentName == null || departmentName.isBlank())) {
            employees = employeeRepository.findByNameOrDepartmentName(name, null);
        }
        else if ((name == null || name.isBlank()) && (departmentName != null || !departmentName.isBlank())) {
            employees = employeeRepository.findByNameOrDepartmentName(null, departmentName);
        }
        else{
            employees = employeeRepository.findByNameAndDepartmentName(name, departmentName);
        }

        if (employees.isEmpty()){
            throw new ResourceNotFoundException("Nhân viên với tên '" + name + "' hoặc tên bộ phận '" + departmentName + "' không tồn tại.");
        }

        List<EmployeeDTO> employeeDTOs = new ArrayList<>();
        for (Employee employee : employees) {
            EmployeeDTO employeeDTO = modelMapper.map(employee, EmployeeDTO.class);
            employeeDTOs.add(employeeDTO);
        }
        return employeeDTOs;
    }

    public void deleteEmployeeById(Integer id) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy nhân viên với id: " + id));
        employeeRepository.delete(existingEmployee);
    }

    public long getEmployeeCount() {
        return employeeRepository.count();
    }

    public List<DeptCountView> getEmployeeCountByDepartment() {
        return employeeRepository.countByDepartment();
    }
}
