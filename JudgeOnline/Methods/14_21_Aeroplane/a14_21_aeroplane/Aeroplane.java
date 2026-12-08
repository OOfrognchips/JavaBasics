package a14_21_aeroplane;

public class Aeroplane {

    public String flightTime(double distance, double speed) {
        // s = d / t -> t = d / s
        double formula = distance / speed;

        String output = "";

        int hours = (int)Math.floor(formula);

        if (hours < 10) {
            output += String.format("0%d", hours);
        } else if (hours >= 10) {
            output += hours;
        }

        int minutes = (int)Math.round((formula % 1) * 60);

        if (minutes < 10) {
            output += String.format(":0%d", minutes);
        } else if (minutes >= 10) {
            output += String.format(":%d", minutes);
        }

        return output;
    }

}
