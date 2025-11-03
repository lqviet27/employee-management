package bt.employeemanagement.utils;

import org.springframework.stereotype.Service;

@Service
public class UtilityService {
    public String autoGenerateEmployeeCode(int id) {
        return "NV_" + id;
    }
}
