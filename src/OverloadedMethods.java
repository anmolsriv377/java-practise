public class OverloadedMethods {
    public static void main(String[] args){

        System.out.println(add(1,2,3));

        // overloaded methods = methods that share the same name, but different parameters
        // signature = name + parameters

        String pizza = bakePizza("flat-bread", "mozzarella", "pepperoni");
        System.out.println(pizza);

    }

    static double add(int a, int b){
        return a + b;
    }
    static double add(int a, int b, int c){
        return a + b + c;
    }
    static double add(int a, int b, int c, int d){
        return a + b + c + d;
    }


    static String bakePizza(String bread){
        return bread + " pizza";
    }
    static String bakePizza(String bread, String cheese){
        return cheese + " " + bread + " pizza";
    }
    static String bakePizza(String bread, String cheese, String topping){
        return topping + " " + cheese + " " + bread + " pizza";
    }
}
