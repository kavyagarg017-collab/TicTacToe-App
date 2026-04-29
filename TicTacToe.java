import java.util.Random;

public class TicTacToe {

    private static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    // Convert slot → row, col (UC4 logic)
    public static int[] convertSlotToIndex(int slot) {
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;
        return new int[]{row, col};
    }

    // Validate move (UC5 logic)
    public static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) return false;
        return board[row][col] == '-';
    }

    // Place move (UC6 logic)
    public static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // UC7: Computer random move
    public static void computerMove(char symbol) {
        Random rand = new Random();
        int slot;
        int[] pos;

        do {
            slot = rand.nextInt(9) + 1; // 1–9
            pos = convertSlotToIndex(slot);
        } while (!isValidMove(pos[0], pos[1]));

        placeMove(pos[0], pos[1], symbol);

        System.out.println("Computer chose slot: " + slot);
    }

    // Display board (for testing)
    public static void displayBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Tic Tac Toe UC7 ===");

        computerMove('O');
        displayBoard();
    }
}