import java.util.Arrays;
import java.util.Random;

public class Horse {
    private String name;
    private boolean needsToPee;
    private String location;
    private String currentEvent;
    private String[] locations = {"fields", "town", "pub"};
    private String[] items = {"apple", "money", "grass"};
    private boolean discoveredTown;
    
    private int health = 0;
    private int apple = 0; 
    private int money = 0; 
    private int grass = 0; 
    private int timesSearched;
    private int time;

    private Random rand = new Random();

    public Horse(String name) {
        this.health = 100;
        this.name = name;
        this.location = "fields";
        this.discoveredTown = false;
        this.time = 0000;
        this.timesSearched = 0;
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
        
    public String getTime() {
        int hours = time / 60;
        int minutes = time % 60;
        return String.format("%d:%02d", hours, minutes);
    }

    public String getCurrentEvent() { 
        return currentEvent; 
    }

    public int getItem(String item) {
        if(Arrays.asList(items).contains(item)) {
            switch(item) {
                case "apple":
                    return apple;
                case "money":
                    return money;
                case "grass":
                    return grass;
                default:
                    break;
            }
        }
        return -1;
    }

    /* Setters */

    public void setHealth(int newHealth) {
        if (health == 100) {
            Util.print("Your health is already full!");
        }
        health = Math.max(0, Math.min(100, newHealth));
    }

    public void setName(String newName) {
        name = newName;
    }

    public void setCurrentEvent(String event) { 
        this.currentEvent = event; 
    }

    public void setLocation(String newLocation) {
        if(Arrays.asList(locations).contains(newLocation)) { 
            location = newLocation;
        }
    }

    public void setDiscoveredTown(boolean discovered) {
        discoveredTown = discovered;
    }

    /* Functions */
    public void viewInventory() {
        int index = 1;
        for (String item : items) {
            Util.print(String.format("%d. %s: %d", index, item, getItem(item)));
            index++;
        }
    }

    public void passTime(int minutesPassed) {
        if ((time + minutesPassed) >= 1440) {
            timesSearched = 0;
        }
        time = (time + minutesPassed) % 1440;
    }

    public void searchForItems(String location) {
        if(timesSearched != 3) {
            switch (location) {
                case "fields":
                    int search = rand.nextInt(11);

                    if(search >= 8) { // 0-10, greater or equal to 8
                        int numApples = rand.nextInt(3) + 1; // 1-3
                        Util.print(String.format("You found %s apples!", numApples));
                        apple += numApples;
                    } else if(search >= 4) {
                        int numGrass = rand.nextInt(6) + 1; // 1-6
                        Util.print(String.format("You found %s grass!", numGrass));
                        grass += numGrass;
                    } else {
                        Util.print("You couldn't find anything.");
                    }
                    
                    passTime(30);
                    timesSearched++;
                    break;
                case "town":
                    break;
                case "pub": 
                    Util.print("You found some beer!");
                    Util.sleep(1500);
                    Util.print("Uh oh.");
                    Util.sleep(1000);
                    Util.print("You just took that beer. That guy is NOT happy with you");
                    Util.sleep(1500);
                    setCurrentEvent("barFight");
                    break;
                default:
                    Util.print("Unknown location");
                    return;
            }
        } else {
            Util.print("You're tired, maybe try tomorrow.");
        }
    }
}