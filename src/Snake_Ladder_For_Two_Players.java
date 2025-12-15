
import java.util.Random;

public class Snake_Ladder_For_Two_Players {

    static final int WINNING_POSITION = 100;

    public static void main(String[] args) {

        int player1Position = 0;
        int player2Position = 0;
        int diceCount = 0;

        Random random = new Random();
        boolean isPlayer1Turn = true;

        System.out.println("Snake and Ladder Game Started (2 Players)");
        System.out.println("------------------------------------------");

        while (player1Position < WINNING_POSITION &&
                player2Position < WINNING_POSITION) {

            int dice = random.nextInt(6) + 1;
            int option = random.nextInt(3); // 0-No Play, 1-Ladder, 2-Snake
            diceCount++;

            if (isPlayer1Turn) {
                player1Position = movePlayer(
                        "Player 1", player1Position, dice, option
                );

                // Extra turn if Ladder
                if (option != 1) {
                    isPlayer1Turn = false;
                }
            } else {
                player2Position = movePlayer(
                        "Player 2", player2Position, dice, option
                );

                // Extra turn if Ladder
                if (option != 1) {
                    isPlayer1Turn = true;
                }
            }

            System.out.println("------------------------------------------");
        }

        // UC 7: Report winner
        if (player1Position == WINNING_POSITION) {
            System.out.println("🎉 Player 1 WON the game!");
        } else {
            System.out.println("🎉 Player 2 WON the game!");
        }

        System.out.println("Total dice rolls: " + diceCount);
    }

    // Handles player movement logic
    static int movePlayer(String player, int position, int dice, int option) {

        int prevPosition = position;

        switch (option) {
            case 0: // No Play
                break;

            case 1: // Ladder
                if (position + dice <= WINNING_POSITION) {
                    position += dice;
                }
                break;

            case 2: // Snake
                position -= dice;
                if (position < 0) {
                    position = 0;
                }
                break;
        }

        System.out.println(
                player +
                        " | Dice: " + dice +
                        " | Option: " + optionName(option) +
                        " | Position: " + prevPosition + " -> " + position
        );

        return position;
    }

    static String optionName(int option) {
        if (option == 0) return "No Play";
        if (option == 1) return "Ladder";
        return "Snake";
    }
}
