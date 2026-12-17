package horse.gameplay;

import horse.Horse;
import horse.Main;
import horse.support.Choice;
import horse.support.Util;
import horse.support.LootDrop;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Random;

public class Locations {



    public static void manageGeneric(Horse horse, Scanner scan, List<Choice> choices, boolean showSearch) {
        Random rand = new Random();
        if (rand.nextInt(100) < horse.getWanted()) {
            horse.setCurrentEvent("policeEncounter");
            return;
        }

        Util.clearScreen();
        Util.print(String.format("You are in the %s. (Health: %d | Time: %s | Money: $%d)", horse.getLocation(), horse.getHealth(), horse.getTime(), horse.getMoney()));
        Util.print("What would you like to do?");

        if(showSearch) {
            choices.add(new Choice("Search for items", () -> {
                horse.searchForItems(horse.getLocation());
            }));
        }

        choices.add(new Choice("View Inventory", () -> {
            Util.clearScreen();
            horse.viewInventory();
            Util.basicPrint("Press Enter to exit");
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
                Util.basicPrint("You eat some grass, though you are already at full health.");
            } else {
                horse.setHealth(horse.getHealth() + 10);
                Util.basicPrint("You munch some grass. Health is now " + horse.getHealth() + ".");
            }
        }));

        choices.add(new Choice("Cut down a tree", () -> {
            horse.rollLoot(
                new LootDrop("wood", 90, 1, 4, "You cut down a tree and gained %d pieces of wood!")
            );
            horse.passTime(60);
        }));

        if (!horse.getDiscoveredTown()) {
            choices.add(new Choice("Look around", () -> {
                horse.setDiscoveredTown(true);
                Util.basicPrint("You squint across the horizon and discover a town!");
            }));
        } else {
            choices.add(new Choice("Go to town", () -> {
                horse.setLocation("town");
                horse.passTime(60);
                Util.basicPrint("You trot off toward the town.");
            }));
        }

        manageGeneric(horse, scan, choices, true);
    }

    public static void manageInn(Horse horse, Scanner scan) {
        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("Talk with receptionist", () -> {
            Util.basicPrint("this will do something at some point");
        }));


        choices.add(new Choice("Go to sleep", () -> {
            Util.basicPrint("How much would you like to sleep?");
            int minutes = scan.nextInt();
            horse.passTime(minutes);
            Util.basicPrint("You decide to take a nap.");
        }));

        choices.add(new Choice("Return to the town", () -> {
            horse.setLocation("town");
            Util.basicPrint("You leave the Inn.");
        }));

        manageGeneric(horse, scan, choices, false);
    }

    public static void manageTown(Horse horse, Scanner scan) {
        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("Go to the pub", () -> {
            if(horse.getBannedFromBar()) {
                Util.basicPrint("You are banned from the pub.");
            } else {
                horse.setLocation("pub");
                Util.basicPrint("You discover the local pub.");
            }
        }));

        choices.add(new Choice("Check out the local market", () -> {
            horse.setCurrentEvent("townStore");
            Util.basicPrint("You walk up to the market.");
        }));

        choices.add(new Choice("Go rest at the Inn", () -> {
            horse.setLocation("inn");
            Util.basicPrint("You decide to go get some sleep at the inn.");
        }));

        choices.add(new Choice("Visit the Jail", () -> {
            horse.setLocation("jail");
            Util.basicPrint("You go check out the local jail.");
        }));

        choices.add(new Choice("Return to the fields", () -> {
            horse.setLocation("fields");
            horse.passTime(60);
            Util.basicPrint("You trot back to the fields.");
        }));

        manageGeneric(horse, scan, choices, true);
    }

    public static void managePub(Horse horse, Scanner scan) {
        List<Choice> choices = new ArrayList<>();

        choices.add(new Choice("pee on the floor", () -> {
            Util.basicPrint("Why would you do that???");
        }));

        choices.add(new Choice("Leave the pub", () -> {
            horse.setLocation("town");
            Util.basicPrint("You trot back to the town center.");
        }));

        manageGeneric(horse, scan, choices, true);
    }

    public static void manageJail(Horse horse, Scanner scan) {
        Random rand = new Random();
        List<Choice> choices = new ArrayList<>();

        if (horse.getIsInJail()) {
            choices.add(new Choice("pee on the floor", () -> {
                Util.basicPrint("Why would you do that???");
            }));
            choices.add(new Choice("Try to escape", () -> {
                Util.basicPrint("You tried to escape");
                if (rand.nextInt(100) <= 90) {
                    Util.basicPrint("Escape attempt failed");
                    horse.takeDamage(5);
                } else {
                    Util.basicPrint("You escaped!");
                    horse.setIsInJail(false);
                    horse.increaseWanted(20);
                }
            }));
        } else {
            choices.add(new Choice("pee on the floor", () -> {
                Util.basicPrint("Why would you do that???");
            }));

            choices.add(new Choice("Leave the jail", () -> {
                horse.setLocation("town");
                Util.basicPrint("You trot back to the town center.");
            }));
        }

        manageGeneric(horse, scan, choices, true);
    }
}