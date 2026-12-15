package horse.support;

import java.util.ArrayList;
import java.util.List;

public class Util {
    private static final List<String> pendingLines = new ArrayList<>();

    public static void basicPrint(String input) {
        System.out.println(input);
    }

    public static void print(String input) {
        String[] lines = String.valueOf(input)
            .replace("\r\n", "\n")
            .replace('\r', '\n')
            .split("\n", -1);
        for (String line : lines) {
            pendingLines.add(line);
        }
    }

    public static void display() {
        if (pendingLines.isEmpty()) {
            return;
        }

        int width = 0;
        for (String line : pendingLines) {
            width = Math.max(width, line.length());
        }

        StringBuilder border = new StringBuilder("+");
        for (int i = 0; i < width + 2; i++) {
            border.append('—');
        }
        border.append('+');

        System.out.println();
        System.out.println(border);
        for (String line : pendingLines) {
            StringBuilder row = new StringBuilder("| ").append(line);
            for (int i = line.length(); i < width; i++) {
                row.append(' ');
            }
            row.append(" |");
            System.out.println(row);
        }
        System.out.println(border);
        pendingLines.clear();
    }

    public static void clearScreen() {
        display();
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void sleep(int ms) {
        try {
            Thread.sleep(ms);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
}
