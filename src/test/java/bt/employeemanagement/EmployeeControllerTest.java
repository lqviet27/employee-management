package bt.employeemanagement;

import bt.employeemanagement.controllers.EmployeeController;
import bt.employeemanagement.dtos.EmployeeDTO;
import bt.employeemanagement.dtos.EmployeeRequest;
import bt.employeemanagement.models.Employee;
import bt.employeemanagement.services.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllEmployees_ShouldReturnEmployeeList() throws Exception {
        List<EmployeeDTO> employeeList = List.of(
                new EmployeeDTO("Le Quoc Viet", "NV_1"),
                new EmployeeDTO("Tran Trung Duc", "NV_2")
        );
        when(employeeService.getAllEmployees()).thenReturn(employeeList);

        mockMvc.perform(get("/api/employees/all"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].name").value("Le Quoc Viet"));
    }

    @Test
    void createEmployee_ShouldReturnCreatedEmployee() throws Exception {
        EmployeeRequest request = new EmployeeRequest(3, "Luu Viet Hoang");
        EmployeeDTO expectedEmployee = new EmployeeDTO("Luu Viet Hoang", "NV_3");
        when(employeeService.createEmployee(3, "Luu Viet Hoang")).thenReturn(expectedEmployee);

        // When & Then
        mockMvc.perform(post("/api/employees/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Luu Viet Hoang"))
                .andExpect(jsonPath("$.employeeCode").value("NV_3"));
    }
}
