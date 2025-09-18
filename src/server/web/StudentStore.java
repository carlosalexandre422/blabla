package server.web;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import server.Student;

public class StudentStore {
  private final Map<Long, Student> students = new ConcurrentHashMap<>();

  public StudentStore() {
    // seed
    put(new Student(200934878L, "Alberico", 90.5));
    put(new Student(200755120L, "Bernadino", 71.0));
    put(new Student(200723139L, "Romao", 84.0));
  }

  public Student get(long key) { return students.get(key); }
  public void put(Student s) { students.put(s.key, s); }
  public void delete(long key) { students.remove(key); }
}
