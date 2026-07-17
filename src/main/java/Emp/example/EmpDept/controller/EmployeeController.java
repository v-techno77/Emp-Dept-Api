package Emp.example.EmpDept.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import Emp.example.EmpDept.entity.Employee;
import Emp.example.EmpDept.services.EmployeeService;
import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

    @Autowired
    private EmployeeService es;

    // ADD Employee — POST /emp
    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
        Employee saved = es.addEmployee(employee);
        return ResponseEntity.ok(saved);
    }

    // GET ALL Employees — GET /emp
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(es.getAllEmployees());
    }

    // GET Employee by ID — GET /emp/1
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {
        return es.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE Employee — PUT /emp/1
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {
        return ResponseEntity.ok(es.updateEmployeeById(employee, id));
    }

    // DELETE Employee — DELETE /emp/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        es.deleteEmployeeById(id);
        return ResponseEntity.ok().build();
    }
}