package bt.employeemanagement.repositories;

import bt.employeemanagement.dtos.DeptCountView;
import bt.employeemanagement.models.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    @Query("SELECT e FROM Employee e LEFT JOIN FETCH e.department WHERE e.name LIKE %?1% OR e.department.name = ?2")
    public List<Employee> findByNameOrDepartmentName(String name, String departmentName);
    @Query("SELECT e FROM Employee e LEFT JOIN FETCH e.department WHERE e.name LIKE %?1% AND e.department.name = ?2")
    public List<Employee> findByNameAndDepartmentName(String name, String departmentName);
    public Employee findByEmail(String email);
    @Query("SELECT e.department.name AS departmentName, COUNT(e.id) AS total " +
            "FROM Employee e " +
            "GROUP BY e.department.name " +
            "ORDER BY total DESC")
    public List<DeptCountView> countByDepartment();
}
