
import java.util.Scanner;

public class Calculator {

    // Addition method
    int add(int a, int b) {
        return a + b;
    }

    // Subtraction method
    int subtract(int a, int b) {
        return a - b;
    }

    // Multiplication method
    int multiply(int a, int b) {
        return a * b;
    }

    // Division method
    double divide(int a, int b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero");
            return 0;
        }

        return (double) a / b;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating Calculator object
        Calculator calc = new Calculator();

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("\nAddition: " + calc.add(a, b));

        System.out.println("Subtraction: " + calc.subtract(a, b));

        System.out.println("Multiplication: " + calc.multiply(a, b));

        System.out.println("Division: " + calc.divide(a, b));

        sc.close();
    }
}
