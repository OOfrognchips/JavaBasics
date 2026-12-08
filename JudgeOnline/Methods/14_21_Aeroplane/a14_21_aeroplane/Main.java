package a14_21_aeroplane;

import a14_21_aeroplane.Aeroplane;

import java.util.Scanner;

public class Main {

    public static final Aeroplane aeroplane = new Aeroplane();

    public static void main(String[] arguments) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter distance in Km:");
        double distance = input.nextDouble();

        System.out.println("Enter speed in Km/h:");
        double speed = input.nextDouble();

        input.close();

        System.out.printf("Time: %s%n", aeroplane.flightTime(distance, speed));
    }

}
