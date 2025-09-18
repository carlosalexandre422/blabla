package client;

import client.command.Command;
import server.DAO;
import server.Student;

public class Invoker {
  private final DAO<Long, Student> dao;
  public Invoker(DAO<Long, Student> dao) {
    this.dao = dao;
  }
  public void invoke(Command c) {
    c.execute(dao);
  }
}
