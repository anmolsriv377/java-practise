import java.util.Scanner;

public class Substring {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String email;
        System.out.print("Enter your email: ");
        email = sc.nextLine();
//        String domain = email.substring(20);
//        String username = email.substring(0, 19);  //here 19 being @ and end limit is exclusive and not inclusive

//        flexible
//        String username = email.substring(0, email.indexOf("@"));
//        String domain = email.substring(email.indexOf("@") + 1);
//        System.out.println(username);
//        System.out.println(domain);

        if (email.contains("@")){
            String username = email.substring(0, email.indexOf("@"));
            String domain = email.substring(email.indexOf("@") + 1);
            System.out.println(username);
            System.out.println(domain);
        }
        else{
            System.out.println("Email must contain @. Please enter vaild email");
        }

        sc.close();
    }
}
