package a14_23_radar;

public class Radar {

    public static final Radar program = new Radar();

    public float speed(int distanceMeters, int durationSeconds) {
        float kilometers = (float)distanceMeters / 1000;
        // 1 hour equals 3600 seconds
        float hours = (float)durationSeconds / 3600;
        float formula = kilometers / hours;

        return formula;
    }

    public float fine(int distanceMeters, int durationSeconds, int maxSpeed) {
        float speed = program.speed(distanceMeters, durationSeconds);
        float fine = 0;

        if (maxSpeed == 20) {
            if (speed >= 21 & speed < 41) {
                fine = 100;
            } else if (speed >= 41 & speed < 51) {
                fine = 300;
            } else if (speed >= 51 & speed < 61) {
                fine = 400;
            } else if (speed >= 61 & speed < 71) {
                fine = 500;
            } else if (speed >= 71) {
                fine = 600;
            }
        } else if (maxSpeed == 30) {
            if (speed >= 31 & speed < 51) {
                fine = 100;
            } else if (speed >= 51 & speed < 61) {
                fine = 300;
            } else if (speed >= 61 & speed < 71) {
                fine = 400;
            } else if (speed >= 71 & speed < 81) {
                fine = 500;
            } else if (speed >= 81) {
                fine = 600;
            }
        } else if (maxSpeed == 40) {
            if (speed >= 41 & speed < 61) {
                fine = 100;
            } else if (speed >= 61 & speed < 71) {
                fine = 300;
            } else if (speed >= 71 & speed < 81) {
                fine = 400;
            } else if (speed >= 81 & speed < 91) {
                fine = 500;
            } else if (speed >= 91) {
                fine = 600;
            }
        } else if (maxSpeed == 50) {
            if (speed >= 51 & speed < 71) {
                fine = 100;
            } else if (speed >= 71 & speed < 81) {
                fine = 300;
            } else if (speed >= 81 & speed < 91) {
                fine = 400;
            } else if (speed >= 91 & speed < 101) {
                fine = 500;
            } else if (speed >= 101) {
                fine = 600;
            }
        } else if (maxSpeed == 60) {
            if (speed >= 61 & speed < 91) {
                fine = 100;
            } else if (speed >= 91 & speed < 111) {
                fine = 300;
            } else if (speed >= 111 & speed < 121) {
                fine = 400;
            } else if (speed >= 121 & speed < 131) {
                fine = 500;
            } else if (speed >= 131) {
                fine = 600;
            }
        } else if (maxSpeed == 70) {
            if (speed >= 71 & speed < 101) {
                fine = 100;
            } else if (speed >= 101 & speed < 121) {
                fine = 300;
            } else if (speed >= 121 & speed < 131) {
                fine = 400;
            } else if (speed >= 131 & speed < 141) {
                fine = 500;
            } else if (speed >= 141) {
                fine = 600;
            }
        } else if (maxSpeed == 80) {
            if (speed >= 81 & speed < 111) {
                fine = 100;
            } else if (speed >= 111 & speed < 131) {
                fine = 300;
            } else if (speed >= 131 & speed < 141) {
                fine = 400;
            } else if (speed >= 141 & speed < 151) {
                fine = 500;
            } else if (speed >= 151) {
                fine = 600;
            }
        } else if (maxSpeed == 90) {
            if (speed >= 91 & speed < 121) {
                fine = 100;
            } else if (speed >= 121 & speed < 141) {
                fine = 300;
            } else if (speed >= 141 & speed < 151) {
                fine = 400;
            } else if (speed >= 151 & speed < 161) {
                fine = 500;
            } else if (speed >= 161) {
                fine = 600;
            }
        } else if (maxSpeed == 100) {
            if (speed >= 101 & speed < 131) {
                fine = 100;
            } else if (speed >= 131 & speed < 151) {
                fine = 300;
            } else if (speed >= 151 & speed < 161) {
                fine = 400;
            } else if (speed >= 161 & speed < 171) {
                fine = 500;
            } else if (speed >= 171) {
                fine = 600;
            }
        } else if (maxSpeed == 110) {
            if (speed >= 111 & speed < 141) {
                fine = 100;
            } else if (speed >= 141 & speed < 161) {
                fine = 300;
            } else if (speed >= 161 & speed < 171) {
                fine = 400;
            } else if (speed >= 171 & speed < 181) {
                fine = 500;
            } else if (speed >= 181) {
                fine = 600;
            }
        } else if (maxSpeed == 120) {
            if (speed >= 121 & speed < 151) {
                fine = 100;
            } else if (speed >= 151 & speed < 171) {
                fine = 300;
            } else if (speed >= 171 & speed < 181) {
                fine = 400;
            } else if (speed >= 181 & speed < 191) {
                fine = 500;
            } else if (speed >= 191) {
                fine = 600;
            }
        }

        return fine;
    }

    public byte points(int distanceMeters, int durationSeconds, int maxSpeed) {
        float fine = program.fine(distanceMeters, durationSeconds, maxSpeed);
        byte points = 0;

        if (fine == 100) {
            points = 0;
        } else if (fine == 300) {
            points = 2;
        } else if (fine == 400) {
            points = 4;
        } else if (fine == 500) {
            points = 6;
        } else if (fine == 600) {
            points = 6;
        }

        return points;
    }
}
