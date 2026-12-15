package horse.support;

import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Map;

public class Store implements Iterable<String> {

    public static final class ItemDetails {
        private final int amount;
        private final int cost;

        public ItemDetails(int amount, int cost) {
            this.amount = amount;
            this.cost = cost;
        }

        public int amount() {
            return amount;
        }

        public int cost() {
            return cost;
        }
    }

    private final Map<String, ItemDetails> items;

    public Store() {
        this(new LinkedHashMap<>());
    }

    public Store(Map<String, ItemDetails> items) {
        this.items = new LinkedHashMap<>(items);
    }

    public Map<String, ItemDetails> getItems() {
        return items;
    }

    public ItemDetails getItem(String itemName) {
        return items.getOrDefault(itemName, new ItemDetails(0, 0));
    }

    @Override
    public Iterator<String> iterator() {
        return items.keySet().iterator();
    }

    public void setItemAmount(String itemName, int amount) {
        ItemDetails current = getItem(itemName);
        items.put(itemName, new ItemDetails(amount, current.cost()));
    }

    public void setItemCost(String itemName, int cost) {
        ItemDetails current = getItem(itemName);
        items.put(itemName, new ItemDetails(current.amount(), cost));
    }
}