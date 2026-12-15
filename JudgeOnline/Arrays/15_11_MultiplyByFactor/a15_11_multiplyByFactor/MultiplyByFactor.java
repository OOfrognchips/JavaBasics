package a15_11_multiplyByFactor;

import java.util.Scanner;

public class MultiplyByFactor {

    public int[] multiplyByFactor(int[] array, int factor) {

        int[] output = array.clone();

        for (int i = 0; i < output.length; i++) {
            output[i] = output[i] * factor;
        }

        return output;
    }

    public static void main(String[] arguments) {
        MultiplyByFactor program = new MultiplyByFactor();
        Scanner input = new Scanner(System.in);

        int[] origin = { 21, 33, 45, 3, 12, -6, 12, 153, 211, 223, 15, 22, 43,
            -3, -6, 15 };

        System.out.println("Enter factor:");
        int factor = input.nextInt();
        input.close();

        String output = "";

        int[] destination = program.multiplyByFactor(origin, factor);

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
