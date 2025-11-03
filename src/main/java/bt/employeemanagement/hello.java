package bt.employeemanagement;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class hello {
    @GetMapping("/hello")
    public Map<String, String> wc() {
        return Map.of("message", "Welcome to Employee Management System!");
    }
}
