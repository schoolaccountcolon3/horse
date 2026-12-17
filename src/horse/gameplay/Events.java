package horse.gameplay;

import horse.Horse;
import horse.Main;
import horse.support.Choice;
import horse.support.Store;
import horse.support.Util;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Random;

public class Events {
    public static void manageGenericStore(Horse horse, Scanner scan, Store store) {
        Util.clearScreen();
        Util.print(String.format("Welcome to %s! (Money: $%d | Time: %s)", store.getName(), horse.getMoney(), horse.getTime()));

        List<Choice> choices = new ArrayList<>();
        choices.add(new Choice("Buy items", () -> manageStoreBuy(horse, scan, store)));
        choices.add(new Choice("Sell items", () -> manageStoreSell(horse, scan, store)));
        choices.add(new Choice(String.format("Leave %s", store.getName()), () -> horse.setCurrentEvent(null)));

        Main.runMenu(scan, choices);
        Util.display();
        Util.sleep(1000);
    }

    private static void manageStoreBuy(Horse horse, Scanner scan, Store store) {
        Util.clearScreen();
        Util.print(String.format("Items for sale (Money: $%d)", horse.getMoney()));

        List<Choice> choices = new ArrayList<>();
        for (String item : store) {
            Store.ItemDetails details = store.getItem(item);
            if (details.amount() <= 0) {
                continue;
            }

            choices.add(new Choice(String.format("%s: $%d | %d left", item, details.cost(), details.amount()), () -> {
                Store.ItemDetails current = store.getItem(item);
                if (current.amount() <= 0) {
                    Util.basicPrint(item + " is sold out.");
                    return;
                }
                if (horse.getMoney() < current.cost()) {
                    Util.basicPrint("You don't have enough money to buy " + item + ".");
                    return;
                }

                store.setItemAmount(item, current.amount() - 1);
                horse.addItem(item, new Store.ItemDetails(1, current.cost()));
                horse.setMoney(horse.getMoney() - current.cost());
                Util.basicPrint("You bought " + item + ".");
            }));
        }

        choices.add(new Choice("Back", () -> {}));

        Main.runMenu(scan, choices);
    }

    private static void manageStoreSell(Horse horse, Scanner scan, Store store) {
        Util.clearScreen();
        Util.print(String.format("Items to sell (Money: $%d)", horse.getMoney()));

        List<Choice> choices = new ArrayList<>();
        for (String item : horse.getInventory().keySet()) {
            Store.ItemDetails details = horse.getItem(item);
            if (details.amount() <= 0 || details.cost() <= 0) {
                continue;
            }

            int sellPrice = Math.max(1, details.cost() / 2);
            choices.add(new Choice(String.format("%s: $%d each | %d owned", item, sellPrice, details.amount()), () -> {
                if (horse.removeItem(item, 1)) {
                    Store.ItemDetails currentStock = store.getItem(item);
                    if (currentStock.cost() <= 0) {
                        store.setItemCost(item, details.cost());
                    }
                    store.setItemAmount(item, currentStock.amount() + 1);
                    horse.addMoney(sellPrice);
                    Util.basicPrint("You sold " + item + " for $" + sellPrice + ".");
                }
            }));
        }

        if (choices.isEmpty()) {
            Util.print("You don't have any items to sell.");
        }
        choices.add(new Choice("Back", () -> {}));

        Main.runMenu(scan, choices);
    }

    public static void manageBarFight(Horse horse, Scanner scan) {
        Util.clearScreen();
        Util.print(String.format("BAR FIGHT! (Health: %d | Time: %s)", horse.getHealth(), horse.getTime()));
        Util.print("The angry patron swings at you! What do you do?");

        List<Choice> choices = new ArrayList<>();

        if (horse.getItem("really cool sword").amount() > 0) {
            choices.add(new Choice("Fight Back (Sword)", () -> {
                Util.basicPrint("You hit the man with your sword, injuring him.");
                Util.sleep(1000);
                Util.basicPrint("Oh oh. You gotta get out of here.");
                Util.sleep(1000);
                Util.basicPrint("You run back to the town, unsure where to go now.");
                Util.sleep(1000);
                horse.setCurrentEvent(null);
                horse.setBannedFromBar(true);
                horse.increaseWanted(30);
                horse.setLocation("town");
            }));
        }

        choices.add(new Choice("Dodge and apologize", () -> {
            Util.basicPrint("You duck gracefully. He calms down.");
            horse.setCurrentEvent(null);
        }));

        choices.add(new Choice("Kick him and run outside", () -> {
            Util.basicPrint("You knock over three tables and bolt out the door!");
            horse.setBannedFromBar(true);
            horse.setLocation("town");
            horse.setCurrentEvent(null);
        }));

        choices.add(new Choice("Take the hit", () -> {
            horse.setHealth(horse.getHealth() - 20);
            Util.basicPrint("Ouch! You stay in the fight.");
        }));

        Main.runMenu(scan, choices);
        Util.display();
        Util.sleep(1000);
    }

    public static void managePoliceEncounter(Horse horse, Scanner scan) {
        Util.clearScreen();
        Util.print("Suddenly, you are approached by a sherrif.");
        Util.print("What do you do?");

        List<Choice> choices = new ArrayList<>();

        if (horse.getItem("really cool sword").amount() > 0) {
            choices.add(new Choice("Fight Back (Sword)", () -> {
                Util.basicPrint("You hit the man with your sword, injuring him.");
                Util.sleep(1000);
                Util.basicPrint("Oh oh. You gotta get out of here.");
                Util.sleep(1000);
                Util.basicPrint("You run back to the town, unsure where to go now.");
                Util.sleep(1000);
                horse.setCurrentEvent(null);
                horse.setBannedFromBar(true);
                horse.increaseWanted(30);
                horse.setLocation("town");
            }));
        }

        choices.add(new Choice("Dodge and apologize", () -> {
            Util.basicPrint("You duck gracefully. He calms down.");
            horse.setCurrentEvent(null);
        }));

        choices.add(new Choice("Kick him and run outside", () -> {
            Util.basicPrint("You knock over three tables and bolt out the door!");
            horse.setBannedFromBar(true);
            horse.setLocation("town");
            horse.setCurrentEvent(null);
        }));

        choices.add(new Choice("Take the hit", () -> {
            horse.setHealth(horse.getHealth() - 20);
            Util.basicPrint("Ouch! You stay in the fight.");
        }));

        Main.runMenu(scan, choices);
        Util.display();
        Util.sleep(1000);
    }
}