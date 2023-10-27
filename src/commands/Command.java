package commands;

import UI.Components.TaskManagerGUI;

public abstract class Command {
    private TaskManagerGUI taskManagerGUI;
    public Command(TaskManagerGUI taskManager) {
        taskManagerGUI = taskManager;
    }

    public void execute(TaskManagerGUI taskManagerGUI) {
        addTask a = new addTask(taskManagerGUI);
        a.execute();
    }

    //https://refactoring.guru/design-patterns/command/java/example
    //consider also just extending java.lang.Runnable or javax.swing.Action
}