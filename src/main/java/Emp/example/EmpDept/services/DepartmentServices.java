package Emp.example.EmpDept.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import Emp.example.EmpDept.entity.Department;
import Emp.example.EmpDept.repository.DeptRepository;
import java.util.*;

@Service
public class DepartmentServices {

    @Autowired
    private DeptRepository dr;

    public Department addDepartment(Department department) {
        return dr.save(department);
    }

    public List<Department> getAllDepartments() {
        return dr.findAll();
    }

    public Optional<Department> getDepartmentById(Long id) {
        return dr.findById(id);
    }

    public Department updateDepartment(Long id, Department department) {
        department.setId(id);
        return dr.save(department);
    }

    public void deleteDepartment(Long id) {
        dr.deleteById(id);
    }
}