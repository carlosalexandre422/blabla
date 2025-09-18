package client.command;

import server.DAO;
import server.Student;

public interface Command {
  void execute(DAO<Long, Student> dao);
  String name();
}
