package bt.employeemanagement.dtos;

public class EmployeeDTO {
    private String name;
    private String employeeCode;
    public EmployeeDTO(String name, String employeeCode) {
        this.name = name;
        this.employeeCode = employeeCode;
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

}
