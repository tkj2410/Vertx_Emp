package com.demo.employee.handler;

import com.demo.employee.model.Employee;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * In-memory store for Employee data.
 *
 * In a real application this would talk to a database (e.g. PostgreSQL via vertx-pg-client).
 * For the demo we use a simple HashMap so there are no external dependencies.
 */
public class EmployeeStore {

    // LinkedHashMap keeps insertion order — makes GET /employees output predictable
    private final Map<String, Employee> store = new LinkedHashMap<>();

    public EmployeeStore() {
        // Seed some sample data so the demo has something to show right away
        addSampleData();
    }

    private void addSampleData() {
        save(new Employee(newId(), "Alice Johnson",  "Engineering", "alice@demo.com",  95000));
        save(new Employee(newId(), "Bob Smith",      "Finance",     "bob@demo.com",    82000));
        save(new Employee(newId(), "Carol Martinez", "HR",          "carol@demo.com",  74000));
    }

    /** Return all employees as a list. */
    public List<Employee> findAll() {
        return new ArrayList<>(store.values());
    }

    /** Find a single employee by ID. Returns null if not found. */
    public Employee findById(String id) {
        return store.get(id);
    }

    /** Persist (insert or update) an employee. Assigns an ID if one is not set. */
    public Employee save(Employee employee) {
        if (employee.getId() == null || employee.getId().isBlank()) {
            employee.setId(newId());
        }
        store.put(employee.getId(), employee);
        return employee;
    }

    /** Remove an employee by ID. Returns true if the employee existed. */
    public boolean delete(String id) {
        return store.remove(id) != null;
    }

    private String newId() {
        // Short 8-char ID — easier to type during a live demo than a full UUID
        return UUID.randomUUID().toString().substring(0, 8);
    }
}
