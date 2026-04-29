public class TicTacToe {

    // Sample board for validation
    private static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    // UC5: Validate user move
    public static boolean isValidMove(int row, int col) {

        // Check boundaries
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }

        // Check if cell is empty
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("=== Tic Tac Toe UC5 ===");

        int row = 1;
        int col = 1;

        if (isValidMove(row, col)) {
            System.out.println("Move is valid ✅");
        } else {
            System.out.println("Invalid move ❌");
        }
    }
}