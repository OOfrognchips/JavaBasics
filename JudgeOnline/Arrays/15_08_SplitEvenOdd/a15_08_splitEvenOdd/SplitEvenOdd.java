package a15_08_splitEvenOdd;

import java.util.Scanner;

public class SplitEvenOdd {

    // public static int[] splitArray(int[] data, boolean isEven) {
    public static int[] splitEvenOdd(int[] data, boolean isEven) {

        int[] storage = new int[] {};

        int countEven = 0;
        int countOdd = 0;

        for (int i = 0; i < data.length; i++) {
            if (data[i] % 2 == 0) {
                countEven += 1;
            } else {
                countOdd += 1;
            }
        }

        if (isEven) {
            storage = new int[countEven];
        } else {
            storage = new int[countOdd];
        }

        int j = 0;

        for (int i = 0; i < data.length; i++) {
            if (isEven) {
                if (data[i] % 2 == 0) {
                    storage[j] = data[i];
                    j++;
                }
            } else {
                if (data[i] % 2 != 0) {
                    storage[j] = data[i];
                    j++;
                }
            }
        }

        return storage;

    }

    public static void main(String[] arguments) {

        int[] publicStorage = { 1, 47, 11, 32, -60, 91, -34, 56, 77, 120, 240,
            -25, 16, 33, 145, 256 };

        Scanner input = new Scanner(System.in);

        // System.out.println("Even? (enter true or false):");
        System.out.println("Even? (enter true o false):");
        boolean userInput = input.nextBoolean();

        input.close();

        int[] outputArray = splitEvenOdd(publicStorage, userInput);
        String output = "";

        for (int i = 0; i < outputArray.length; i++) {
            if (i == outputArray.length - 1) {
                output += String.format("%d]", outputArray[i]);
            } else if (i == 0) {
                output += String.format("[%d, ", outputArray[i]);
            } else {
                output += String.format("%d, ", outputArray[i]);
            }
        }

        if (userInput == true) {
            System.out.printf("Even numbers: %s%n", output);
        } else {
            System.out.printf("Odd numbers: %s%n", output);
        }

    }

}
