package horse.support;

public class Choice {
    public final String label;
    public final Runnable action;

    public Choice(String label, Runnable action) {
        this.label = label;
        this.action = action;
    }
}