package entities;


import java.util.*;

public class Task {


    //region private members
    static int taskCount = 0; //this is going to be tricky when loading a file ugh
    int taskID;
    String description;
    Dictionary<Integer, Task> subTasks;
    int priority;
    List<Object> assignees;

    List<Object> ressources;
    //resources
    //todo okay but how --some container


    //endregion

    //region Constructor
    public Task(String description, int priority) {

        this.taskID = taskCount;
        taskCount++;

        this.description = description;
        this.priority = priority;
        subTasks = new Hashtable<>();
        assignees = new ArrayList<>();
        ressources = new ArrayList<>();

    }

    public Task()
    {
        this("", 1);
    }

    //endregion

    //region Getters

    public String getDescription() {
        return description;
    }

    public Dictionary<Integer, Task> getSubTasks() {
        return subTasks;
    }

    public int getPriority() {
        return priority;
    }

    public List<Object> getAssignees() {
        return assignees;
    }

    public int getTaskID() {
        return taskID;
    }

    //endregion


    //region Setters

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public Task addSubTask(Task t)
    {
        subTasks.put(t.taskID, t);
        return t;
    }

    /**
     * Remove subtask of subID from this task
     * @param subID
     * @return the subtask removed if subtask is found, null otherwise
     */
    public Task removeSubTask(int subID)
    {
        Task t = subTasks.get(subID);
        if ( t != null) subTasks.remove(subID);
        return t;
    }

    public Task removeSubTask(Task t)
    {
        return removeSubTask(t.taskID);
    }



    //endregion
}
