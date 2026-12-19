package a15_16_countUniqueNumbers;

public class CountUniqueNumbers {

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

    public static void main(String[] arguments) {

        int[] origin = { 1, 3, 5, 12, 25, 44, -3, 0, 3, 6, 4, 3, 22, 3, 5, 7 };

        int destination = countUniqueNumbers(origin);
        System.out.println(destination);

    }

}
