
package Emp.example.EmpDept.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import Emp.example.EmpDept.entity.Department;
public interface DeptRepository extends JpaRepository<Department,Long> {

    
} 
 