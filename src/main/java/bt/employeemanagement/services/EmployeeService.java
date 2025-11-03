package bt.employeemanagement.services;

import bt.employeemanagement.dtos.EmployeeDTO;
import bt.employeemanagement.models.Employee;
import bt.employeemanagement.utils.UtilityService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    private UtilityService utilityService;
    @Autowired
    private ModelMapper modelMapper;

    public EmployeeDTO createEmployee(String name, int id) {
        String employeeCode = utilityService.autoGenerateEmployeeCode(id);
        Employee employee = new Employee(id, name, employeeCode);
        return modelMapper.map(employee, EmployeeDTO.class);
    }
}
