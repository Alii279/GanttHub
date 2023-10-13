package UI.Components;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.Border;
import java.util.*;

public class userInterface {

    private JButton AddTask;

    // A dictionary 'tasks'  where the key is a string that has a task and the value is a list of Strings containing the sub steps for the task
    private Map<Integer, String> tasks = new HashMap<>();

    private void createAndShowGUI() {

        JFrame jFrame = new JFrame("Example UI");
        jFrame.setLayout(new FlowLayout());
        jFrame.setSize(500, 360);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Welcome to Project Management");
        Border border = BorderFactory.createLineBorder(Color.BLACK);
        label.setBorder(border);
        label.setPreferredSize(new Dimension(150, 100));

        //Creating an AddTask button
        AddTask = new JButton("AddTask");
        AddTask.setBounds(200,100,100,50);
        
        // when u press the button, a new jFrame is created
        AddTask.addActionListener(listener -> createTask());

        // label.setText("test"); if you want to change text later.
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);

        jFrame.add(label);
        jFrame.add(AddTask);
        jFrame.setVisible(true);
    }

    public void createTask() {

        JFrame frame = new JFrame("Task List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());


        JTextField taskInput = new JTextField();
        JButton addTask = new JButton("Add Task");
        JTextArea taskList = new JTextArea();
        taskList.setEditable(false);

        //TODO -- create add task command

        panel.add(taskInput, BorderLayout.NORTH);
        panel.add(addTask, BorderLayout.CENTER);
        panel.add(new JScrollPane(taskList), BorderLayout.SOUTH);

        frame.getContentPane().add(panel);
        frame.setVisible(true);
        }


    // helper function for 'create task' function

    public static void main(String[] args) {
//        userInterface a = new test(); //test is not defined
//        a.createAndShowGUI();
    }
}
