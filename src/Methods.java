import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Methods {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

//        happyBirthday("Kushal", 25);
        int age;
        System.out.print("Enter your age: ");
        age = sc.nextInt();
        String message = checkAge(age) ? "You are eligible!!!" : "Fuck off";
        System.out.println(message);
    }

    static void happyBirthday(String name, int age) {
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday dear %s!\n", name);
        System.out.printf("You are %d years old!\n", age);
        System.out.println("Happy Birthday to you!");
    }


    static boolean checkAge(int age){
        return (age >= 18);
    }
}
