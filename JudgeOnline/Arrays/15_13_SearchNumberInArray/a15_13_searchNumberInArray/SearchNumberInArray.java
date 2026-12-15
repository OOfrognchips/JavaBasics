package a15_13_searchNumberInArray;

import java.util.Scanner;

public class SearchNumberInArray {

    public int findFirstPosition(int[] array, int number) {
        int output = 0;
        boolean found = false;

        for (int i = 0; i < array.length; i++) {
            if (number == array[i]) {
                output = i;
                found = true;
                break;
            }
        }

        if (found == false) {
            output = -1;
        }

        return output;
    }

    public int[] findAllPositions(int[] array, int number) {
        int size = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == number) {
                size += 1;
            }
        }

        int[] output = new int[size];
        int j = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == number) {
                output[j] = i;
                j++;
            }
        }

        return output;
    }

    public static void main(String[] arguments) {

        SearchNumberInArray program = new SearchNumberInArray();
        Scanner input = new Scanner(System.in);

        int origin[] = { 1, 3, 5, 12, 25, 44, -3, 0, 3, 6, 4, 3, 22, 3, 5, 7 };

        System.out.printf("1. Find first position%n2. Find all positions%n");

        int option = 0;

        while (true) {
            System.out.println("Option:");
            option = input.nextInt();

            if (option > 2 | option < 1) {
                continue;
            } else {
                break;
            }
        }

        System.out.println("Enter number to find:");
        int search = input.nextInt();

        input.close();

        if (option == 1) {

            int destination = program.findFirstPosition(origin, search);

            System.out.printf("%d%n", destination);

        } else if (option == 2) {

            String output = "";

            int[] destination = program.findAllPositions(origin, search);

            if (destination.length != 0) {

                for (int i = 0; i < destination.length; i++) {
                    if (i == destination.length - 1) {
                        output += String.format("%d]", destination[i]);
                    } else if (i == 0) {
                        output += String.format("[%d, ", destination[i]);
                    } else {
                        output += String.format("%d, ", destination[i]);
                    }
                }
            } else {
                output = "[]";
            }

            System.out.printf("%s%n", output);

        }

    }

}
