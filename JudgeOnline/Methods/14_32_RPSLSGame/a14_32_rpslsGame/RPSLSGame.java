package a14_32_rpslsGame;

import java.util.Scanner;

public class RPSLSGame {

    public static final RPSLSGame program = new RPSLSGame();

    public static Scanner scanner = new Scanner(System.in);
    public static int pointsPlayer = 0;
    public static int pointsComputer = 0;

    public String init() {
        String output =
            """
                **********************************************************************
                * ROCK PAPER SCISSORS LIZARD SPOCK               © Pedro Picapiedra  *
                *                                                                    *
                * An extension of the children's game of rock paper scissors,        *
                * with two additional handshapes: lizard and Spock.                  *
                * Rules:                                                             *
                * Scissors cuts paper                                                *
                * Paper covers rock                                                  *
                * Rock crushes lizard                                                *
                * Lizard poisons Spock                                               *
                * Spock smashes scissors                                             *
                * Scissors decapitates lizard                                        *
                * Lizard eats paper                                                  *
                * Paper disproves Spock                                              *
                * Spock vaporizes rock                                               *
                * and as it always has, rock crushes scissors.                       *
                **********************************************************************
                	""";
        return output;
    }

    public byte menuOption() {
        byte output = 0;

        System.out.println("1:ROCK 2:PAPER 3:SCISSORS 4:LIZARD 5:SPOCK");
        System.out.println("CHOOSE YOUR OPTION:");

        while (true) {
            int answer = scanner.nextInt();

            if (answer == 1) {
                output = 1;
                break;
            } else if (answer == 2) {
                output = 2;
                break;
            } else if (answer == 3) {
                output = 3;
                break;
            } else if (answer == 4) {
                output = 4;
                break;
            } else if (answer == 5) {
                output = 5;
                break;
            } else {
                System.out.println("ERROR. CHOOSE YOUR OPTION:");
                continue;
            }
        }

        return output;
    }

    public byte randomRPSLS() {
        byte output = (byte)((Math.random() * (5 - 1 + 1)) + 1);
        return output;
    }

    public String getText(byte val) {
        String output = "";

        if (val == 1) {
            output = "ROCK";
        } else if (val == 2) {
            output = "PAPER";
        } else if (val == 3) {
            output = "SCISSORS";
        } else if (val == 4) {
            output = "LIZARD";
        } else if (val == 5) {
            output = "SPOCK";
        }

        return output;
    }

    public String winner(byte player, byte computer) {
        String output = "";

        if ((player < 1 | player > 5) | (computer < 1 | computer > 5)) {
            output = "error";
        } else if (player == computer) {
            output = "draw";
        } else if ((player == 1 && (computer == 3 || computer == 4))
            || (player == 2 && (computer == 1 || computer == 5))
            || (player == 3 && (computer == 2 || computer == 4))
            || (player == 4 && (computer == 2 || computer == 5))
            || (player == 5 && (computer == 1 || computer == 3)))
        {
            output = "player";
        } else {
            output = "computer";
        }

        return output;
    }

    public boolean menuPlayAgain() {
        boolean output = true;

        System.out.println("DO YOU WANT TO PLAY AGAIN? (1.YES, 2.NO):");

        while (true) {
            int answer = scanner.nextInt();

            if (answer == 1) {
                output = true;
                break;
            } else if (answer == 2) {
                output = false;
                break;
            } else if (answer != 1 & answer != 2) {
                System.out.println(
                    "ERROR. DO YOU WANT TO PLAY AGAIN? (1.YES, 2.NO):");
                continue;
            }
        }

        return output;
    }

    public void play(int rand) {
        byte player = program.menuOption();
        System.out.printf("Player: %s%n", program.getText(player));

        byte computer = (byte)rand;
        System.out.printf("Computer: %s%n", program.getText((byte)rand));

        String winner = program.winner(player, computer);
        System.out.printf("The winner is : %s%n", winner);

        if (winner.equals("player")) {
            pointsPlayer += 1;
        } else if (winner.equals("computer")) {
            pointsComputer += 1;
        } // else if (winner.equals("draw")) {
          // } else if (winner.equals("error")) {

        System.out.printf("Points player: %d%n", pointsPlayer);
        System.out.printf("Points Computer: %d%n", pointsComputer);
    }

    public static void main(String[] arguments) {
        program.play(program.randomRPSLS());

        while (true) {
            boolean answer = program.menuPlayAgain();

            if (answer == true) {
                program.play(program.randomRPSLS());
                continue;
            } else if (answer == false) {
                break;
            }
        }
    }

}
