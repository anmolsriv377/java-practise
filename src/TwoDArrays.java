import java.util.Scanner;

public class TwoDArrays {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
//        String[] fruits = {"apple", "banana", "kiwi"};
//        String[] vegetables = {"potato", "tomato", "okra"};
//        String[] meats = {"chicken", "fish", "pork"};

//        String[][] groceries = {fruits, vegetables, meats};

        String[][] groceries = {{"apple", "banana", "kiwi"},
                               {"potato", "tomato", "okra"},
                               {"chicken", "fish", "pork"}};

//        groceries[2][1] = "eggs";

        for(String[] foods: groceries) {
            for (String food : foods)
                System.out.print(food + " ");
            System.out.println();
        }

        int m, n;
        System.out.print("Enter the no. of rows: ");
        m = scanner.nextInt();
        System.out.print("Enter the no. of columns: ");
        n = scanner.nextInt();
        char[][] telephone = new char[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                telephone[i][j] = scanner.next().charAt(0);
            }
        }

        for(char[] row : telephone) {
            for (char ch : row)
                System.out.print(ch + " ");
            System.out.println();
        }

        scanner.close();
    }
}
