package a15_09_convertToUpperCase;

public class ConvertToUpperCase {

    public String[] convertToUpperCase(String[] array) {
        int size = array.length;

        String[] output = new String[size];

        for (int i = 0; i < output.length; i++) {
            String word = array[i].toUpperCase();
            output[i] = word;
        }

        return output;
    }

    public static void main(String[] arguments) {
        String[] publicArray = { "Iron Man", "Captain America", "Hulk",
            "Spider-Man", "Thor", "Black Widow", "Wolverine", "Deadpool",
            "Doctor Strange", "Black Panther" };

        ConvertToUpperCase program = new ConvertToUpperCase();

        String[] outputArray = program.convertToUpperCase(publicArray);
        String output = "";

        for (int i = 0; i < outputArray.length; i++) {
            if (i == outputArray.length - 1) {
                output += String.format("%s]", outputArray[i]);
            } else if (i == 0) {
                output += String.format("[%s, ", outputArray[i]);
            } else {
                output += String.format("%s, ", outputArray[i]);
            }
        }

        System.out.printf("%s%n", output);
    }

}
