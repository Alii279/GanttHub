package commands;

import UI.Components.TaskManagerGUI;
import container.TaskContainer;
import startup.Main;

import javax.swing.*;
import java.awt.event.ActionEvent;

public class checkTask extends AbstractAction {
    private TaskManagerGUI taskManager; // Reference to the task manager

    public checkTask(String name, TaskManagerGUI taskManager) {
        super(name);
        this.taskManager = taskManager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Create a new task and add it to the task manager
        String task = "New Task";
        String description = "Task description";
        taskManager.updateTaskList();

        if (Main.ProjectTasks == null){
            Main.ProjectTasks = new TaskContainer();
        }
        // Update the task list in the GUI
        taskManager.updateTaskList();
    }
}
