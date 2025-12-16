import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.BiFunction;

public class Calculator{

    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        Map<String, BiFunction<Double, Double, Double>> operations = new HashMap<>();
        operations.put("+", (a,b)-> a+b);
        operations.put("-", (a,b)-> a-b);
        operations.put("*", (a,b)-> a*b);
        operations.put("/", (a, b)-> b!=0 ? a/b : Double.NaN);

        System.out.println("Enter the first operand");
        double num1 = sc.nextDouble();

        System.out.println("Enter the operator (+, -, *, /)");
        String op = sc.next();

        System.out.println("Enter the second operand");
        double num2 = sc.nextDouble();

        BiFunction<Double, Double, Double> operation = operations.get(op);

        if(operation != null){
            double result = operation.apply(num1, num2);
            System.out.println("The result is " + result);
        }
        else{
            System.out.println("Invalid operator. Please enter valid operator(+, -, *, /)");
        }
    }
}

