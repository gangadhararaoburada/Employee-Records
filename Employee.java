package com.example.employees;

public class Employee {
    private int empID;
    private String name;
    private String email;
    private String department;
    private double salary;
    
    //Constructor
    public Employee(int empID, String name, String email, String department, double Salary) {
        this.empID = empID;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = Salary;
    }

    //Getter and Setter Methods for Employee ID
    public int getEmployeeID() {
        return empID;
    }

    public void setEmployeeID(int id) {
        this.empID = id;
    }

    //Getter and Setter Methods for Employee Name
    public String getEmployeeName() {
        return name;
    }

    public void setEmployeeName(String newName) {
        this.name = newName;
    }

    //Getter and Setter Methods for Employee Mail
    public String getEmployeeMail() {
        return email;
    }

    public void setEmployeeMail(String newMail) {
        this.email = newMail;
    }

    //Getter and Setter Methods for Employee Department
    public String getEmployeeDepartment() {
        return department;
    }

    public void setEmployeeDepartment(String newDepartment) {
        this.department = newDepartment;
    }

    //Getter and Setter Methods for Employee Salary
    public double getEmployeeSalary() {
        return salary;
    }

    public void setEmployeeSalary(double newSalary) {
        this.salary = newSalary;
    }
}