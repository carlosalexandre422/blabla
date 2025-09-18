package client;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import server.DAO;
import server.Student;

public class WebDao implements DAO<Long, Student> {

  private final String base; // e.g., http://localhost:8080

  public WebDao(String baseUrl) {
    this.base = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length()-1) : baseUrl;
  }

  private static String readAll(InputStream is) throws Exception {
    byte[] buf = is.readAllBytes();
    return new String(buf, StandardCharsets.UTF_8);
  }

  public Student get(Long key) {
    try {
      URL url = new URL(base + "/students/" + key);
      HttpURLConnection con = (HttpURLConnection) url.openConnection();
      con.setRequestMethod("GET");
      int code = con.getResponseCode();
      if (code == 200) {
        return Student.fromJson(readAll(con.getInputStream()));
      }
      return null;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    }
  }

  public void add(Long key, Student value) {
    try {
      URL url = new URL(base + "/students");
      HttpURLConnection con = (HttpURLConnection) url.openConnection();
      con.setRequestMethod("POST");
      con.setDoOutput(true);
      con.setRequestProperty("Content-Type", "application/json; charset=utf-8");
      try (OutputStream os = con.getOutputStream()) {
        os.write(value.toJson().getBytes(StandardCharsets.UTF_8));
      }
      con.getResponseCode(); // fire
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void delete(Long key) {
    try {
      URL url = new URL(base + "/students/" + key);
      HttpURLConnection con = (HttpURLConnection) url.openConnection();
      con.setRequestMethod("DELETE");
      con.getResponseCode();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void update(Long key, Student value) {
    try {
      URL url = new URL(base + "/students/" + key);
      HttpURLConnection con = (HttpURLConnection) url.openConnection();
      con.setRequestMethod("PUT");
      con.setDoOutput(true);
      con.setRequestProperty("Content-Type", "application/json; charset=utf-8");
      try (OutputStream os = con.getOutputStream()) {
        os.write(value.toJson().getBytes(StandardCharsets.UTF_8));
      }
      con.getResponseCode();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}
