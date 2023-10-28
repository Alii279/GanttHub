package container;

import entities.Task;

import java.util.ArrayList;

public class TaskContainer {

    int size;

    private ArrayList<Task> tasks;

    public TaskContainer() {
        size = 0;
        tasks = new ArrayList<>();
    }

    public Task addTask(Task t){
        tasks.add(t);
        size++;
        return t;
    }

    public int size() {return size;}

    public Task removeTask(int subID)
    {
        Task t = tasks.get(subID);
        if ( t != null)
        {
            tasks.remove(subID);
            size--;
        }
        return t;
    }

    public Task getTask(int index){
        return tasks.get(index);
    }

    public Task removeTask(Task t)
    {
        return removeTask(t.getTaskID());
    }

    public Task getTask(int i) {
        return tasks.get(i);
    }

    public ArrayList<Task> getTasks() {
        return tasks;
    }
    //TODO add tests if time
}
