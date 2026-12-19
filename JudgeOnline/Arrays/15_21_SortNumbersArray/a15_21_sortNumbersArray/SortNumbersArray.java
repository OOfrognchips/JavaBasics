package a15_21_sortNumbersArray;

import java.util.Scanner;

public class SortNumbersArray {

    public int[] sortNumbersAsc(int[] array) {
        int[] output = array.clone();

        for (int i = 0; i < output.length - 1; i++) {
            for (int j = i + 1; j < output.length; j++) {
                if (output[i] > output[j]) {
                    int dummy = output[i];
                    output[i] = output[j];
                    output[j] = dummy;
                }
            }
        }

        return output;
    }

    public int[] sortNumbersDesc(int[] array) {
        int[] output = array.clone();

        for (int i = 0; i < output.length - 1; i++) {
            for (int j = i + 1; j < output.length; j++) {
                if (output[i] < output[j]) {
                    int dummy = output[i];
                    output[i] = output[j];
                    output[j] = dummy;
                }
            }
        }

        return output;
    }

    public static void main(String[] arguments) {

        SortNumbersArray program = new SortNumbersArray();
        Scanner input = new Scanner(System.in);

        int numberItems = 0;

        while (true) {
            System.out.println("Enter number of items (greater than 0):");
            numberItems = input.nextInt();

            if (numberItems <= 0) {
                continue;
            } else {
                break;
            }
        }

        int[] origin = new int[numberItems];

        for (int i = 0; i < origin.length; i++) {
            System.out.printf("Enter number [%d]:%n", i);
            origin[i] = input.nextInt();
        }

        System.out
            .printf("Choose the sorting order:%n1. Ascending%n2. Descending%n");
        int userOption = 0;
        while (true) {
            System.out.println("Option?");
            userOption = input.nextInt();

            if (userOption == 1 | userOption == 2) {
                break;
            } else {
                continue;
            }
        }

        String output = "";
        if (userOption == 1) {
            int[] destination = program.sortNumbersAsc(origin);
            if (destination.length != 0) {

                for (int i = 0; i < destination.length; i++) {
                    if (i == destination.length - 1) {
                        output += String.format("%s]", destination[i]);
                    } else if (i == 0) {
                        output += String.format("[%s, ", destination[i]);
                    } else {
                        output += String.format("%s, ", destination[i]);
                    }
                }
            } else {
                output = "[]";
            }

            System.out.printf("%s%n", output);
        } else if (userOption == 2) {
            int[] destination = program.sortNumbersDesc(origin);
            if (destination.length != 0) {

                for (int i = 0; i < destination.length; i++) {
                    if (i == destination.length - 1) {
                        output += String.format("%s]", destination[i]);
                    } else if (i == 0) {
                        output += String.format("[%s, ", destination[i]);
                    } else {
                        output += String.format("%s, ", destination[i]);
                    }
                }
            } else {
                output = "[]";
            }

            System.out.printf("%s%n", output);
        }

    }

}
