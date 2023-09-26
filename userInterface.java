import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class userInterface {

    private static void createAndShowGUI() {

        JFrame jFrame = new JFrame("Hello World Swing Example");
        jFrame.setLayout(new FlowLayout());
        jFrame.setSize(500, 360);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Hello World Swing");
        Border border = BorderFactory.createLineBorder(Color.BLACK);
        label.setBorder(border);
        label.setPreferredSize(new Dimension(150, 100));

        //Creating a login button
        JButton login = new JButton("Login");
        login.setBounds(200,100,100,50);
        login.addActionListener(this);
      // label.setText("test"); if you want to change text later.
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        jFrame.add(label);
        jFrame.setVisible(true);
        
    }

    private void actionPerformed(ActionEvent e) {
      if (e.getSource() == button) {
        goToJlabel2();
      }
    }
  private static void goToJlabel2() {

        JFrame jFrame = new JFrame("New Window");
        jFrame.setLayout(new FlowLayout());
        jFrame.setSize(500, 360);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("New Label");
        Border border = BorderFactory.createLineBorder(Color.BLACK);
        label.setBorder(border);
        label.setPreferredSize(new Dimension(150, 100));

        //Creating a login button
        JButton login = new JButton("Welcome");
        login.setBounds(200,100,100,50);
        login.addActionListener(this);
      // label.setText("test"); if you want to change text later.
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        jFrame.add(label);
        jFrame.setVisible(true);
        
    }

    
  public static void main(String[] args) {
    createAndShowGUI();
  }
}
