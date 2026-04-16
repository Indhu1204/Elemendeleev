
import java.io.*;
import java.net.*;
import com.sun.net.httpserver.*;

public class Server {
    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/api/elements", exchange -> {

            // 👉 TEMPORARY (we replace later with your OOP code)
            String response = "[{\"name\":\"Hydrogen\"},{\"name\":\"Helium\"}]";

            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.sendResponseHeaders(200, response.length());

            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        });

        server.start();
        System.out.println("Server running on http://localhost:8080");
    }
}