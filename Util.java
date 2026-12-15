public class Util {
    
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
}
