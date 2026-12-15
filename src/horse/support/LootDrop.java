package horse.support;

public class LootDrop {
    public final String item;
    public final int chance;
    public final int minAmount;
    public final int maxAmount;
    public final String message;

    public LootDrop(String item, int chance, int minAmount, int maxAmount, String message) {
        this.item = item;
        this.chance = chance;
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.message = message;
    }
}