import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Locations {
    public static void manageGeneric(Horse horse, Scanner scan, List<Choice> choices) {
        Main.clearScreen();
        Main.print(String.format("You are in the %s. (Health: %d | Time: %s)", horse.getLocation(), horse.getHealth(), horse.getTime()));
        Main.print("What would you like to do?");

        choices.add(new Choice("Search for items", () -> {
            horse.searchForItems(horse.getLocation());
        }));

        choices.add(new Choice("View Inventory", () -> {
            Main.print("Nothing in your inventory yet.");
        }));

        Main.runMenu(scan, choices);
        Main.sleep(1000);
    }

    public static void manageFields(Horse horse, Scanner scan) {
        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("Eat grass (+10 health)", () -> {
            if (horse.getHealth() == 100) {
                Main.print("You eat some grass, though you are already at full health.");
            } else {
                horse.setHealth(horse.getHealth() + 10);
                Main.print("You munch some grass. Health is now " + horse.getHealth() + ".");
            }
        }));

        if (!horse.getDiscoveredTown()) {
            choices.add(new Choice("Look around", () -> {
                horse.setDiscoveredTown(true);
                Main.print("You squint across the horizon and discover a town!");
            }));
        } else {
            choices.add(new Choice("Go to town", () -> {
                horse.setLocation("town");
                Main.print("You trot off toward the town.");
            }));
        }

        manageGeneric(horse, scan, choices);
    }

    public static void manageTown(Horse horse, Scanner scan) {
        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("Return to the fields", () -> {
            horse.setLocation("fields");
            Main.print("You trot back to the fields.");
        }));

        manageGeneric(horse, scan, choices);
    }
}