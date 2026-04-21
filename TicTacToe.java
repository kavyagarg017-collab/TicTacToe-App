import java.util.Random;

public class TicTacToe {

    private static char userSymbol;
    private static char computerSymbol;
    private static char currentPlayer;

    public static void toss() {
        Random rand = new Random();
        int tossResult = rand.nextInt(2);

        if (tossResult == 0) {
            System.out.println("You won the toss!");
            userSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = userSymbol;
        } else {
            System.out.println("Computer won the toss!");
            userSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = computerSymbol;
        }

        System.out.println("Your Symbol: " + userSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
        System.out.println("First Turn: " + currentPlayer);
    }

    public static void main(String[] args) {
        System.out.println("=== Tic Tac Toe UC2 ===");
        toss();
    }
}