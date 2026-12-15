package horse;

import horse.gameplay.Events;
import horse.gameplay.Locations;
import horse.support.Choice;
import horse.support.Util;
import java.util.Scanner;
import java.util.List;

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

    public static void main(String[] args) {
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
                    default:
                        Util.print("Unknown location: " + horse.getLocation());
                        Util.display();
                        return;
                }
            }
        }
    
        Util.print("Game over!");
        Util.display();
        scanner.close();
    }
}