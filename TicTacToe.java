public class TicTacToe {

    // Sample board
    private static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    // UC6: Place move on board
    public static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // Helper to display board (for testing)
    public static void displayBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Tic Tac Toe UC6 ===");

        placeMove(1, 1, 'X'); // Example move
        displayBoard();
    }
}