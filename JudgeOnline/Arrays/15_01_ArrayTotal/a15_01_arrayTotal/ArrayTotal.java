package a15_01_arrayTotal;

public class ArrayTotal {

    public static void main(String[] arguments) {
        int numbers[] = { 5, 8, 12, 20, 7, 15, 32, 125, 555 };

        String output = "";
        int total = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (i == numbers.length - 1) {
                output += String.format("%d", numbers[i]);
            } else {
                output += String.format("%d, ", numbers[i]);
            }

            total += numbers[i];
        }

        System.out.printf("Array values: %s%n", output);
        System.out.printf("Total: %d%n", total);
    }

}
