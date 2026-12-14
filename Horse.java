import java.util.Arrays;

public class Horse {
    private int health;
    private String name;
    private boolean needsToPee;
    private String location;
    private String[] locations = {"fields", "town", "orange"};
    private boolean discoveredTown;

    public Horse(String name) {
        this.health = 100;
        this.name = name;
        this.location = "fields";
    }

    public Horse() {
        this("horse");
    }

    /* Getters */

    public int getHealth () {
        return health;
    }

    public String getLocation() {
        return location;
    }

    public boolean getDiscoveredTown() {
        return discoveredTown;
    }

    /* Setters */

    public void setHealth(int newHealth) {
        if (health == 100) {
            Main.print("Your health is already full!");
        }
        health = Math.max(0, Math.min(100, newHealth));
    }

    public void setName(String newName) {
        name = newName;
    }

    public void setLocation(String newLocation) {
        if(Arrays.asList(locations).contains(newLocation)) { 
            location = newLocation;
        }
    }

    public void setDiscoveredTown(boolean discovered) {
        discoveredTown = discovered;
    }
}