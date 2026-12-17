package horse;

import horse.gameplay.Events;
import horse.gameplay.Locations;
import horse.support.Choice;
import horse.support.Util;
import horse.support.Store;
import java.util.Scanner;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;

public class Main {

    public static void runMenu(Scanner scanner, List<Choice> choices) {
        for (int i = 0; i < choices.size(); i++) {
            Util.print((i + 1) + ". " + choices.get(i).label);
        }
        Util.display();
    
        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();
            try {
                int pick = Integer.parseInt(input);
                if (pick >= 1 && pick <= choices.size()) {
                    choices.get(pick - 1).action.run();
                    return;
                }
            } catch (NumberFormatException ignored) {}
            Util.print("Please enter a number from 1 to " + choices.size() + ".");
            Util.display();
        }
    }

    public static void setup(Horse horse, Scanner scanner) {
        Util.clearScreen();
        Util.print("Welcome to Horse Simulator!");
        Util.print("You are a horse");
        Util.print("What is your name?");
        Util.display();

        System.out.print("> ");
        horse.setName(scanner.nextLine().trim());

        Util.sleep(500);
    }

    public static Store createTownStore() {
        Map<String, Store.ItemDetails> items = new LinkedHashMap<>();
        items.put("apple", new Store.ItemDetails(2, Store.getItemPrice("apple")));
        items.put("really cool sword", new Store.ItemDetails(1, Store.getItemPrice("really cool sword")));
        items.put("test2", new Store.ItemDetails(4, Store.getItemPrice("test2")));
        return new Store(items, "the market");
    }

    public static void main(String[] args) {
        Random rand = new Random();
        Scanner scanner = new Scanner(System.in);
        Horse horse = new Horse();
        setup(horse, scanner);
    
        while (horse.getHealth() > 0) {
            if (horse.getCurrentEvent() != null) {
                switch (horse.getCurrentEvent()) {
                    case "barFight":
                        Events.manageBarFight(horse, scanner);
                        break;
                    case "townStore":
                        Events.manageGenericStore(horse, scanner, horse.testStore);
                        break;
                    case "policeEncounter":
                        Events.managePoliceEncounter(horse, scanner);
                        break;
                    default:
                        Util.print("Unknown event: " + horse.getCurrentEvent());
                        horse.setCurrentEvent(null);
                }
            } else {
                switch (horse.getLocation()) {
                    case "fields":
                        Locations.manageFields(horse, scanner);
                        break;
                    case "town":
                        Locations.manageTown(horse, scanner);
                        break;
                    case "pub":
                        Locations.managePub(horse, scanner);
                        break;
                    case "inn":
                        Locations.manageInn(horse, scanner);
                        break;
                    case "jail":
                        Locations.manageJail(horse, scanner);
                        break;
                    default:
                        Util.basicPrint("Unknown location: " + horse.getLocation());
                        Util.display();
                        return;
                    }
            }
        }
    
        Util.basicPrint("Game over!");
        scanner.close();
    }
}