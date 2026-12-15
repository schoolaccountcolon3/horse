package horse.gameplay;

import horse.Horse;
import horse.Main;
import horse.support.Choice;
import horse.support.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Events {
    public static void manageBarFight(Horse horse, Scanner scan) {
        Util.clearScreen();
        Util.print(String.format("BAR FIGHT! (Health: %d | Time: %s)", horse.getHealth(), horse.getTime()));
        Util.print("The angry patron swings at you! What do you do?");

        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("Dodge and apologize", () -> {
            Util.print("You duck gracefully. He calms down.");
            horse.setCurrentEvent(null);
        }));

        choices.add(new Choice("Kick him and run outside", () -> {
            Util.print("You knock over three tables and bolt out the door!");
            horse.setBannedFromBar(true);
            horse.setLocation("town");
            horse.setCurrentEvent(null);
        }));

        choices.add(new Choice("Take the hit", () -> {
            horse.setHealth(horse.getHealth() - 20);
            Util.print("Ouch! You stay in the fight.");
        }));

        Main.runMenu(scan, choices);
        Util.display();
        Util.sleep(1000);
    }
}