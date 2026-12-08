package a14_19_carRegistration;

import java.util.Scanner;

public class CarRegistration {

    public final static CarRegistration program = new CarRegistration();

    public boolean isValid(String str) {
        boolean output = true;

        if (str.length() > 7 | str.length() < 7) {
            output = false;
        } else if (str.length() == 7) {
            String id_digits = "";
            String id_letters = "";

            String disallowed_letters = "AEIOUÑQÇ";

            for (int i = 0; i < str.length(); i++) {
                // System.out.print(str.charAt(i));
                char character1 = str.charAt(i);

                if (i < 4) {
                    if (Character.isDigit(character1)) {
                        // id_digits += character1;
                    } else if (!Character.isDigit(character1)) {
                        output = false;
                        break;
                    }
                } else if (i >= 4) {
                    if (Character.isLetter(character1)) {
                        // id_letters += character1;

                        for (int j = 0; j < disallowed_letters.length(); j++) {
                            char character2 = disallowed_letters.charAt(j);

                            int compare = Character.compare(
                                Character.toUpperCase(character1), character2);

                            if (compare == 0) {
                                output = false;
                                break;
                            } else if (compare != 0) {
                                continue;
                            }
                        }

                        if (output == false) {
                            break;
                        }
                    } else if (!Character.isLetter(character1)) {
                        output = false;
                        break;
                    }
                }
            }
        }

        return output;
    }

    public static void main(String[] arguments) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter car registration:");
        String id = input.nextLine();

        input.close();

        if (program.isValid(id) == true) {
            System.out.println("VALID");
        } else if (program.isValid(id) == false) {
            System.out.println("NOT VALID");
        }
    }

}
