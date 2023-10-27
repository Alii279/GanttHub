package commands;

import UI.Components.TaskManagerGUI;
import entities.Task;

public class removeTask extends Command {
    private TaskManagerGUI taskManager; // Reference to the task manager

    public removeTask() {
        super();
    }
    @Override
    public void execute(TaskManagerGUI taskManagerGUI, Task t) {
    }
}