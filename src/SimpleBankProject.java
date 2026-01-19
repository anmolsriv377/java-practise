import java.util.Scanner;

public class SimpleBankProject {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double accountBalance = 0;
        double cashDeposit;
        double cashWithdrawal;
        int choice;

        System.out.println("***************************");
        System.out.println("Welcome to Gareeb Bank!!!");
        System.out.println("Current Balance: " + accountBalance);
        System.out.println("***************************");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit Cash");
        System.out.println("3. Withdraw Cash");
        System.out.println("4. Exit");
        System.out.println("***************************");


        do {
            System.out.println("Enter your choice(1 / 2 / 3 / 4) : " );
            choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("Your current balance is: " + accountBalance);
                    break;
                }
                case 2 -> {
                    System.out.println("Enter the amount you would like to deposit: ");
                    cashDeposit = sc.nextDouble();
                    if (cashDeposit > 0){
                        accountBalance += cashDeposit;
                        System.out.println("Great! Now your current account balance is: " + accountBalance);
                        break;
                    }
                    System.out.println("Amount entered can not be negative or zero. Enter valid amount!");
                    break;
                }
                case 3 -> {
                    while (true) {
                        System.out.println("Enter the amount you would like to withdraw(Should not be more than or equal to current balance): ");
                        cashWithdrawal = sc.nextDouble();
                        if (cashWithdrawal > 0 && cashWithdrawal <= accountBalance) {
                            accountBalance -= cashWithdrawal;
                            System.out.println("Great! Your cash withdrawal is: " + cashWithdrawal + " and your current balance now is: " + accountBalance);
                            break;

                        }
                        System.out.println("Enter a valid non negative cash withdrawal amount!!!");
                    }
                    break;
                }
                case 4 -> {
                    System.out.println("Thanks for using Gareeb Bank!");
                    break;
                }
                default -> System.out.println(choice + " is not a valid choice! Enter a valid choice!");
            }
        } while(choice != 4);

        sc.close();

    }

//    static void showBalance(){
//
//    }
//
//    static double deposit(){
//
//    }
//
//    static double
}
