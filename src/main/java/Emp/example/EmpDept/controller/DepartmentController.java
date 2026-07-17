package Emp.example.EmpDept.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import Emp.example.EmpDept.entity.Department;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
import Emp.example.EmpDept.services.DepartmentServices;

// @Controller
@RestController
@RequestMapping("/dept")
public class DepartmentController {
@Autowired
private DepartmentServices ds;
// ADD Department — POST /Departments
    @PostMapping
    public ResponseEntity<Department> addDepartment(@RequestBody Department dept) {
        Department saved = ds.addDepartment(dept);
        return ResponseEntity.ok(saved);
    }

    // GET ALL Departments — GET /Departments
    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(ds.getAllDepartments());
    }

    // GET Department by ID — GET /Departments/1
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        return ds.getDepartmentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE Department — PUT /Departments/1
    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(
            @PathVariable Long id,
            @RequestBody Department Department) {
        return ResponseEntity.ok(ds.updateDepartment(id, Department));
    }

    // DELETE Department — DELETE /Departments/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        ds.deleteDepartment(id);
        return ResponseEntity.ok().build();
    }
    
}
