package a15_17_arrayWithUniqueNumbers;

public class ArrayWithUniqueNumbers {

    public static int countUniqueNumbers(int[] array) {
        int output = 0;

        for (int i = 0; i < array.length; i++) {
            boolean unique = true;

            for (int j = 0; j < i; j++) {
                if (array[i] == array[j]) {
                    unique = false;
                    break;
                }
            }

            if (unique == true) {
                output += 1;
            }
        }

        return output;
    }

    public static int[] arrayWithUniqueNumbers(int[] array) {
        int[] output = new int[countUniqueNumbers(array)];
        int k = 0;

        for (int i = 0; i < array.length; i++) {
            boolean unique = true;

            for (int j = 0; j < i; j++) {
                if (array[i] == array[j]) {
                    unique = false;
                    break;
                }
            }

            if (unique == true) {
                output[k] = array[i];
                k++;
            }
        }

        return output;
    }

    public static void main(String[] arguments) {

        int[] origin = { 5, 12, 5, 12, 5, 10, 10, 2 };

        String output = "";

        int[] destination = arrayWithUniqueNumbers(origin);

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
