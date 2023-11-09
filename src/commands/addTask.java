package commands;
import UI.Components.*;
import entities.Task;

import java.time.DateTimeException;
import java.time.LocalDate;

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
        try {
            t.setStartDate(LocalDate.parse(taskManager.getStartDateField().getText()));
        } catch (DateTimeException e) {
            t.setStartDate(null);
        }
        try {
            t.setEndDate(LocalDate.parse(taskManager.getEndDateField().getText()));
        } catch (DateTimeException e) {
            t.setEndDate(null);
        }
        try {
            t.setPriority(Integer.parseInt(taskManager.getPriorityField().getText()));
        } catch (NumberFormatException e) {
            t.setPriority(0);
        }
        taskManager.addTaskToContainer(t);
        taskManager.updateTaskList();
    }
}
