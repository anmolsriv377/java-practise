public class VariableArgumentsVarArgs {
    public static void main(String[] args) {
        // varargs = allow a method to accept a varying # of arguments
        //                  makes methods more flexible, no need for overloaded methods
        //                  java will pack the arguments into an array
        //                  ... (ellipsis)

//        static double add(int a, int b) {}
//        static double add(int a, int b, int c) {}
//        static double add(int a, int b, int c, int d) {}
//        static double add(int a, int b, int c, int d, int e) {}
//        static double add(int a, int b, int c, int d, int e, int f) {}

//        instead of method overloading

        display(1,2,3,4);
        System.out.println(add(1,2,3,4));
        System.out.println(average(1,2,3,4,5,6));

    }

    static void display(int... numbers){
        for (int number : numbers) System.out.println(number);
    }

    static int add(int... numbers){
        int sum = 0;
        for (int number : numbers) {
            sum += number;
        }
        return sum;
    }

    static double average(double... numbers){
        double sum = 0;
        for(double number: numbers)
            sum += number;
        return sum / numbers.length;
    }
}
