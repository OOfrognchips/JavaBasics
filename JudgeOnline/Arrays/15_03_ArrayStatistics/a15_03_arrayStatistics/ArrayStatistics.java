package a15_03_arrayStatistics;

import java.util.Scanner;

public class ArrayStatistics {

    public static double sumArray(double[] x) {
        double output = 0;

        for (int i = 0; i < x.length; i++) {
            output += x[i];
        }

        return output;
    }

    public static double meanArray(double[] x) {
        double output = sumArray(x) / x.length;

        return output;
    }

    public static double maxValueArray(double[] x) {
        double max = x[0];

        for (int i = 0; i < x.length; i++) {
            if (x[i] > max) {
                max = x[i];
            }
        }

        return max;
    }

    public static double minValueArray(double[] x) {
        double min = x[0];

        for (int i = 0; i < x.length; i++) {
            if (x[i] < min) {
                min = x[i];
            }
        }

        return min;
    }

    public static void main(String[] arguments) {
        Scanner input = new Scanner(System.in);

        int length = 0;

        while (true) {
            System.out.println("Enter number of items (greater than 0):");
            length = input.nextInt();

            if (length <= 0) {
                continue;
            } else if (length > 0) {
                break;
            }
        }

        double[] numbers = new double[length];

        for (int i = 0; i < numbers.length; i++) {
            System.out.printf("Enter number [%d]:%n", i);
            double numberInput = input.nextDouble();

            numbers[i] = numberInput;
        }

        input.close();

        if (sumArray(numbers) % 1 == 0) {
            System.out.printf("Sum array = %.1f%n", sumArray(numbers));
        } else {
            System.out.printf("Sum array = %.2f%n", sumArray(numbers));
        }

        if (sumArray(numbers) % 1 == 0) {
            System.out.printf("Mean value = %.1f%n", meanArray(numbers));
        } else {
            System.out.printf("Mean value = %.2f%n", meanArray(numbers));
        }

        if (sumArray(numbers) % 1 == 0) {
            System.out.printf("Max value = %.1f%n", maxValueArray(numbers));
        } else {
            System.out.printf("Max value = %.2f%n", maxValueArray(numbers));
        }

        if (sumArray(numbers) % 1 == 0) {
            System.out.printf("Min value = %.1f%n", minValueArray(numbers));
        } else {
            System.out.printf("Min value = %.2f%n", minValueArray(numbers));
        }

    }

}
