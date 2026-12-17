package horse;

import horse.support.LootDrop;
import horse.support.Store;
import horse.support.Util;
import java.util.Random;
import java.util.LinkedHashMap;
import java.util.Map;

public class Horse {
    private String name;
    private boolean needsToPee;
    private String location;
    private String currentEvent;

    private Map<String, Store.ItemDetails> inventory = new LinkedHashMap<>();
    public Store testStore = Main.createTownStore();

    private boolean discoveredTown;
    private boolean bannedFromBar;
    private boolean isInJail;
    
    private int health = 0;
    private int money = 0;
    private int timesSearched;
    private int time;
    private int wanted;

    private Random rand = new Random();

    public Horse(String name) {
        this.health = 100;
        this.name = name;
        this.location = "fields";
        this.discoveredTown = false;
        this.time = 0000;
        this.timesSearched = 0;
        this.wanted = 0;
    }

    public Horse() {
        this("horse");
    }

    /* Getters */

    public int getHealth () {
        return health;
    }

    public int getMoney() {
        return money;
    }

    public String getLocation() {
        return location;
    }

    public boolean getDiscoveredTown() {
        return discoveredTown;
    }

    public boolean getBannedFromBar() {
        return bannedFromBar;
    }
        
    public String getTime() {
        int hours = time / 60;
        int minutes = time % 60;
        return String.format("%d:%02d", hours, minutes);
    }

    public String getCurrentEvent() { 
        return currentEvent; 
    }

    public Store.ItemDetails getItem(String item) {
        return inventory.getOrDefault(item, new Store.ItemDetails(0, 0));
    }

    public Map<String, Store.ItemDetails> getInventory() {
        return new LinkedHashMap<>(inventory);
    }

    public boolean getIsInJail() {
        return this.isInJail;
    }

    public int getWanted() {
        return this.wanted;
    }

    /* Setters */

    public void setHealth(int newHealth) {
        if (health == 100) {
            Util.print("Your health is already full!");
        }
        health = Math.max(0, Math.min(100, newHealth));
    }

    public void setMoney(int newMoney) {
        money = newMoney;
    }

    public void setName(String newName) {
        name = newName;
    }

    public void setCurrentEvent(String event) { 
        this.currentEvent = event; 
    }

    public void setLocation(String newLocation) {
        location = newLocation;
    }

    public void setDiscoveredTown(boolean discovered) {
        discoveredTown = discovered;
    }

    public void setBannedFromBar(boolean banned) {
        bannedFromBar = banned;
    }

    public void setIsInJail(boolean jail) {
        isInJail = jail;
    }

    public void setWanted(int wanted) {
        this.wanted = wanted;
    }

    /* Functions */

    public void takeDamage(int damage) {
        this.setHealth(this.getHealth() - damage);
    }

    public void increaseWanted(int wanted) {
        this.setWanted(this.getWanted() + wanted);
    }
    
    public void rollLoot(LootDrop... drops) {
        int roll = rand.nextInt(100); // 0 to 99
        int cumulative = 0;

        for (LootDrop drop : drops) {
            cumulative += drop.chance;
            if (roll < cumulative) {
                int amount = rand.nextInt(drop.maxAmount - drop.minAmount + 1) + drop.minAmount;
                if(drop.item.equals("money")) {
                    addMoney(amount);
                } else {
                    addItem(drop.item, amount);
                }
                Util.print(String.format(drop.message, amount));
                return;
            }
        }

        Util.print("You couldn't find anything.");
    }

    public void addItem(String item, int amount) {
        addItem(item, new Store.ItemDetails(amount, Store.getItemPrice(item)));
    }

    public void addItem(String item, Store.ItemDetails details) {
        Store.ItemDetails current = getItem(item);
        int cost = current.cost() > 0 ? current.cost() : details.cost();
        inventory.put(item, new Store.ItemDetails(current.amount() + details.amount(), cost));
    }

    public boolean removeItem(String item, int amount) {
        Store.ItemDetails current = getItem(item);
        if (amount <= 0 || current.amount() < amount) {
            return false;
        }

        inventory.put(item, new Store.ItemDetails(current.amount() - amount, current.cost()));
        return true;
    }

    public void addMoney(int amount) {
        money = Math.max(0, money + amount);
    }

    public void viewInventory() {
        int index = 1;
        for (Map.Entry<String, Store.ItemDetails> entry : inventory.entrySet()) {
            Util.print(String.format("%d. %s: %d", index++, entry.getKey(), entry.getValue().amount()));
        }
    }

    public void passTime(int minutesPassed) {
        if ((time + minutesPassed) >= 1440) {
            timesSearched = 0;
        }
        time = (time + minutesPassed) % 1440;
    }

    public void searchForItems(String location) {
        if (timesSearched >= 3) {
            Util.print("You're tired, maybe try tomorrow.");
            return;
        }

        switch (location) {
            case "fields":
                rollLoot(
                    new LootDrop("apple", 30, 1, 3, "You found %d apples!"),
                    new LootDrop("grass", 35, 1, 6, "You found %d grass!")
                );
                break;

            case "town":
                rollLoot(
                    new LootDrop("money", 20, 1, 10, "You found some loose change! You have gained $%d."),
                    new LootDrop("grass", 45, 1, 6, "You found %d grass!")
                );
                break;

            case "pub":
                Util.basicPrint("You found some beer!");
                Util.sleep(1500);
                Util.basicPrint("Uh oh.");
                Util.sleep(1000);
                Util.basicPrint("You just took that beer. That guy is NOT happy with you");
                Util.sleep(1500);
                setCurrentEvent("barFight");
                return;

            case "jail":
                rollLoot(
                    new LootDrop("gun", 10, 1, 1, "You found a gun!")
                );
                break;

            default:
                Util.print("Unknown location");
                return;
        }

        passTime(30);
        timesSearched++;
    }
}