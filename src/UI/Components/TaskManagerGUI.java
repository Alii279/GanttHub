package UI.Components;
import container.TaskContainer;
import entities.Task;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import startup.Main;

public class TaskManagerGUI {

    private JTextArea taskTextArea;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JFrame frame;

    public TaskManagerGUI() {
        frame = new JFrame("Task Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        taskTextArea = new JTextArea(15, 40);
        taskTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(taskTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        // Button for the user to Add the title and description that they wrote.
        JPanel inputPanel = new JPanel();
        titleField = new JTextField(20);
        descriptionArea = new JTextArea(5, 20);
        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(new AddTaskListener());

        // user to add Title:
        inputPanel.add(new JLabel("Title:"));
        inputPanel.add(titleField);
        // user to add Description:
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionArea);
        // "Add Task" Button
        inputPanel.add(addButton);
        frame.add(inputPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);
    }


    private class AddTaskListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String title = titleField.getText();
            String description = descriptionArea.getText();
            addTask(title, description);
            titleField.setText("");
            descriptionArea.setText("");
            updateTaskList();
        }
    }

    public void addTask(String title, String description) {
        Task newTask = new Task(title, description, 0);
        if (Main.ProjectTasks == null){
            Main.ProjectTasks = new TaskContainer();
        }
        Main.ProjectTasks.addTask(newTask);
    }

    public void updateTaskList() {
        taskTextArea.setText("");
        for (int i = 0; i < Main.ProjectTasks.size(); i++) {
            Task task = Main.ProjectTasks.getTask(i);
            taskTextArea.append("Task " + (i + 1) + ": " + task.getTitle() +
                    "\nDescription: " + task.getDescription() + "\n\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskManagerGUI());
    }

}
