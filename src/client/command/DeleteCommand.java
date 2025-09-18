package client.command;

import server.DAO;
import server.Student;

public class DeleteCommand implements Command {
  private final long id;
  public DeleteCommand(long id) { this.id = id; }
  public void execute(DAO<Long, Student> dao) { dao.delete(id); }
  public String name() { return "DELETE"; }
}
