import java.util.Scanner;
import java.time.Duration;
import java.util.List;

public class Main {

    public static void print(String input) {
        System.out.println(input);
    }

    public static void clearScreen() {
        print("\033[H\033[2J");
        System.out.flush();
    }

    public static void sleep(int ms) {
        try {
            Thread.sleep(ms);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }

    public static void runMenu(Scanner scanner, List<Choice> choices) {
        for (int i = 0; i < choices.size(); i++) {
            print((i + 1) + ". " + choices.get(i).label);
        }
    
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
            print("Please enter a number from 1 to " + choices.size() + ".");
        }
    }

    public static void setup(Horse horse, Scanner scanner) {
        clearScreen();
        print("Welcome to Horse Simulator!");
        print("You are a horse");
        print("What is your name?");
        horse.setName(scanner.nextLine());

        sleep(500);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Horse horse = new Horse();
        setup(horse, scanner);
    
        while (horse.getHealth() > 0) {
            switch (horse.getLocation()) {
                case "fields":
                    Locations.manageFields(horse, scanner);
                    break;
                case "town":
                    Locations.manageTown(horse, scanner);
                    break;
                default:
                    print("Unknown location: " + horse.getLocation());
                    return;
            }
        }
    
        print("Game over!");
        scanner.close();
    }
}