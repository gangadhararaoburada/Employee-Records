package com.example.employees;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collection;

import com.example.employees.Employee;
import com.example.employees.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService implements EmployeeRepository{
    private HashMap<Integer, Employee> employeeRecords = new HashMap<>();

    public EmployeeService() {
        Employee e1 = new Employee(1, "Gangadhara Rao", "bavdgangadhararao@zohomail.in", "Research & Development", 157000);
        Employee e2 = new Employee(2, "Mohan Sri Krishna", "avdgrevolutionopportunities@zohomail.in", "Could & Security", 138000);

        employeeRecords.put(e1.getEmployeeID(), e1);
        employeeRecords.put(e2.getEmployeeID(), e2);
    }

    int uniqueEmployeeID = 3;

    //Getting All Employees List
    @Override
    public ArrayList<Employee> getEmployees() {
        Collection<Employee> empCollect = employeeRecords.values();
        ArrayList<Employee> empRecords = new ArrayList<>(empCollect);

        return empRecords;
    }

    //Getting Specific Employee by ID
    @Override
    public Employee getEmployeeByID(int empID) {
        Employee specificEmp = employeeRecords.get(empID);

        if (specificEmp == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found");
        }

        return specificEmp;
    }

    //Adding New Employee
    @Override
    public Employee addEmployee(Employee addEmp) {
        // Checking Name is provided or not
        if (addEmp.getEmployeeName().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Name Required");
        }

        //Checking the Email is valid or not
        if (!(addEmp.getEmployeeMail().endsWith("@zohomail.in"))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email must be Valid");
        } 
        else if (!(addEmp.getEmployeeMail().endsWith("@gmail.com"))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email must be Valid");
        }
        else if (!(addEmp.getEmployeeMail().endsWith("@yahoo.com"))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email must be Valid");
        }
        else if (!(addEmp.getEmployeeMail().endsWith("@outlook.com"))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email must be Valid");
        }
        else if (!(addEmp.getEmployeeMail().endsWith("@hotmail.com"))) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email must be Valid");
        }

        // Checking the Email is unique or not
        for (Employee e : employeeRecords.values()) {
            if (e.getEmployeeMail().equalsIgnoreCase(addEmp.getEmployeeMail())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email must be unique");
            }
        }

        //Checking the salary is greater than zero or not
        if (addEmp.getEmployeeSalary() > 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Salary must be greater than zero");
        }

        addEmp.setEmployeeID(uniqueEmployeeID);
        employeeRecords.put(uniqueEmployeeID, addEmp);
        uniqueEmployeeID += 1;

        return addEmp;
    }

    //Updating New Employee
    @Override
    public Employee updateEmployee(int empID, Employee addEmp) {
        Employee specificEmp = employeeRecords.get(empID);

        if (specificEmp == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found");
        }

        if (addEmp.getEmployeeName() != null) {
            specificEmp.setEmployeeName(addEmp.getEmployeeName());
        }

        if (addEmp.getEmployeeMail() != null) {
            specificEmp.setEmployeeMail(addEmp.getEmployeeMail());
        }

        if (addEmp.getEmployeeDepartment() != null) {
            specificEmp.setEmployeeDepartment(addEmp.getEmployeeDepartment());
        }

        if (addEmp.getEmployeeSalary() > 0) {
            specificEmp.setEmployeeSalary(addEmp.getEmployeeSalary());
        }

        return specificEmp;
    }

    //Deleting the specific Employee by ID
    @Override
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployee(int empID) {
        Employee specificEmp = employeeRecords.get(empID);

        if (specificEmp == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee Not Found");
        } 
        else {
            employeeRecords.remove(empID);
        }
    }
}