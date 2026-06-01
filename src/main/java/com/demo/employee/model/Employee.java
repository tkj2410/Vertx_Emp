package com.demo.employee.model;

/**
 * Represents an Employee in the system.
 * A plain Java class (POJO) that holds employee data.
 */
public class Employee {

    private String id;
    private String name;
    private String department;
    private String email;
    private double salary;

    // Default constructor (needed for JSON deserialization)
    public Employee() {}

    public Employee(String id, String name, String department, String email, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.email = email;
        this.salary = salary;
    }

    // --- Getters and Setters ---

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}
