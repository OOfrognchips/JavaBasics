package a15_12_searchTextInArray;

import java.util.Scanner;

public class SearchTextInArray {

    public int findFirstPosition(String[] array, String text) {
        int output = 0;
        boolean found = false;
        for (int i = 0; i < array.length; i++) {

            String element = array[i].toLowerCase();
            String query = text.toLowerCase();

            if (element.contains(query)) {
                output = i;
                found = true;
                break;
            } else {
                continue;
            }
        }

        if (found == false) {
            output = -1;
        }

        return output;

    }

    public int[] findAllPositions(String[] array, String text) {
        int size = 0;
        int j = 0;

        for (int i = 0; i < array.length; i++) {
            String element = array[i].toLowerCase();
            String query = text.toLowerCase();

            if (element.contains(query)) {
                size += 1;
                continue;
            } else {
                continue;
            }
        }

        int[] output = new int[size];

        for (int i = 0; i < array.length; i++) {
            String element = array[i].toLowerCase();
            String query = text.toLowerCase();

            if (element.contains(query)) {
                output[j] = i;
                j++;
                continue;
            } else {
                continue;
            }
        }

        return output;

    }

    public String[] findAllElements(String[] array, String text) {
        int size = 0;
        int j = 0;

        for (int i = 0; i < array.length; i++) {
            String element = array[i].toLowerCase();
            String query = text.toLowerCase();

            if (element.contains(query)) {
                size += 1;
                continue;
            } else {
                continue;
            }
        }

        String[] output = new String[size];

        for (int i = 0; i < array.length; i++) {
            String element = array[i].toLowerCase();
            String query = text.toLowerCase();

            if (element.contains(query)) {
                output[j] = array[i];
                j++;
                continue;
            } else {
                continue;
            }
        }

        return output;

    }

    public static void main(String[] arguments) {
        SearchTextInArray program = new SearchTextInArray();
        Scanner input = new Scanner(System.in);

        String[] origin = { "Spirited Away", "My Neighbor Totoro",
            "Princess Mononoke", "Howl's Moving Castle", "Your Name",
            "A Silent Voice", "Akira", "Ghost in the Shell",
            "Weathering With You", "The Girl Who Leapt Through Time", "Paprika",
            "The Garden of Words", "My Hero Academia", "Castle in the Sky" };

        System.out.printf(
            "1. Find first position%n2. Find all positions%n3. Find all elements%n");

        int option = 0;

        while (true) {
            System.out.println("Option:");
            option = input.nextInt();

            if (option > 3 | option < 1) {
                continue;
            } else {
                break;
            }
        }

        System.out.println("Enter text to find:");
        String search = input.next();

        input.close();

        String output = "";

        if (option == 1) {
            System.out.println(program.findFirstPosition(origin, search));
        } else if (option == 2) {
            int[] destination = program.findAllPositions(origin, search);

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
        } else if (option == 3) {
            String[] destination = program.findAllElements(origin, search);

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

}
