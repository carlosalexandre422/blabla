package client.command;

import server.DAO;
import server.Student;

public class AddCommand implements Command {
  private final Student s;
  public AddCommand(Student s) { this.s = s; }
  public void execute(DAO<Long, Student> dao) { dao.add(s.key, s); }
  public String name() { return "ADD"; }
}
