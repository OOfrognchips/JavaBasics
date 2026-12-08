package a14_18_temperature;

import java.util.Scanner;

public class Temperature {

    public static final Temperature program = new Temperature();

    public float cToF(float c) {
        float output = 32 + c * 9 / 5;
        return output;
    }

    public float cToK(float c) {
        float output = c + (float)273.15;
        return output;
    }

    public float cToR(float c) {
        float output = (c + (float)273.15) * 9 / 5;
        return output;
    }

    public float fToC(float f) {
        float output = (f - 32) * 5 / 9;
        return output;
    }

    public float fToK(float f) {
        float output = (f + (float)459.67) * 5 / 9;
        return output;
    }

    public float fToR(float f) {
        float output = f + (float)459.67;
        return output;
    }

    public float kToC(float k) {
        float output = k - (float)273.15;
        return output;
    }

    public float kToF(float k) {
        float output = k * 9 / 5 - (float)459.67;
        return output;
    }

    public float kToR(float k) {
        float output = k * 9 / 5;
        return output;
    }

    public float rToC(float r) {
        float output = (r - (float)491.67) * 5 / 9;
        return output;
    }

    public float rToF(float r) {
        float output = r - (float)459.67;
        return output;
    }

    public float rToK(float r) {
        float output = r * 5 / 9;
        return output;
    }

    public static void main(String[] arguments) {
        Scanner input = new Scanner(System.in);

        float result = 0;

        System.out.println("Enter the temperature value:");
        float temperature = Float.parseFloat(input.nextLine());

        System.out.println("Enter the source unit (C, F, K, R):");
        // char source_unit = input.findInLine(".").charAt(0);
        String source_unit = input.next().toUpperCase();

        System.out.println("Enter the target unit (C, F, K, R):");
        // char target_unit = input.findInLine(".").charAt(0);
        String target_unit = input.next().toUpperCase();

        input.close();

        if (source_unit.equalsIgnoreCase(target_unit)) {
            System.out.println("Source and target units cannot be the same!");
        } else if (!source_unit.equalsIgnoreCase(target_unit)) {
            switch (source_unit) {
                case "C":
                    if (target_unit.equalsIgnoreCase("F")) {
                        result = program.cToF(temperature);
                    } else if (target_unit.equalsIgnoreCase("K")) {
                        result = program.cToK(temperature);
                    } else if (target_unit.equalsIgnoreCase("R")) {
                        result = program.cToR(temperature);
                    }
                    break;
                case "F":
                    if (target_unit.equalsIgnoreCase("C")) {
                        result = program.fToC(temperature);
                    } else if (target_unit.equalsIgnoreCase("K")) {
                        result = program.fToK(temperature);
                    } else if (target_unit.equalsIgnoreCase("R")) {
                        result = program.fToR(temperature);
                    }
                    break;
                case "K":
                    if (target_unit.equalsIgnoreCase("C")) {
                        result = program.kToC(temperature);
                    } else if (target_unit.equalsIgnoreCase("F")) {
                        result = program.kToF(temperature);
                    } else if (target_unit.equalsIgnoreCase("R")) {
                        result = program.kToR(temperature);
                    }
                    break;
                case "R":
                    if (target_unit.equalsIgnoreCase("C")) {
                        result = program.rToC(temperature);
                    } else if (target_unit.equalsIgnoreCase("F")) {
                        result = program.rToF(temperature);
                    } else if (target_unit.equalsIgnoreCase("K")) {
                        result = program.rToK(temperature);
                    }
                    break;
            }

            // System.out.printf("%.2f%c is %.2f%c%n", temperature, source_unit, result, target_unit);
            System.out.printf("%.2f%s is %.2f%s%n", temperature, source_unit,
                result, target_unit);
        }
    }

}
