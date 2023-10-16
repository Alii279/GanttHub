package UI.Components;
import container.TaskContainer;
import javax.swing.*;
import java.awt.*;

public class TaskManagerGUI {

    private JTextArea taskTextArea;
    private JTextField titleField;
    private JTextArea descriptionArea;

    public TaskManagerGUI() {
        JFrame frame = new JFrame("Task Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        taskTextArea = new JTextArea(15, 40);
        taskTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(taskTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel();
        titleField = new JTextField(20);
        descriptionArea = new JTextArea(5, 20);
        JButton addButton = new JButton("Add Task");

        inputPanel.add(new JLabel("Title:"));
        inputPanel.add(titleField);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionArea);
        inputPanel.add(addButton);
        frame.add(inputPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskManagerGUI());
    }

}
