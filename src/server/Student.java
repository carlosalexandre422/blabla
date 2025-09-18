package server;

import java.io.Serializable;

public class Student implements Serializable {
  private static final long serialVersionUID = 1L;

  public Student() {}

  public Student(long key, String name, double grade) {
    this.key = key;
    this.name = name;
    this.grade = grade;
  }

  public long key;
  public String name;
  public double grade;

  public String toString() {
    return name + " (" + key + "): " + grade;
  }

  // very small JSON helpers to avoid external deps
  public String toJson() {
    return "{\"key\":" + key + ",\"name\":\"" + name.replace("\\","\\\\").replace(""","\\\"") + "\",\"grade\":" + grade + "}";
  }

  public static Student fromJson(String json) {
    Student s = new Student();
    // naive parsing for our controlled payloads
    String body = json.trim();
    // remove braces
    if (body.startsWith("{")) body = body.substring(1);
    if (body.endsWith("}")) body = body.substring(0, body.length()-1);
    String[] parts = body.split(",");
    for (String p : parts) {
      String[] kv = p.split(":", 2);
      if (kv.length != 2) continue;
      String k = kv[0].trim().replace(""", "");
      String v = kv[1].trim();
      if ("key".equals(k)) s.key = Long.parseLong(v.replace(""",""));
      if ("name".equals(k)) s.name = v.replace(""","");
      if ("grade".equals(k)) s.grade = Double.parseDouble(v.replace(""",""));
    }
    return s;
  }
}
