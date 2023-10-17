package container;

import entities.Task;

import java.util.Dictionary;
import java.util.Hashtable;

public class TaskContainer {

    int size;

    private Dictionary<Integer, Task> tasks;

    public TaskContainer() {
        size = 0;
        tasks = new Hashtable<>();
    }

    public Task addTask(Task t){
        if ( tasks.get(t.getTaskID()) != null )
            return t;
        tasks.put(t.getTaskID(), t);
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

    //TODO add tests if time
}
