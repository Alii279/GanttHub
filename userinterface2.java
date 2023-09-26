import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;

public class userInterface2 {

    private static void createAndShowGUI() {

        JFrame jFrame = new JFrame("Hello World Swing Example");
        jFrame.setLayout(new FlowLayout());
        jFrame.setSize(1000, 600);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Welcome");
        Border border = BorderFactory.createLineBorder(Color.BLACK);
        label.setBorder(border);
        label.setPreferredSize(new Dimension(150, 100));

      // label.setText("test"); if you want to change text later.
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        jFrame.add(label);
        jFrame.setVisible(true);
        
    }

    }
  

    
  public static void main(String[] args) {
    createAndShowGUI();
  }
}
