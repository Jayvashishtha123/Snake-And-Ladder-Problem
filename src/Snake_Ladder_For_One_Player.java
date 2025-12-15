import java.util.Random;

public class Snake_Ladder_For_One_Player {
    public static void main(String[] args) {
        final int WINNING_POSITION = 100;
        int position = 0;
        int diceCount = 0;

        Random random = new Random();

        System.out.println("Snake and Ladder Game Started");
        System.out.println("Player starting at position 0");
        System.out.println("--------------------------------");

        while (position < WINNING_POSITION) {

            // UC 1: Roll the dice (1 to 6)
            int dice = random.nextInt(6) + 1;
            diceCount++;

            // UC 2: Check option (0-No Play, 1-Ladder, 2-Snake)
            int option = random.nextInt(3);

            int prevPosition = position;

            switch (option) {

                case 0: // No Play
                    // position unchanged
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

            // UC 5: Report position after every dice roll
            System.out.println(
                    "Dice Rolled: " + dice +
                            " | Option: " + optionName(option) +
                            " | Position: " + prevPosition + " -> " + position
            );
        }

        System.out.println("--------------------------------");
        System.out.println("🎉 Player won the game!");
        System.out.println("Total dice rolls: " + diceCount);
    }

    // Helper method to print option name
    static String optionName(int option) {
        if (option == 0) return "No Play";
        if (option == 1) return "Ladder";
        return "Snake";
    }

}
