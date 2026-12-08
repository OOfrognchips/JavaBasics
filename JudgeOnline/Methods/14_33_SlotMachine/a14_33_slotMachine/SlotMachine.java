package a14_33_slotMachine;

import java.util.Scanner;

public class SlotMachine {

    public static final SlotMachine program = new SlotMachine();

    // public static Scanner scanner = new Scanner(System.in).useLocale(Locale.UK);
    public static Scanner scanner = new Scanner(System.in);

    public static final int BET = 10;
    public static int moneyMachine = 1000;
    public static int moneyPlayer = 100;

    public static byte menu() {
        byte output = 0;

        System.out.println("MENU: 1. Insert Coin / 0. Quit. Choose option:");

        int answer = scanner.nextInt();

        output = (byte)answer;

        return output;
    }

    public static byte randomFruit() {
        byte output = 0;
        // byte output = (byte)((Math.random() * (6 - 1 + 1)) + 1);

        /*
        11 cases:
        1-2: 1
        3-4: 2
        5-6: 3
        7-8: 4
        9-10: 5
        11: 6
        */
        byte random = (byte)((Math.random() * 11) + 1);

        if (random <= 10) {
            output = (byte)(((random - 1) / 2) + 1);
        } else {
            output = 6;
        }

        return output;
    }

    public static String figure(byte val) {
        String output = "";

        if (val == 1) {
            output = "STRAWBERRY";
        } else if (val == 2) {
            output = "BANANA";
        } else if (val == 3) {
            output = "APPLE";
        } else if (val == 4) {
            output = "LEMON";
        } else if (val == 5) {
            output = "WATERMELON";
        } else if (val == 6) {
            output = "STAR";
        }

        return output;
    }

    public static boolean isTwoFruits(byte fruit1, byte fruit2, byte fruit3) {
        boolean output = false;

        if ((fruit1 != 6) & (fruit2 != 6) & (fruit3 != 6)) {
            if (fruit1 == fruit2 & fruit1 != fruit3) {
                output = true;
            } else if (fruit1 == fruit3 & fruit1 != fruit2) {
                output = true;
            } else if (fruit2 == fruit3 & fruit2 != fruit1) {
                output = true;
            }
        } else {
            output = false;
        }

        return output;
    }

    public static boolean isTwoFruitsOneStar(byte fruit1, byte fruit2,
        byte fruit3)
    {
        boolean output = false;

        if (fruit1 == 6 & fruit2 != 6 && fruit2 == fruit3) {
            output = true;
        } else if (fruit2 == 6 & fruit3 != 6 & fruit3 == fruit1) {
            output = true;
        } else if (fruit3 == 6 & fruit1 != 6 & fruit1 == fruit2) {
            output = true;
        } else {
            output = false;
        }

        return output;
    }

    public static boolean isThreeFruits(byte fruit1, byte fruit2, byte fruit3) {
        boolean output = false;

        if ((fruit1 == fruit2) & (fruit1 == fruit3) & fruit1 != 6) {
            output = true;
        } else {
            output = false;
        }

        return output;
    }

    public static boolean isTwoStars(byte fruit1, byte fruit2, byte fruit3) {
        boolean output = false;

        if (fruit1 == 6 & fruit2 == 6 & fruit3 != 6) {
            output = true;
        } else if (fruit1 == 6 & fruit2 != 6 & fruit3 == 6) {
            output = true;
        } else if (fruit1 != 6 & fruit2 == 6 & fruit3 == 6) {
            output = true;
        }

        return output;
    }

    public static boolean isThreeStars(byte fruit1, byte fruit2, byte fruit3) {
        boolean output = false;

        if ((fruit1 == 6) & (fruit2 == 6) & (fruit3 == 6)) {
            output = true;
        } else {
            output = false;
        }

        return output;
    }

    public static String result(byte fruit1, byte fruit2, byte fruit3) {
        String output = "";

        if (program.isThreeStars(fruit1, fruit2, fruit3)) {
            output = "THREE STARS";
        } else if (program.isThreeFruits(fruit1, fruit2, fruit3)) {
            output = "THREE FRUITS";
        } else if (program.isTwoFruitsOneStar(fruit1, fruit2, fruit3)) {
            output = "TWO FRUITS ONE STAR";
        } else if (program.isTwoStars(fruit1, fruit2, fruit3)) {
            output = "TWO STARS";
        } else if (program.isTwoFruits(fruit1, fruit2, fruit3)) {
            output = "TWO FRUITS";
        } else {
            output = "NOTHING";
        }

        return output;
    }

    public static int prize(String result) {
        int output = 0;

        if (result.equals("TWO FRUITS")) {
            output = BET;
        } else if (result.equals("TWO FRUITS ONE STAR")) {
            output = BET * 3;
        } else if (result.equals("TWO STARS")) {
            output = BET * 4;
        } else if (result.equals("THREE FRUITS")) {
            output = BET * 5;
        } else if (result.equals("THREE STARS")) {
            output = BET * 11;
        }

        return output;
    }

    // Les unitats de comprovació de l'exercici comproven si el mètode "play" és estàtic.
    public static void play(byte fruit1, byte fruit2, byte fruit3) {
        String result = program.result(fruit1, fruit2, fruit3);
        int prize = program.prize(result);

        moneyPlayer -= BET;
        moneyMachine += BET;

        System.out.printf("%s -> %d%n", result, prize);

        moneyMachine -= prize;
        moneyPlayer += prize;

        System.out.printf("Money user: %d%nMoney machine: %d%n", moneyPlayer,
            moneyMachine);
    }

    public static void main(String[] arguments) {
        // El premi "THREE STARS" equival a 11 vegades BET, per tant, s'ha d'assegurar que la màquina tingui els diners suficients per pagar el jugaador.
        while (moneyMachine >= BET * 11 & moneyPlayer >= BET) {
            byte answer = program.menu();
            if (answer == 0) {
                System.out.println("BYE!");
                break;
            } else if (answer == 1) {
                byte fruit1 = program.randomFruit();
                byte fruit2 = program.randomFruit();
                byte fruit3 = program.randomFruit();
                System.out.printf("Result: %s %s %s%n", program.figure(fruit1),
                    program.figure(fruit2), program.figure(fruit3));
                play(fruit1, fruit2, fruit3);
                continue;
            }
        }
    }

}
