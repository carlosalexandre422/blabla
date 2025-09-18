package client.command;

import server.DAO;
import server.Student;

public class UpdateCommand implements Command {
  private final Student s;
  public UpdateCommand(Student s) { this.s = s; }
  public void execute(DAO<Long, Student> dao) { dao.update(s.key, s); }
  public String name() { return "UPDATE"; }
}
