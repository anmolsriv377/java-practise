import java.util.Scanner;

public class MathClassAndMethods {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
//        System.out.println(Math.PI);
//        System.out.println(Math.E);
        double result;
        result = Math.pow(2, 5);
        result = Math. abs(-5);
        result = Math.sqrt(9);
        result = Math.round(3.14);
        result = Math.ceil(3.14);
        result = Math.floor(3.99);
        result = Math.max(10,20);
        result = Math.min(10,20);

        System.out.println(result);

        // Right angled triangle hypotenuse c = sqrt(a² + b²)
        double hypotenuse;
        double a;
        double b;
        System.out.print("Enter a: ");
        a = scanner.nextDouble();
        System.out.print("Enter b: ");
        b = scanner.nextDouble();
//        hypotenuse = Math.sqrt(Math.pow(a,2) + Math.pow(b,2));
        hypotenuse = Math.hypot(a, b);
        // or we can use Math.hypot(a,b) a specific method
        System.out.println("Hypotenuse is: " + hypotenuse);
        scanner.close();
    }
}
