import java.util.Random;

public class TicTacToe {

    static String player1 = "Player 1";
    static String player2 = "Player 2";

    static char player1Symbol;
    static char player2Symbol;
    static String currentPlayer;

    public static void main(String[] args) {

        Random rand = new Random();

        // Toss: 0 or 1
        int toss = rand.nextInt(2);

        if (toss == 0) {
            currentPlayer = player1;
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = player2;
            player2Symbol = 'X';
            player1Symbol = 'O';
        }

        // Display result
        System.out.println("🎲 Toss Result Completed!");
        System.out.println(currentPlayer + " will start first.");
        System.out.println(player1 + " Symbol: " + player1Symbol);
        System.out.println(player2 + " Symbol: " + player2Symbol);
    }
}