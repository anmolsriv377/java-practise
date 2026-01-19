import java.util.Scanner;

public class ArrayUserInput {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.print("Enter the no. of elements: ");
        n = scanner.nextInt();
        String[] names = new String[n];
        int[] numbers = new int[5];
        numbers[0] = 5;
        numbers[1] = 10;


        for(int i = 0; i < n; i++){
            names[i] = scanner.next();
        }

        for(String name : names){
            System.out.println(name);
        }

        //Search in array
        int[] nos;
        nos = new int[5];
        nos = new int[]{1,2,3,4,5};
        String[] fruits = {"apple", "mango", "banana", "kiwi"};
        int target = 3;
        String find = "banana";
        boolean isFound = false;
        for(int i = 0; i < nos.length; i++){
            if(target == nos[i]) {
                isFound = true;
                System.out.println("Target found" + nos[i]);
                break;
            }
        }
        for(int i = 0; i < fruits.length; i++){
            if(find.equals(fruits[i])) {
                isFound = true;
                System.out.println("String found: " + fruits[i]);
                break;
            }
        }
        if(!isFound)
            System.out.println("Not found");


        scanner.close();
    }
}
