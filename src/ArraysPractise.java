import java.util.Arrays;
public class ArraysPractise {
    public static void main(String[] args){
        String[] fruits = {"apple", "pineapple", "banana", "papaya"};

        System.out.println(fruits);  //will print memory address
        System.out.println(fruits[0]);

//        for(int i = 0; i < fruits.length; i++){
//            System.out.println(fruits[i]);
//        }

        Arrays.sort(fruits);  //Arrays class to access arrays methods
//        Arrays.fill(fruits, "KIWI");  //Fill all elements with any specific value


        //enhanced for loops, also called for-each loop
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
