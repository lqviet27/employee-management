package bt.employeemanagement.services;

import bt.employeemanagement.dtos.DepartmentDTO;
import bt.employeemanagement.models.Department;
import bt.employeemanagement.repositories.DepartmentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
public class DeparmentService {
    private DepartmentRepository departmentRepository;
    private ModelMapper modelMapper;

    public DeparmentService(DepartmentRepository departmentRepository, ModelMapper modelMapper) {
        this.departmentRepository = departmentRepository;
        this.modelMapper = modelMapper;
    }

    public DepartmentDTO createDepartment(String name) {
        Department department = new Department();
        department.setName(name);
        return modelMapper.map(departmentRepository.save(department), DepartmentDTO.class);
    }

    public Department getDepartmentById(Integer id) {
        return departmentRepository.findById(id).orElse(null);
    }
}
