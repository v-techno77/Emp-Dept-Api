package Emp.example.EmpDept.repository;
import Emp.example.EmpDept.entity.Employee;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Long>{

    
}
