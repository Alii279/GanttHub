package container;

import entities.Resource;
import entities.Task;

import java.util.ArrayList;
import java.util.Dictionary;
import java.util.Hashtable;
import java.util.Map;

/**
 * A container for all the resources associated with a project.
 * Implements Singleton pattern
 */
public class ResourceContainer {

    private static ResourceContainer instance;

    Map<Integer, Resource> resources;
    private ResourceContainer()
    {
        resources = new Hashtable<>();
    }

    public static ResourceContainer getInstance()
    {
        if( null == instance )
        {
            instance = new ResourceContainer();
        }
        return instance;
    }

    public Resource getResourceById(int id)
    {
        return resources.get(id);
    }


    public Resource removeResourceById(int id)
    {
        return resources.remove(id);
    }

    public ArrayList<Resource> getAllProjectResource()
    {
        ArrayList<Resource> list = new ArrayList<>();

        for ( Map.Entry<Integer, Resource> entry : resources.entrySet() )
        {
            list.add(entry.getValue());
        }

        return list;
    }

    public void add(Resource res)
    {
        resources.put(res.getId(), res);
    }


}
