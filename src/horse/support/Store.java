package horse.support;

import java.util.LinkedHashMap;
import java.util.Iterator;
import java.util.Map;

public class Store implements Iterable<String> {
    private static final Map<String, Integer> ITEM_PRICES = createItemPrices();

    private static Map<String, Integer> createItemPrices() {
        Map<String, Integer> prices = new LinkedHashMap<>();
        prices.put("apple", 50);
        prices.put("grass", 5);
        prices.put("wood", 20);
        prices.put("really cool sword", 100);
        prices.put("test2", 20);
        prices.put("gun", 200);
        return prices;
    }

    public static int getItemPrice(String itemName) {
        return ITEM_PRICES.getOrDefault(itemName, 0);
    }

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
    private String name;

    public Store() {
        this(new LinkedHashMap<>(), "store");
    }

    public Store(Map<String, ItemDetails> items, String name) {
        this.items = new LinkedHashMap<>(items);
        this.name = name;
    }

    public Map<String, ItemDetails> getItems() {
        return items;
    }

    public ItemDetails getItem(String itemName) {
        return items.getOrDefault(itemName, new ItemDetails(0, 0));
    }

    public String getName() {
        return name;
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