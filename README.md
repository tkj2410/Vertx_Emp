# Employee Management REST API
A simple REST API built with **Java + Vert.x** to demonstrate reactive HTTP server concepts.

---

## Project Structure

```
employee-api/
├── pom.xml
└── src/main/java/com/demo/employee/
    ├── verticle/
    │   └── MainVerticle.java       ← Entry point. Sets up server + routes.
    ├── handler/
    │   ├── EmployeeHandler.java    ← Logic for each endpoint.
    │   └── EmployeeStore.java      ← In-memory data store (like a fake DB).
    └── model/
        └── Employee.java           ← Employee data class (POJO).
```

---

## How to Run

**Prerequisites:** Java 11+, Maven

```bash
# 1. Build the project
mvn clean package -q

# 2. Run the fat JAR
java -jar target/employee-api.jar
```

You should see:
```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
  Employee API started!
  http://localhost:8081/employees
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
```

---

## API Endpoints

### GET /employees
Returns all employees.
```bash
curl http://localhost:8081/employees
```

### GET /employees/:id
Returns a single employee by ID.
```bash
curl http://localhost:8081/employees/abc12345
```

### POST /employees
Creates a new employee. `name` and `department` are required.
```bash
curl -X POST http://localhost:8081/employees ^
  -H "Content-Type: application/json" ^
  -d "{\"name\": \"David Lee\", \"department\": \"Engineering\", \"email\": \"david@demo.com\", \"salary\": 90000}"
```

### DELETE /employees/:id
Deletes an employee by ID.
```bash
curl -X DELETE http://localhost:8081/employees/abc12345
```

---

## Key Vert.x Concepts Used

| Concept | Where |
|---|---|
| `AbstractVerticle` | `MainVerticle` — the deployable unit of logic |
| `Vertx.createHttpServer()` | Creates the non-blocking HTTP server |
| `Router` | Maps URL paths to handler methods |
| `BodyHandler` | Parses incoming JSON request bodies |
| `RoutingContext` | Carries request + response for each call |
| `Promise<Void>` | Signals async startup success or failure |

---

## What to explain in the demo

1. **Verticle** — "This is Vert.x's unit of deployment, like a mini-service"
2. **Event loop** — "Vert.x uses a non-blocking event loop, so it can handle many requests at once without creating a new thread for each one"
3. **Router** — "The Router is like a traffic controller — it reads the method and path, and sends the request to the right handler"
4. **BodyHandler** — "This middleware buffers the request body before our handler runs, so we can read the JSON"
5. **Promise** — "This tells Vert.x whether our startup succeeded or failed — it's part of Vert.x's async pattern"
