package com.demo.employee.verticle;

import com.demo.employee.handler.EmployeeHandler;
import com.demo.employee.handler.EmployeeStore;
import io.vertx.core.AbstractVerticle;
import io.vertx.core.Promise;
import io.vertx.core.Vertx;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.handler.BodyHandler;

/**
 * MainVerticle is the entry point of the application.
 *
 * It:
 *   1. Creates the in-memory data store
 *   2. Sets up the HTTP router with all routes
 *   3. Starts the HTTP server on port 8081
 *
 * AbstractVerticle gives us access to the Vert.x instance via the `vertx` field.
 * The start(Promise) method is called automatically when this verticle is deployed.
 */
public class MainVerticle extends AbstractVerticle {

    private static final int PORT = 8081;

    @Override
    public void start(Promise<Void> startPromise) {

        // --- Dependencies ---
        EmployeeStore store   = new EmployeeStore();
        EmployeeHandler handler = new EmployeeHandler(store);

        // --- Router ---
        // The Router matches incoming HTTP requests to the correct handler method
        Router router = Router.router(vertx);

        // BodyHandler MUST be added before any routes that read the request body (POST, PUT)
        // It buffers the request body and makes it available via ctx.body()
        router.route().handler(BodyHandler.create());

        // --- Routes ---
        router.get("/employees")        .handler(handler::getAll);
        router.get("/employees/:id")    .handler(handler::getById);
        router.post("/employees")       .handler(handler::create);
        router.delete("/employees/:id") .handler(handler::delete);

        // --- HTTP Server ---
        vertx.createHttpServer()
            .requestHandler(router)         // pass all requests through the router
            .listen(PORT, result -> {
                if (result.succeeded()) {
                    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                    System.out.println("  Employee API started!");
                    System.out.println("  http://localhost:" + PORT + "/employees");
                    System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
                    startPromise.complete();        // signal successful startup
                } else {
                    startPromise.fail(result.cause()); // signal failure
                }
            });
    }

    // --- main method ---
    // This is what runs when you do: java -jar employee-api.jar
    public static void main(String[] args) {
        Vertx vertx = Vertx.vertx();
        vertx.deployVerticle(new MainVerticle(), result -> {
            if (result.failed()) {
                System.err.println("Failed to start: " + result.cause().getMessage());
                System.exit(1);
            }
        });
    }
}
