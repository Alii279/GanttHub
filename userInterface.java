import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class userInterface {

    private JButton login;

    private void createAndShowGUI() {

        JFrame jFrame = new JFrame("Example UI");
        jFrame.setLayout(new FlowLayout());
        jFrame.setSize(500, 360);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Welcome to Project Management");
        Border border = BorderFactory.createLineBorder(Color.BLACK);
        label.setBorder(border);
        label.setPreferredSize(new Dimension(150, 100));

        //Creating a login button
        login = new JButton("Login");
        login.setBounds(200,100,100,50);
        login.addActionListener(listener -> userInterface2.createAndShowGUI());
      // label.setText("test"); if you want to change text later.
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        jFrame.add(label);
        jFrame.add(login);
        jFrame.setVisible(true);  
    }
    
  public static void main(String[] args) {
    userInterface a = new userInterface();
    a.createAndShowGUI();
  }
}
