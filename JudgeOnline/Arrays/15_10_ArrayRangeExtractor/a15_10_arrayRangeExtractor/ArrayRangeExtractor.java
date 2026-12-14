package a15_10_arrayRangeExtractor;

import java.util.Scanner;

public class ArrayRangeExtractor {

    public String[] extractRange(String[] array, int from, int to) {
        if (from > to) {
            int dummy = to;
            to = from;
            from = dummy;
        }

        if (from < 0) {
            from = 0;
        }

        if (to > array.length) {
            to = array.length - 1;
        }

        String[] output = new String[to - from + 1];

        for (int i = 0; i < output.length; i++) {
            output[i] = array[from + i];
        }

        return output;
    }

    public static void main(String[] arguments) {

        ArrayRangeExtractor program = new ArrayRangeExtractor();

        String[] origin = { "Iron Man", "Captain America", "Hulk", "Spider-Man",
            "Thor", "Black Widow", "Wolverine", "Deadpool", "Doctor Strange",
            "Black Panther" };

        Scanner input = new Scanner(System.in);

        System.out.println("Enter from:");
        int from = input.nextInt();

        System.out.println("Enter to:");
        int to = input.nextInt();

        input.close();

        String output = "";

        String[] destination = program.extractRange(origin, from, to);
        for (int i = 0; i < destination.length; i++) {
            if (i == destination.length - 1) {
                output += String.format("%s]", destination[i]);
            } else if (i == 0) {
                output += String.format("[%s, ", destination[i]);
            } else {
                output += String.format("%s, ", destination[i]);
            }
        }

        System.out.printf("%s%n", output);

    }

}
