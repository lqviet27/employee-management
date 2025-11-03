package bt.employeemanagement.dtos;

public class EmployeeRequest {
    private String name;
    private int id;

    public EmployeeRequest() {
    }

    public EmployeeRequest(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
