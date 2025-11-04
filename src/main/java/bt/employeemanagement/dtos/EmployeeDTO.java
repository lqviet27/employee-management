package bt.employeemanagement.dtos;

public class EmployeeDTO {
    private String name;
    private String email;
    private String employeeCode;
    private String departmentName;

    public EmployeeDTO(String name, String email, String employeeCode, String departmentName) {
        this.name = name;
        this.email = email;
        this.employeeCode = employeeCode;
        this.departmentName = departmentName;
    }

    public EmployeeDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
}
