package a15_06_multiplesFinder;

// import java.util.Arrays;
import java.util.Scanner;

public class MultiplesFinder {

    public static int[] multiplesFinder(int[] array, int multiple) {
        int size = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % multiple == 0) {
                size += 1;
            } else {
                continue;
            }
        }

        int[] output = new int[size];

        int j = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % multiple == 0) {
                output[j] = array[i];
                j++;
            } else {
                continue;
            }
        }

        return output;
    }

    public static void main(String[] arguments) {

        Scanner input = new Scanner(System.in);

        int size = 0;

        while (true) {
            System.out.println("Enter number of items (greater than 0):");
            size = input.nextInt();

            if (size <= 0) {
                continue;
            } else {
                break;
            }
        }

        int[] storage = new int[size];

        for (int i = 0; i < storage.length; i++) {
            System.out.printf("Enter number [%d]:%n", i);
            int storageValue = input.nextInt();

            storage[i] = storageValue;
        }

        System.out.println("Enter the number to find multiples of:");
        int value = input.nextInt();

        input.close();

        // String array = Arrays.toString(multiplesFinder(storage, value));
        String output = "";
        int[] outputArray = multiplesFinder(storage, value);
        for (int i = 0; i < outputArray.length; i++) {
            if (i == outputArray.length - 1) {
                output += String.format("%d]", outputArray[i]);
            } else if (i == 0) {
                output += String.format("[%d, ", outputArray[i]);
            } else {
                output += String.format("%d, ", outputArray[i]);
            }
        }
        System.out.printf("%s%n", output);
    }

}
