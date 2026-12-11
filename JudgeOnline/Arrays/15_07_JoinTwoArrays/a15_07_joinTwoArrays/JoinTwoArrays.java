package a15_07_joinTwoArrays;

import java.util.Scanner;

public class JoinTwoArrays {

    public static double[] join(double[] a, double[] b) {
        int size = a.length + b.length;
        double[] output = new double[size];

        int j = 0;

        for (int i = 0; i < a.length; i++) {
            output[i] = a[i];
            j++;
        }

        for (int i = 0; i < b.length; i++) {
            output[j] = b[i];
            j++;
        }

        return output;
    }

    public static void main(String[] arguments) {

        double[] array1 =
            { 10.5, 7.4, 20.10, 35.32, 60.67, 9.21, 3.4, 53.6, 17.3, 87.8 };
        double[] array2 = { 12.6, 4.7, 1.31, 32.54, 60.4, 9.31, 134.0, 55.2,
            12.2, 43.6, 3.6 };

        double[] outputArray = join(array1, array2);

        String output = "";

        for (int i = 0; i < outputArray.length; i++) {
            String result = Double.toString(outputArray[i]);

            while (result.endsWith("0")) {
                if (result.endsWith(".0")) {
                    break;
                } else {
                    result = result.substring(0, result.length() - 1);
                    continue;
                }

            }

            if (i == outputArray.length - 1) {
                output += String.format("%s]", result);
            } else if (i == 0) {
                output += String.format("[%s, ", result);
            } else {
                output += String.format("%s, ", result);
            }
        }

        System.out.printf("%s%n", output);
    }

}
