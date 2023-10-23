package UI.Components;

import javax.swing.*;
import java.awt.*;

public class AddResourcePanel extends JPanel {

    /**
     * Name of Resource
     */
    JTextField nameTF;

    /**
     * Cost of resource
     */
    JTextField costTF;

    /**
     * Hourly cost to use resource
     */
    JTextField useCostTF;

    /**
     * Description of resource
     */
    JTextArea descriptionTA;

    /**
     * add resource to project when button clicked
     */
    JButton addResourceBtn;

    private void initialize()
    {
        nameTF = new JTextField(10);
        costTF = new JTextField(10);
        useCostTF = new JTextField(10);
        descriptionTA = new JTextArea(5, 12);
        addResourceBtn = new JButton("Add Resource to project");

        JPanel panel = new JPanel();
        panel.add(new JLabel("Name:"));
        panel.add(nameTF);
        add(panel);
        panel = new JPanel();
        panel.add(new JLabel("Cost:"));
        panel.add(costTF);
        add(panel);
        panel = new JPanel();
        panel.add(new JLabel("Hourly Cost of Use:"));
        panel.add(useCostTF);
        add(panel);
        panel = new JPanel();
        panel.add(new JLabel("Description:"));
        panel.add(descriptionTA);
        add(panel);
        add(addResourceBtn);
    }
    public AddResourcePanel()
    {
        setPreferredSize(new Dimension(300, 300));
        initialize();
    }

    /**
     * Create the GUI and show it.  For thread safety,
     * this method should be invoked from the
     * event-dispatching thread.
     */
    private static void createAndShowGUI() {
        //Create and set up the window.
        JFrame frame = new JFrame("BoxLayoutDemo");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Set up the content pane.
        frame.add(new AddResourcePanel());
        frame.setTitle("Add Resource");

        //Display the window.
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        //Schedule a job for the event-dispatching thread:
        //creating and showing this application's GUI.
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });
    }
}
