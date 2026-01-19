import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        String day;
        System.out.print("Enter the day: ");
        day = scanner.nextLine();
//        System.out.println(day.substring(0,1).toUpperCase() + day.substring(1));

        switch (day.substring(0,1).toUpperCase() + day.substring(1)){
//            case "Monday" -> System.out.println("It's a weekday!!!");
//            case "Tuesday" -> System.out.println("It's a weekday!!!");
//            case "Wednesday" -> System.out.println("It's a weekday!!!");
//            case "Thursday" -> System.out.println("It's a weekday!!!");
//            case "Friday" -> System.out.println("It's a weekday!!!");

            //simplify
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" -> System.out.println("It's a weekday!!!");
//            case "Saturday" -> System.out.println("It's a weekend!!!");
//            case "Sunday" -> System.out.println("It's a weekend!!!");
            case "Saturday", "Sunday" -> System.out.println("It's a weekday!!!");
            default -> System.out.println(day + " is not a valid day! Enter a valid day!");
        }
    }
}
