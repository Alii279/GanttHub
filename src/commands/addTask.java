package commands;
import UI.Components.*;
import entities.Task;

import javax.swing.*;

public class addTask extends Command {
    private TaskManagerGUI taskManager; // Reference to the task manager

    public addTask(TaskManagerGUI taskManager) {
        super(taskManager);
        this.taskManager = taskManager;
    }
    public void execute() {
        Task t = new Task();
        t.setTitle(taskManager.getTitleField().getText());
        t.setDescription(taskManager.getDescriptionArea().getText());
        t.setAssignees(taskManager.getMemberTextArea().getText());
        try {
            t.setPriority(Integer.parseInt(taskManager.getPriorityField().getText()));
        } catch (NumberFormatException e) {
            t.setPriority(0);
        }
        taskManager.addTaskToContainer(t);
        updateTaskList();
    }

    /**
     * updates the task list with the new task
     */
    public void updateTaskList() {
        taskManager.getTaskTextArea().setText("");
        JCheckBox checkBox = new JCheckBox();
        for (Task t:taskManager.getTaskList().getTasks()) {
            taskManager.getTaskTextArea().append("Is task completed: " + t.status() + "\nTask: " + t.getTitle()
                    + "\nID: " + t.getTaskID() + "\nDescription: " + t.getDescription() + "\nMembers: " +
                    t.getAssignees() + "\nPriority: " + t.getPriority() + "\nSubtasks: " + t.getSubTasks() + "\n\n");
            checkBox.setText("Complete task " + t.getTaskID());
            checkBox.addActionListener(e -> completeTask(t));
        }
        taskManager.getTaskOptionsArea().add(checkBox);
        taskManager.getFrame().pack();
    }

    private void completeTask(Task t) {
        t.setCompleted(true);
    }

}
