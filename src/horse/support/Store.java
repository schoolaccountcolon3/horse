package horse.support;

import java.util.Arrays;
import java.util.Random;
import java.util.LinkedHashMap;
import java.util.Map;

public class Store {

    private Map<String, Integer> items = new LinkedHashMap<>();
    
    public Store(Map<String, Integer> items) {
            this.items = items;
    }

    public Map<String, Integer> getItems() {
        return items;
    }

    public int getItem(String itemName) {
        return items.getOrDefault(itemName, 0);
    }

    public void setItem(String itemName, int amount) {
        items.put(itemName, amount);
    }
}