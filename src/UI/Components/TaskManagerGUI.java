package UI.Components;
import commands.addMember;
import container.TaskContainer;
import entities.Member;
import entities.Task;
import javax.swing.*;
import javax.swing.text.WrappedPlainView;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import startup.Main;

public class TaskManagerGUI {

    private TaskContainer taskList;
    private JTextArea taskTextArea;
    private JPanel taskOptionsArea;

    /**
     * Constructor for the task manager
     * Creates areas for showing tasks and adding them
     */
    public TaskManagerGUI() {
        taskList = new TaskContainer();
        taskOptionsArea = new JPanel();

        taskOptionsArea.add(new JLabel("Task Options"));
        JFrame frame = new JFrame("Task Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        taskTextArea = new JTextArea(15, 40);
        taskTextArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(taskTextArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        JPanel inputPanel = new JPanel();
        JTextField titleField = new JTextField(20);
        inputPanel.add(new JLabel("Title:"));
        inputPanel.add(titleField);

        JTextArea descriptionArea = new JTextArea(5, 20);
        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionArea);

        JButton memberButton = new JButton("Add Members");
        memberButton.addActionListener(new AddMemberListener());
        inputPanel.add(memberButton);

        JButton addButton = new JButton("Add Task");
        addButton.addActionListener(new AddTaskListener());
        inputPanel.add(addButton);

        frame.add(inputPanel, BorderLayout.SOUTH);
        frame.add(taskOptionsArea, BorderLayout.EAST);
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
            Task newTask = new Task();
            taskList.addTask(newTask);
            updateTaskList();
        }
    }

    private class AddMemberListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            addMember member = new addMember();
            member.setFrame();
            ArrayList<Member> memberArrayList = member.getMembers();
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
        Task newTask = new Task();
        newTask.setTitle(title);
        newTask.setDescription(description);
        newTask.setPriority(0);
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
        JCheckBox checkBox = new JCheckBox();
        for (Task t:taskList.getTasks()) {
            taskTextArea.append("Is task completed?" + t.status() + "\nTask: " + t.getTitle() + "\nID: " +
                    t.getTaskID() + "\nDescription: " + t.getDescription() + "\nMembers: " +
                    t.getAssignees() + "\nPriority: " + t.getPriority() + "\nSubtasks: " +
                    t.getSubTasks() + "\n\n");
            checkBox.setText("Complete task " + t.getTaskID());
            checkBox.addActionListener(new CompleteTaskListener(t));
        }
        taskOptionsArea.add(checkBox);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TaskManagerGUI());
    }

}
