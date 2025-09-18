package server.web;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import server.Student;

/**
 * Minimal HTTP server exposing a REST API:
 *  GET    /students/{id}
 *  POST   /students           (body: Student JSON)
 *  PUT    /students/{id}      (body: Student JSON)
 *  DELETE /students/{id}
 */
public class WebServer {

  private final StudentStore store;

  public WebServer(StudentStore store) {
    this.store = store;
  }

  public void start(int port) throws IOException {
    HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
    server.createContext("/students", new StudentHandler(store));
    server.setExecutor(null);
    System.out.println("WebServer listening on http://localhost:" + port);
    server.start();
  }

  static class StudentHandler implements HttpHandler {
    private final StudentStore store;
    StudentHandler(StudentStore store) { this.store = store; }

    public void handle(HttpExchange ex) throws IOException {
      try {
        String method = ex.getRequestMethod();
        String path = ex.getRequestURI().getPath(); // /students or /students/{id}
        String[] parts = path.split("/");
        Long id = null;
        if (parts.length >= 3) {
          try { id = Long.parseLong(parts[2]); } catch (Exception ignore) {}
        }

        switch (method) {
          case "GET":
            if (id == null) { write(ex, 400, "{"error":"id required"}"); return; }
            Student s = store.get(id);
            if (s == null) { write(ex, 404, "{"error":"not found"}"); return; }
            write(ex, 200, s.toJson());
            return;
          case "POST": {
            String body = readBody(ex);
            Student s2 = Student.fromJson(body);
            store.put(s2);
            write(ex, 201, s2.toJson());
            return;
          }
          case "PUT": {
            if (id == null) { write(ex, 400, "{"error":"id required"}"); return; }
            String body = readBody(ex);
            Student s3 = Student.fromJson(body);
            // ensure path id wins
            s3.key = id;
            store.put(s3);
            write(ex, 200, s3.toJson());
            return;
          }
          case "DELETE":
            if (id == null) { write(ex, 400, "{"error":"id required"}"); return; }
            store.delete(id);
            write(ex, 204, "");
            return;
          default:
            write(ex, 405, "{"error":"method not allowed"}");
        }
      } catch (Exception e) {
        e.printStackTrace();
        write(ex, 500, "{"error":"internal error"}");
      }
    }

    private static String readBody(HttpExchange ex) throws IOException {
      InputStream is = ex.getRequestBody();
      byte[] buf = is.readAllBytes();
      return new String(buf, StandardCharsets.UTF_8);
    }

    private static void write(HttpExchange ex, int status, String body) throws IOException {
      byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
      ex.getResponseHeaders().add("Content-Type", "application/json; charset=utf-8");
      ex.sendResponseHeaders(status, bytes.length);
      try (OutputStream os = ex.getResponseBody()) {
        os.write(bytes);
      }
    }
  }

  public static void main(String[] args) throws Exception {
    StudentStore store = new StudentStore();
    new WebServer(store).start(8080);
  }
}
