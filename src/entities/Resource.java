package entities;

public class Resource {

    //region Private Properties
    /**
     * name of resource
     */
    String title;

    /**
     * unique id
     */
    int id;

    /**
     * cost of procurement i.e. how much money do we need to pay to get this
     */
    int cost;

    /**
     * hourly cost of using this resource (e.x. gas, staffing, etc.)
     */
    int useCost;

    /**
     * description of the resource
     */
    String description;
    //endregion


    //region Constructor

    public Resource(String title, int id, int cost, int useCost, String description) {
        this.title = title;
        this.id = id;
        this.cost = cost;
        this.useCost = useCost;
        this.description = description;
    }
    //endregion

    //region Getter

    public String getTitle() {
        return title;
    }

    public int getId() {
        return id;
    }

    public int getCost() {
        return cost;
    }

    public int getHourlyRuntimeCost() {
        return useCost;
    }

    public String getDescription() {
        return description;
    }

    //endregion
}
