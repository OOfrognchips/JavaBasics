package a15_02_arrayTotalRange;

import java.util.Scanner;

public class ArrayTotalRange {

    public static void main(String[] arguments) {
        Scanner input = new Scanner(System.in);

        int numbers[] = { 25, 32, 10, 27, 65, 21, 12, 33, 54 };

        String output = "";
        int total = 0;

        System.out.println("Enter the first element:");
        int first = input.nextInt();

        System.out.println("Enter the last element:");
        int second = input.nextInt();

        input.close();

        boolean valid1 = first < 0 | first > numbers.length;
        boolean valid2 = second < 0 | second > numbers.length;

        if (valid1 == true) {
            System.out.println("First element is out of range.");
        }

        if (valid2 == true) {
            System.out.println("Last element is out of range.");
        }

        if (valid1 == false & valid2 == false) {
            for (int i = first; i <= second; i++) {
                if (i == second) {
                    output += numbers[i];
                } else {
                    output += String.format("%d, ", numbers[i]);
                }

                total += numbers[i];
            }

            System.out.printf("Range values: %s%n", output);
            System.out.printf("Total: %d%n", total);

        }
    }

}
