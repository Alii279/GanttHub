package UI.Components;
import commands.Command;
import container.TaskContainer;
import entities.Task;
import javax.swing.*;
import java.awt.*;

public class TaskManagerGUI {

    private TaskContainer taskList;
    private JTextArea taskTextArea;
    private JPanel taskOptionsArea;
    private JFrame frame;
    private JTextField titleField;
    private JTextField priorityField;
    private JTextArea descriptionArea;
    private JTextArea memberTextArea;

    /**
     * Constructor for the task manager
     * Creates areas for showing tasks and adding them
     */
    public TaskManagerGUI() {
        taskList = new TaskContainer();
        taskOptionsArea = new JPanel();

        taskOptionsArea.add(new JLabel("Task Options"));
        frame = new JFrame("Task Manager");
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

        priorityField = new JTextField(5);
        inputPanel.add(new JLabel("Priority (Integer):"));
        inputPanel.add(priorityField);

        descriptionArea = new JTextArea(5, 20);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionArea);

        memberTextArea = new JTextArea(5, 20);
        inputPanel.add(new JLabel("Members:"));
        inputPanel.add(memberTextArea);

        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(e -> executeCommand());
        inputPanel.add(addButton);

        frame.add(inputPanel, BorderLayout.SOUTH);
        frame.add(taskOptionsArea, BorderLayout.EAST);
        frame.pack();
        frame.setVisible(true);
    }

    private void executeCommand() {
        Command c = new Command(this) {};
        c.execute(this);
    }

    public JTextField getTitleField() {
        return titleField;
    }

    public JTextField getPriorityField() {
        return priorityField;
    }

    public JTextArea getDescriptionArea() {
        return descriptionArea;
    }

    public JTextArea getMemberTextArea() {
        return memberTextArea;
    }

    public TaskContainer getTaskList() {
        return taskList;
    }

    public JTextArea getTaskTextArea() {
        return taskTextArea;
    }

    public void addTaskToContainer(Task t){
        taskList.addTask(t);
    }

    public JPanel getTaskOptionsArea() {
        return taskOptionsArea;
    }

    public JFrame getFrame() {
        return frame;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskManagerGUI());
    }
}

