package a15_05_countValuesInArray;

import java.util.Scanner;

public class CountValuesInArray {

    public static int countValues(double[] array, double value) {
        int count = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == value) {
                count += 1;
            }
        }

        return count;
    }

    public static void main(String[] arguments) {

        Scanner input = new Scanner(System.in);

        double[] numbers = new double[10];

        for (int i = 0; i < numbers.length; i++) {
            System.out.printf("Enter number [%d]:%n", i);
            double userInput = input.nextDouble();

            numbers[i] = userInput;
        }

        System.out.println("Number to search:");
        double userNumber = input.nextDouble();

        input.close();

        int count = countValues(numbers, userNumber);
        System.out.printf("%.1f appears %d times%n", userNumber, count);

    }

}
