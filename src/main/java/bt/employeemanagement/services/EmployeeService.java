package bt.employeemanagement.services;

import bt.employeemanagement.dtos.EmployeeDTO;
import bt.employeemanagement.models.Employee;
import bt.employeemanagement.utils.UtilityService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private UtilityService utilityService;
    @Autowired
    private ModelMapper modelMapper;

    private final List<Employee> employeeList = new ArrayList<>();

    public EmployeeService() {
        employeeList.add(new Employee(1, "Le Quoc Viet", "NV_1"));
        employeeList.add(new Employee(2, "Tran Trung Duc", "NV_2"));
    }

    public EmployeeDTO createEmployee(int id, String name) {
        String employeeCode = utilityService.autoGenerateEmployeeCode(id);
        Employee employee = new Employee(id, name, employeeCode);
        return modelMapper.map(employee, EmployeeDTO.class);
    }

    public List<EmployeeDTO> getAllEmployees() {
        List<EmployeeDTO> employeeDTOList = new ArrayList<>();
        for (Employee emp : employeeList) {
            EmployeeDTO dto = modelMapper.map(emp, EmployeeDTO.class);
            employeeDTOList.add(dto);
        }
        return employeeDTOList;
    }
}
