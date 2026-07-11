package com.example.employees;

import java.util.ArrayList;

public interface EmployeeRepository {
    ArrayList<Employee> getEmployees();
    Employee getEmployeeByID(int empID);
    Employee addEmployee(Employee addEmp);
    Employee updateEmployee(int empID, Employee addEmp);
    void deleteEmployee(int empID);
}