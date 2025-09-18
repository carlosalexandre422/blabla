package client.command;

import server.DAO;
import server.Student;

public class GetCommand implements Command {
  private final long id;
  private Student out;

  public GetCommand(long id) { this.id = id; }
  public void execute(DAO<Long, Student> dao) { this.out = dao.get(id); }
  public Student result() { return out; }
  public String name() { return "GET"; }
}
