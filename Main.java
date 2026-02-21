// Java Backend (Spring Boot)
// Run with: mvn spring-boot:run
// Or compile and run manually

// File: src/main/java/com/example/HelloController.java
/*
@RestController
@CrossOrigin(origins = "*")
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello World! From Java!";
    }
}
*/

// ============================================================
// SIMPLE VERSION (no framework needed - plain Java HTTP server)
// Save as Main.java and run: javac Main.java && java Main
// ============================================================

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8081), 0);

        server.createContext("/hello", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                // Allow CORS
                exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
                exchange.getResponseHeaders().add("Content-Type", "application/json");

                String response = "{\"message\": \"Hello World! From Java!\"}";
                exchange.sendResponseHeaders(200, response.getBytes().length);

                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();
            }
        });

        server.setExecutor(null);
        server.start();
        System.out.println("Java server running on http://localhost:8081");
        System.out.println("Press Ctrl+C to stop.");
    }
}