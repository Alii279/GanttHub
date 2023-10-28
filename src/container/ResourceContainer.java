package container;

import entities.Resource;

import java.util.Dictionary;
import java.util.Hashtable;

/**
 * A container for all the resources associated with a project.
 * Implements Singleton pattern
 */
public class ResourceContainer {

    private static ResourceContainer instance;

    Dictionary<Integer, Resource> resources;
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

    public void add(Resource res)
    {
        resources.put(res.getId(), res);
    }


}
