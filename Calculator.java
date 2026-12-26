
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

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = sc.next().charAt(0);

        // Performing selected operation
        switch (operator) {

            case '+':
                System.out.println("Addition: " + calc.add(a, b));
                break;

            case '-':
                System.out.println("Subtraction: " + calc.subtract(a, b));
                break;

            case '*':
                System.out.println("Multiplication: " + calc.multiply(a, b));
                break;

            case '/':
                if (b == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println("Division: " + calc.divide(a, b));
                }
                break;

            default:
                System.out.println("Invalid operator!");
        }

        sc.close();
    }
}
