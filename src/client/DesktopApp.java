package client;

import client.command.AddCommand;
import client.command.DeleteCommand;
import client.command.GetCommand;
import client.command.UpdateCommand;
import server.Student;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class DesktopApp {

  private final JTextField id = new JTextField();
  private final JTextField name = new JTextField();
  private final JTextField grade = new JTextField();
  private final JTextArea log = new JTextArea(8, 40);

  private final Invoker invoker;

  public DesktopApp(Invoker invoker) {
    this.invoker = invoker;
  }

  private JPanel form() {
    JPanel p = new JPanel(new GridLayout(0,2,8,8));
    p.add(new JLabel("ID (long):")); p.add(id);
    p.add(new JLabel("Name:")); p.add(name);
    p.add(new JLabel("Grade (double):")); p.add(grade);
    return p;
  }

  private JPanel buttons() {
    JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
    p.add(new JButton(new AbstractAction("Read") {
      public void actionPerformed(ActionEvent e) {
        try {
          long k = Long.parseLong(id.getText().trim());
          GetCommand cmd = new GetCommand(k);
          invoker.invoke(cmd);
          Student s = cmd.result();
          if (s != null) {
            name.setText(s.name);
            grade.setText(Double.toString(s.grade));
            log.append("GET ok: " + s + "\n");
          } else {
            log.append("GET not found\n");
          }
        } catch (Exception ex) { log.append("GET error: " + ex.getMessage() + "\n"); }
      }
    }));
    p.add(new JButton(new AbstractAction("Add") {
      public void actionPerformed(ActionEvent e) {
        try {
          Student s = new Student(Long.parseLong(id.getText().trim()),
                                  name.getText().trim(),
                                  Double.parseDouble(grade.getText().trim()));
          invoker.invoke(new AddCommand(s));
          log.append("ADD ok: " + s + "\n");
        } catch (Exception ex) { log.append("ADD error: " + ex.getMessage() + "\n"); }
      }
    }));
    p.add(new JButton(new AbstractAction("Update") {
      public void actionPerformed(ActionEvent e) {
        try {
          Student s = new Student(Long.parseLong(id.getText().trim()),
                                  name.getText().trim(),
                                  Double.parseDouble(grade.getText().trim()));
          invoker.invoke(new UpdateCommand(s));
          log.append("UPDATE ok: " + s + "\n");
        } catch (Exception ex) { log.append("UPDATE error: " + ex.getMessage() + "\n"); }
      }
    }));
    p.add(new JButton(new AbstractAction("Delete") {
      public void actionPerformed(ActionEvent e) {
        try {
          long k = Long.parseLong(id.getText().trim());
          invoker.invoke(new DeleteCommand(k));
          log.append("DELETE ok: " + k + "\n");
        } catch (Exception ex) { log.append("DELETE error: " + ex.getMessage() + "\n"); }
      }
    }));
    p.add(new JButton(new AbstractAction("Clear") {
      public void actionPerformed(ActionEvent e) {
        id.setText(""); name.setText(""); grade.setText("");
      }
    }));
    return p;
  }

  public void show() {
    JFrame f = new JFrame("Student Desktop Client (Command Pattern)");
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.getContentPane().add(form(), BorderLayout.NORTH);
    f.getContentPane().add(buttons(), BorderLayout.CENTER);
    log.setEditable(false);
    f.getContentPane().add(new JScrollPane(log), BorderLayout.SOUTH);
    f.pack();
    f.setLocationRelativeTo(null);
    f.setVisible(true);
  }

  public static void main(String[] args) {
    String baseUrl = args.length > 0 ? args[0] : "http://localhost:8080";
    WebDao dao = new WebDao(baseUrl);
    Invoker inv = new Invoker(dao);
    new DesktopApp(inv).show();
  }
}
