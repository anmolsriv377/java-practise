import java.util.Scanner;

public class IfElseAndStrings {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name;
        int age;
        boolean isAlive;
        System.out.print("Enter your name: ");
        name = sc.nextLine();
        System.out.print("Enter your age: ");
        age = sc.nextInt();
        System.out.print("Are you alive? (true/false): ");
        isAlive = sc.nextBoolean();

        if (name.isEmpty()){
            System.out.println("You have not entered name");
        }
        else{
            System.out.println("Hello " + name + "!");
        }

        if (age >= 60){
            System.out.println("You are a senior citizen");
        }
        else if (age >=0 && age <= 10){
            System.out.println("You are a child");
        }
        else if (age < 0){
            System.out.println("You aren't born yet!");
        }
        else{
            System.out.println("You are an adult");
        }

        if (isAlive){
            System.out.println("You are alive!");
        }
        else{
            System.out.println("You are dead!💀");
        }

        sc.close();
    }
}
