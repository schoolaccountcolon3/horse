package horse.gameplay;

import horse.Horse;
import horse.Main;
import horse.support.Choice;
import horse.support.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Locations {
    public static void manageGeneric(Horse horse, Scanner scan, List<Choice> choices, boolean showSearch) {
        Util.clearScreen();
        Util.print(String.format("You are in the %s. (Health: %d | Time: %s)", horse.getLocation(), horse.getHealth(), horse.getTime()));
        Util.print("What would you like to do?");

        if(showSearch) {
            choices.add(new Choice("Search for items", () -> {
                horse.searchForItems(horse.getLocation());
            }));
        }

        choices.add(new Choice("View Inventory", () -> {
            Util.clearScreen();
            horse.viewInventory();
            Util.print("Press Enter to exit");
            Util.display();
            scan.nextLine();
        }));

        Main.runMenu(scan, choices);
        Util.display();
        Util.sleep(1000);
    }

    public static void manageFields(Horse horse, Scanner scan) {
        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("Eat grass (+10 health)", () -> {
            if (horse.getHealth() == 100) {
                Util.print("You eat some grass, though you are already at full health.");
            } else {
                horse.setHealth(horse.getHealth() + 10);
                Util.print("You munch some grass. Health is now " + horse.getHealth() + ".");
            }
        }));

        if (!horse.getDiscoveredTown()) {
            choices.add(new Choice("Look around", () -> {
                horse.setDiscoveredTown(true);
                Util.print("You squint across the horizon and discover a town!");
            }));
        } else {
            choices.add(new Choice("Go to town", () -> {
                horse.setLocation("town");
                horse.passTime(60);
                Util.print("You trot off toward the town.");
            }));
        }

        manageGeneric(horse, scan, choices, true);
    }

    public static void manageInn(Horse horse, Scanner scan) {
        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("Talk with receptionist", () -> {
            Util.print("this will do something at some point");
        }));


        choices.add(new Choice("Go to sleep", () -> {
            horse.passTime(300);
            Util.print("You decide to take a nap.");
        }));

        choices.add(new Choice("Return to the town", () -> {
            horse.setLocation("town");
            Util.print("You leave the Inn.");
        }));

        manageGeneric(horse, scan, choices, false);
    }

    public static void manageTown(Horse horse, Scanner scan) {
        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("Go to the pub", () -> {
            if(horse.getBannedFromBar()) {
                Util.print("You are banned from the pub.");
            } else {
                horse.setLocation("pub");
                Util.print("You discover the local pub.");
            }
        }));

        choices.add(new Choice("Check out the local market", () -> {
            horse.setCurrentEvent("townStore");
            Util.print("You walk up to the market.");
        }));

        choices.add(new Choice("Go rest at the Inn", () -> {
            horse.setLocation("inn");
            Util.print("You decide to go get some sleep at the inn.");
        }));

        choices.add(new Choice("Return to the fields", () -> {
            horse.setLocation("fields");
            horse.passTime(60);
            Util.print("You trot back to the fields.");
        }));

        manageGeneric(horse, scan, choices, true);
    }

    public static void managePub(Horse horse, Scanner scan) {
        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("pee on the floor", () -> {
            Util.print("Why would you do that???");
        }));

        manageGeneric(horse, scan, choices, true);
    }
}