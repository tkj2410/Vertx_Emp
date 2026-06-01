package com.demo.employee.handler;

import java.util.List;

import com.demo.employee.model.Employee;
import io.vertx.core.json.Json;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.RoutingContext;

/**
 * EmployeeHandler contains the logic for each API endpoint.
 *
 * Each method maps to one route defined in MainVerticle.
 * Keeping handler logic separate from routing keeps the code clean and easy to test.
 */
public class EmployeeHandler {

    private final EmployeeStore store;

    public EmployeeHandler(EmployeeStore store) {
        this.store = store;
    }

    // ----------------------------------------------------------------
    // GET /employees
    // Returns all employees as a JSON array
    // ----------------------------------------------------------------
    public void getAll(RoutingContext ctx) {
        List<Employee> employees = store.findAll();
 
        ctx.response()
            .setStatusCode(200)
            .putHeader("Content-Type", "application/json")
            .end(new JsonObject()
                .put("success", true)
                .put("message", "Employees fetched successfully")
                .put("count", employees.size())
                .put("data", new JsonArray(Json.encode(employees)))
                .encodePrettily());
    }

    // ----------------------------------------------------------------
    // GET /employees/:id
    // Returns a single employee, or 404 if not found
    // ----------------------------------------------------------------
    public void getById(RoutingContext ctx) {
        String id = ctx.pathParam("id");
        Employee employee = store.findById(id);
 
        if (employee == null) {
            sendError(ctx, 404, "Employee not found with id: " + id);
        } else {
            ctx.response()
                .setStatusCode(200)
                .putHeader("Content-Type", "application/json")
                .end(new JsonObject()
                    .put("success", true)
                    .put("message", "Employee found")
                    .put("data", new JsonObject(Json.encode(employee)))
                    .encodePrettily());
        }
    }

    // ----------------------------------------------------------------
    // POST /employees
    // Creates a new employee from the JSON request body
    // ----------------------------------------------------------------
    public void create(RoutingContext ctx) {
        JsonObject body = ctx.body().asJsonObject();
 
        if (body == null) {
            sendError(ctx, 400, "Request body is missing or not valid JSON");
            return;
        }
        if (!body.containsKey("name") || body.getString("name").isBlank()) {
            sendError(ctx, 400, "Field 'name' is required");
            return;
        }
        if (!body.containsKey("department") || body.getString("department").isBlank()) {
            sendError(ctx, 400, "Field 'department' is required");
            return;
        }
 
        Employee employee = new Employee(
            null,
            body.getString("name"),
            body.getString("department"),
            body.getString("email", ""),
            body.getDouble("salary", 0.0)
        );
 
        Employee saved = store.save(employee);
 
        ctx.response()
            .setStatusCode(201)
            .putHeader("Content-Type", "application/json")
            .end(new JsonObject()
                .put("success", true)
                .put("message", "Employee created successfully")
                .put("data", new JsonObject(Json.encode(saved)))
                .encodePrettily());
    }

    // ----------------------------------------------------------------
    // DELETE /employees/:id
    // Deletes an employee, or returns 404 if not found
    // ----------------------------------------------------------------
    public void delete(RoutingContext ctx) {
        String id = ctx.pathParam("id");
        boolean deleted = store.delete(id);
 
        if (!deleted) {
            sendError(ctx, 404, "Employee not found with id: " + id);
        } else {
            ctx.response()
                .setStatusCode(200)
                .putHeader("Content-Type", "application/json")
                .end(new JsonObject()
                    .put("success", true)
                    .put("message", "Employee with ID " + id + " deleted successfully")
                    .encodePrettily());
        }
    }
 

    // ----------------------------------------------------------------
    // Helper — send a JSON error response
    // ----------------------------------------------------------------
    private void sendError(RoutingContext ctx, int statusCode, String message) {
        ctx.response()
            .setStatusCode(statusCode)
            .putHeader("Content-Type", "application/json")
            .end(new JsonObject()
                .put("success", false)
                .put("message", message)
                .put("status", statusCode)
                .encodePrettily());
    }
}
