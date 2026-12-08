package a14_17_timeConverter;

import java.util.Scanner;

public class TimeConverter {

    public static final long HOURS_PER_DAY = 24;
    public static final long MINUTES_PER_HOUR = 60;
    public static final long SECONDS_PER_MINUTE = 60;

    public static final TimeConverter program = new TimeConverter();

    public long dToS(int days) {
        long total_hours = HOURS_PER_DAY * (long)days;
        long constant = MINUTES_PER_HOUR * SECONDS_PER_MINUTE;
        long output = constant * total_hours;
        return output;
    }

    public long hToS(int hours) {
        // 1 hours equals 3600 seconds (60 x 60).
        long constant = MINUTES_PER_HOUR * SECONDS_PER_MINUTE;
        long output = constant * (long)hours;
        return output;
    }

    public long mToS(int minutes) {
        // 1 minute equals 60 seconds.
        long output = SECONDS_PER_MINUTE * (long)minutes;
        return output;
    }

    public long msToS(int minutes, int seconds) {
        long output = program.mToS(minutes) + (long)seconds;
        return output;
    }

    public long hmsToS(int hours, int minutes, int seconds) {
        long output =
            program.hToS(hours) + program.mToS(minutes) + (long)seconds;
        return output;
    }

    public long dhmsToS(int days, int hours, int minutes, int seconds) {
        long output = program.dToS(days) + program.hToS(hours)
            + program.mToS(minutes) + seconds;
        return output;
    }

    public static void main(String[] arguments) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter number of days:");
        int days = input.nextInt();

        System.out.println("Enter the number of hours:");
        int hours = input.nextInt();

        System.out.println("Enter the number of minutes:");
        int minutes = input.nextInt();

        System.out.println("Enter the number in seconds:");
        int seconds = input.nextInt();

        input.close();

        System.out.printf("dToS: %d seconds%n", program.dToS(days));
        System.out.printf("hToS: %d seconds%n", program.hToS(hours));
        System.out.printf("mToS: %d seconds%n", program.mToS(minutes));
        System.out.printf("msToS: %d seconds%n",
            program.msToS(minutes, seconds));
        System.out.printf("hmsToS: %d seconds%n",
            program.hmsToS(hours, minutes, seconds));
        System.out.printf("dhmsToS: %d seconds%n",
            program.dhmsToS(days, hours, minutes, seconds));
    }

}
