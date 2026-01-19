import java.util.Random;

public class RandomDatatypes {
    public static void main(String[] args){
        Random random = new Random();
        int age;
        int ageRange;
        int range;
        double doubleValue;
        boolean isHeads;
        age = random.nextInt();
        System.out.println(age);
        ageRange = random.nextInt(7);     //here if single entry then it is bound i.e., 0 to 6 here and 7 won't be there
        System.out.println(ageRange);
        range = random.nextInt(11,21);    //here in comma separated it is origin and bound i.e., 11 to 20 here and not 21
        System.out.println(range);
        doubleValue = random.nextDouble();
        System.out.println(doubleValue);  //for double random will be only between 0 to 1 i.e., only decimal value
        isHeads = random.nextBoolean();
        if(isHeads){
            System.out.println("Heads");
        }
        else{
            System.out.println("Tails");
        }
    }
}
