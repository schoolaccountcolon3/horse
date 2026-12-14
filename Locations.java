import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Locations {
    public static void manageFields(Horse horse, Scanner scan) {
        Main.clearScreen();
        Main.print(String.format("You are in the %s. (Health: %d)", horse.getLocation(), horse.getHealth()));
        Main.print("What would you like to do?");

        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("Eat grass (+10 health)", () -> {
            horse.setHealth(horse.getHealth() + 10);
            if(horse.getHealth() != 100) {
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

        Main.runMenu(scan, choices);
        Main.sleep(1000);
    }

    public static void manageTown(Horse horse, Scanner scan) {
        Main.clearScreen();
        Main.print("You are in the town. What would you like to do?");

        List<Choice> choices = new ArrayList<>();
        choices.add(new Choice("Return to the fields", () -> horse.setLocation("fields")));

        Main.runMenu(scan, choices);
    }
}