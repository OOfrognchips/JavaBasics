package a15_15_sumNeighbors;

import java.util.Scanner;

public class SumNeighbors {

    public static int sumNeighbors(int[] array, int pos) {

        int output = 0;

        if (array == null | array.length == 0) {
            output = -1;
        } else if (pos > array.length) {
            output = -1;
        } else if (pos == 0) {
            output = array[pos] + array[pos + 1];
        } else if (pos == array.length - 1) {
            output = array[pos - 1] + array[pos];
        } else {
            output = array[pos - 1] + array[pos] + array[pos + 1];
        }

        return output;

    }

    public static void main(String[] arguments) {

        Scanner input = new Scanner(System.in);

        int[] origin = { 5, 12, 33, 15, 55, 23, 20, 10, 2, 14, 8, 2, 11, 22 };

        int position = input.nextInt();

        input.close();

        System.out.println(sumNeighbors(origin, position));

    }

}
