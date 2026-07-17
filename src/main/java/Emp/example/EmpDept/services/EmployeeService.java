package Emp.example.EmpDept.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Emp.example.EmpDept.entity.Employee;
import Emp.example.EmpDept.repository.EmployeeRepository;
import java.util.*;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepository er;
    public Employee addEmployee(Employee emp)
    {
        return er.save(emp);
    }
    public List<Employee>  getAllEmployees()
    {
        return er.findAll();
    }
    public Optional<Employee> getEmployeeById(Long id)
    {
    return er.findById(id);
    }
     public Employee updateEmployeeById(Long id,Employee emp)
     {
        emp.setId(id);
        return er.save(emp);
     }
     public void deleteEmployeeById(Long id)
     {
        er.deleteById(id);
     }
}
