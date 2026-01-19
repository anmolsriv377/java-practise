import java.util.Scanner;
public class WhileLoops {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // EXAMPLE 1

        String name = "";

        while (name.isEmpty()) {
            System.out.print("Enter your name: ");
            name = scanner.nextLine();
        }

        System.out.println("Hello " + name);

        // EXAMPLE 2

        String response = "";

        while (!response.equals("Q")) {
            System.out.print("Press Q to quit: ");
            response = scanner.next().toUpperCase();
        }

        System.out.println("You have quit");

        //Example 3

        int number = 0;
        while(number <=1 || number >= 10){
            System.out.print("Enter a number between 1 - 10: ");
            number = scanner.nextInt();
        }
        System.out.println("You picked: " + number);

        scanner.close();
    }
}