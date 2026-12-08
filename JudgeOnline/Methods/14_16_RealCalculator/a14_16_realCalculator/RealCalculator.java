package a14_16_realCalculator;

import java.util.Scanner;

public class RealCalculator {

    public double add(double x, double y) {
        double result = x + y;
        return result;
    }

    public double subtract(double x, double y) {
        double result = x - y;
        return result;
    }

    public double multiply(double x, double y) {
        double result = x * y;
        return result;
    }

    public double divide(double x, double y) {
        double result = x / y;
        return result;
    }

    public double power(double x, double y) {
        double result = Math.pow(x, y);
        return result;
    }

    public double minimum(double x, double y) {
        double result = Math.min(x, y);
        return result;
    }

    public double maximum(double x, double y) {
        double result = Math.max(x, y);
        return result;
    }

    public static void main(String[] arguments) {
        RealCalculator program = new RealCalculator();

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the first number:");
        double x = input.nextDouble();

        System.out.println("Enter the second number:");
        double y = input.nextDouble();

        input.close();

        System.out.printf("Add = %.4f%n", program.add(x, y));
        System.out.printf("Subtract = %.4f%n", program.subtract(x, y));
        System.out.printf("Multiply = %.4f%n", program.multiply(x, y));
        System.out.printf("Divide = %.4f%n", program.divide(x, y));
        System.out.printf("Power = %.4f%n", program.power(x, y));
        System.out.printf("Minimum = %.1f%n", program.minimum(x, y));
        System.out.printf("Maximum = %.4f%n", program.maximum(x, y));
    }

}
