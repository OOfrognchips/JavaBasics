package a14_23_radar;

import a14_23_radar.Radar;

import java.util.Scanner;

public class Main {

    public static final Radar radar = new Radar();

    public static void main(String[] arguments) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter distance in meters:");
        int distanceMeters = input.nextInt();

        System.out.println("Enter duration in seconds:");
        int durationSeconds = input.nextInt();

        System.out.println("Enter Max permitted speed:");
        int maxSpeed = input.nextInt();

        input.close();

        System.out.printf("Average speed: %.2f%n",
            radar.speed(distanceMeters, durationSeconds));
        System.out.printf("Fine: %.1f%n",
            radar.fine(distanceMeters, durationSeconds, maxSpeed));
        System.out.printf("Points: %d%n",
            radar.points(distanceMeters, durationSeconds, maxSpeed));
    }

}
