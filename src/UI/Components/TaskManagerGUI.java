package UI.Components;
import container.TaskContainer;
import entities.Task;
import javax.swing.*;
import javax.swing.plaf.basic.BasicBorders;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import startup.Main;

public class TaskManagerGUI {

    private TaskContainer taskList;
    private JTextArea taskTextArea;
    private JTextField titleField;
    private JTextArea descriptionArea;
    private JTextArea memberTextArea;

    /**
     * Constructor for the task manager
     * Creates areas for showing tasks and adding them
     */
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
        inputPanel.add(new JLabel("Title:"));
        inputPanel.add(titleField);

        descriptionArea = new JTextArea(5, 20);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionArea);

        JButton memberButton = new JButton("Add Members");
        memberButton.addActionListener(new AddMemberListener());
        inputPanel.add(memberButton);

        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(new AddTaskListener());
        inputPanel.add(addButton);

        frame.add(inputPanel, BorderLayout.SOUTH);
        frame.pack();
        frame.setVisible(true);
    }

    /**
     * actionListener for adding task button
     * creates text for title and description of tasks
     */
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

    private class AddMemberListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JFrame frame = new JFrame("Add members");
            frame.setLayout(new BorderLayout());

            memberTextArea = new JTextArea(15, 40);
            memberTextArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(memberTextArea);
            frame.add(scrollPane, BorderLayout.CENTER);

            JPanel inputPanel = new JPanel();

            JTextField addNameField = new JTextField(20);
            inputPanel.add(new JLabel("Name:"));
            inputPanel.add(addNameField);

            JTextArea addRoleArea = new JTextArea(5, 20);
            inputPanel.add(new JLabel("Role:"));
            inputPanel.add(addRoleArea);

            JButton addNewMember = new JButton("Add This Member");
            addNewMember.addActionListener(new AddNewMemberListener());
            inputPanel.add(addNewMember);

            frame.add(inputPanel, BorderLayout.SOUTH);
            frame.pack();
            frame.setVisible(true);
        }
    }

    private class AddNewMemberListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            memberTextArea.append("Member:\n");
        }
    }

    /**
     * actionListener for completing a task
     * Creates a check box and allows users to mark tasks as completed
     */
    private class CompleteTaskListener implements ActionListener {
        Task t;
        public CompleteTaskListener(Task task) {
            t = task;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            t.setCompleted(true);
        }
    }

    public void addTask(String title, String description) {
        Task newTask = new Task(title, 0);
        if (Main.ProjectTasks == null){
            Main.ProjectTasks = new TaskContainer();
        }
        Main.ProjectTasks.addTask(newTask);
    }

    /**
     * updates the task list with the new task
     */
    public void updateTaskList() {
        taskTextArea.setText("");

        for (int i = 0; i < Main.ProjectTasks.size(); i++) {
            Task task = Main.ProjectTasks.getTask(i);
            taskTextArea.append("   Is Completed?\nTask " + (i + 1) + ": " + task.getTaskID() +
                    "\nDescription: " + task.getDescription() + "\n\n");
            JCheckBox checkBox = new JCheckBox("Complete Task");
            checkBox.addActionListener(new CompleteTaskListener(task));
            checkBox.setSize(20, 20);
            taskTextArea.add(checkBox,i);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskManagerGUI());
    }

}
