import java.util.Scanner;

public class NestedLoops {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int rows;
        int columns;
        char symbol;

        System.out.print("Enter the no. of rows: ");
        rows = sc.nextInt();
        System.out.println("Enter the no. of columns: ");
        columns = sc.nextInt();
        System.out.println("Enter the symbol to print: ");
        symbol = sc.next().charAt(0);

        for (int i = 1; i <= rows; i++){
            for (int j = 1; j <= columns; j++){
                System.out.print(symbol + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
