import java.util.Locale;

public class StringsAndMethods {
    public static void main(String[] args) {
        String name = "Kushal Srivastava";


        name = name.toLowerCase();
        int index = name.indexOf(" ");
        int lastIndex = name.lastIndexOf("a");
        System.out.println(name);
        System.out.println(index);
        System.out.println(lastIndex);
        int length = name.length();
        System.out.println(length);

        name = name.trim();
        name = name.replace("o", "a");

        if(name.isEmpty()){
            System.out.println("Your name is empty");
        }
        else{
            System.out.println("Hello " + name);
        }

        if(name.contains(" ")){
            System.out.println("Your name contains a space");
        }
        else{
            System.out.println("Your name DOESN'T contain any spaces");
        }

        if(name.equalsIgnoreCase("password")){
            System.out.println("Your name can't be password");
        }
        else{
            System.out.println("Hello " + name);
        }
    }
}
