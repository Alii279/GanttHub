package commands;

import UI.Components.TaskManagerGUI;
import container.TaskContainer;
import startup.Main;
import java.awt.event.ActionEvent;

public class checkTask extends Command {
    private TaskManagerGUI taskManager; // Reference to the task manager

    public checkTask(TaskManagerGUI taskManager) {
        super(taskManager);
        this.taskManager = taskManager;
    }

    public void actionPerformed(ActionEvent e) {
        // Create a new task and add it to the task manager
        String task = "New Task";
        String description = "Task description";


        if (Main.ProjectTasks == null){
            Main.ProjectTasks = new TaskContainer();
        }
        // Update the task list in the GUI

    }
}