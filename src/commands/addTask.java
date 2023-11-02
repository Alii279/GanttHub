package commands;
import UI.Components.*;
import entities.Task;

import java.util.Date;

public class addTask extends Command {

    public addTask() {
        super();
    }

    @Override
    public void execute(TaskManagerGUI taskManager, Task ignoreThisTask) {
        Task t = new Task();
        t.setTitle(taskManager.getTitleField().getText());
        t.setDescription(taskManager.getDescriptionArea().getText());
        t.setAssignees(taskManager.getMemberTextArea().getText());
        t.setStartDate(taskManager.getStartDateField().getText());
        t.setEndDate(taskManager.getEndDateField().getText());
        try {
            t.setPriority(Integer.parseInt(taskManager.getPriorityField().getText()));
        } catch (NumberFormatException e) {
            t.setPriority(0);
        }
        taskManager.addTaskToContainer(t);
        taskManager.updateTaskList();
    }
}
