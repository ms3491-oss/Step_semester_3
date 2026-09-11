package class_problems;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissorsGame {

    public static String playRound(String playerMove, String computerMove) {
        if (playerMove.equals(computerMove)) {
            return "Draw";
        }

        if ((playerMove.equals("Rock") && computerMove.equals("Scissors"))
                || (playerMove.equals("Paper") && computerMove.equals("Rock"))
                || (playerMove.equals("Scissors") && computerMove.equals("Paper"))) {
            return "Player Wins";
        }

        return "Computer Wins";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] moves = {"Rock", "Paper", "Scissors"};
        String[] playerMoves = new String[5];
        String[] computerMoves = new String[5];
        String[] results = new String[5];

        int wins = 0;
        int losses = 0;
        int draws = 0;

        for (int round = 0; round < 5; round++) {
            System.out.print("Round " + (round + 1) + " - Enter Rock, Paper, or Scissors: ");
            String playerMove = scanner.nextLine().trim();

            while (!playerMove.equalsIgnoreCase("Rock")
                    && !playerMove.equalsIgnoreCase("Paper")
                    && !playerMove.equalsIgnoreCase("Scissors")) {
                System.out.print("Invalid move. Enter Rock, Paper, or Scissors: ");
                playerMove = scanner.nextLine().trim();
            }

            playerMove = capitalizeMove(playerMove);
            String computerMove = moves[random.nextInt(moves.length)];
            String result = playRound(playerMove, computerMove);

            playerMoves[round] = playerMove;
            computerMoves[round] = computerMove;
            results[round] = result;

            if (result.equals("Player Wins")) {
                wins++;
            } else if (result.equals("Computer Wins")) {
                losses++;
            } else {
                draws++;
            }
        }

        System.out.println("\nRound | Player Move | Computer Move | Result");
        System.out.println("----------------------------------------------");

        for (int round = 0; round < 5; round++) {
            System.out.printf("%-5d | %-11s | %-13s | %s%n",
                    round + 1, playerMoves[round], computerMoves[round], results[round]);
        }

        double winPercentage = (wins / 5.0) * 100;

        System.out.println("\nWins: " + wins);
        System.out.println("Losses: " + losses);
        System.out.println("Draws: " + draws);
        System.out.printf("Win Percentage: %.1f%%%n", winPercentage);

        scanner.close();
    }

    public static String capitalizeMove(String move) {
        return move.substring(0, 1).toUpperCase() + move.substring(1).toLowerCase();
    }
}
