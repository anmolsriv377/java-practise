import java.util.Scanner;

public class UserInputExercise {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);

        double length;
        double breadth;
        double area;

        System.out.print("Enter the length: ");
        length = sc.nextDouble();

        System.out.print("Enter the breadth: ");
        breadth = sc.nextDouble();

        area = length * breadth;
        System.out.println("The area is: " + area + "cm²");

        sc.close();
    }
}
