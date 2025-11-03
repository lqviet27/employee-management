package bt.employeemanagement;

import bt.employeemanagement.dtos.EmployeeDTO;
import bt.employeemanagement.services.EmployeeService;
import bt.employeemanagement.utils.UtilityService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.Mockito.when;

@SpringBootTest
class EmployeeServiceTest {
    @Autowired
    private EmployeeService employeeService;

    @MockitoBean
    private UtilityService utilityService;

    @Test
    void createEmployeeTest() {
        when(utilityService.autoGenerateEmployeeCode(1)).thenReturn("NV_1");

        EmployeeDTO employeeDTO = employeeService.createEmployee(1, "Lê Quốc Việt");

        assert employeeDTO.getEmployeeCode().equals("NV_1");
        assert employeeDTO.getName().equals("Lê Quốc Việt");
    }
}
