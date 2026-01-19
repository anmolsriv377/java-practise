//import java.util.Scanner;
import java.util.*;

public class UserInput {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Input your number: ");
//        sc.nextLine();
        int number = sc.nextInt();
        System.out.println("Your number is " + number);
        Double num = sc.nextDouble();

        System.out.println("num is " + num);
        sc.nextLine(); // consume leftover newline
        String name = sc.nextLine();
        System.out.println("Name is: " + name);
        sc.close();
    }
}
