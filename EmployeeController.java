package com.example.employees;

import java.util.ArrayList;

import com.example.employees.EmployeeService;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class EmployeeController {
    EmployeeService empService = new EmployeeService();

    //GetMapping API for Returning the all Employees
    @GetMapping("/employees")
    public ArrayList<Employee> getEmployees() {
        return empService.getEmployees();
    }
    
    //GetMapping API for Returning the Specific Employee
    @GetMapping("/employees/{empID}")
    public Employee getEmployeeByID(@PathVariable int empID) {
        return empService.getEmployeeByID(empID);
    }
    
    //PostMapping API for Adding New Employee to the Employee Records
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee addEmp) {
        return empService.addEmployee(addEmp);
    }
    
    //PutMapping API for Adding New Employee to the Employee Records
    @PutMapping("/employees/{empID}")
    public Employee updateEmployee(@PathVariable int empID, @RequestBody Employee addEmp) {
        return empService.updateEmployee(empID, addEmp);
    }

    //DeleteMapping API for deleting specific Employe by ID
    @DeleteMapping("/employees/{empID}") 
    public void deleteEmployee(@PathVariable("empID") int empID) {
        empService.deleteEmployee(empID);
    }
}