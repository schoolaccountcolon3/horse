public class Main {

    public static void print (String input) {
        System.out.println(input);
    }

    public static void intro () {
        print("Welcome to Horse Simulator!");
        print("You are a horse");
    }

    public static void Main () {
        
        Scanner scanner = new Scanner(System.in);

        intro();

        

        scanner.close();
    }
}