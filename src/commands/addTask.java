package commands;
import UI.Components.*;
import container.TaskContainer;
import startup.Main;

import javax.swing.AbstractAction;
import java.awt.event.ActionEvent;

public class addTask extends AbstractAction {
    private TaskManagerGUI taskManager; // Reference to the task manager

    public addTask(String name, TaskManagerGUI taskManager) {
        super(name);
        this.taskManager = taskManager;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Create a new task and add it to the task manager
        String task = "New Task";
        String description = "Task description";
        taskManager.addTask(task, description);

        if (Main.ProjectTasks == null){
            Main.ProjectTasks = new TaskContainer();
        }
        // Update the task list in the GUI
        //taskManager.updateTaskList();
    }
}
