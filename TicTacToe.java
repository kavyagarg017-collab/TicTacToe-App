public class TicTacToe {

    private static char[][] board = {
        {'X', 'O', 'X'},
        {'O', 'X', 'O'},
        {'O', 'X', 'O'}
    };

    // UC10: Detect draw condition
    public static boolean isDraw() {

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false; // empty cell found → not draw
                }
            }
        }

        return true; // no empty cells → draw
    }

    public static void main(String[] args) {
        System.out.println("=== Tic Tac Toe UC10 ===");

        if (isDraw()) {
            System.out.println("Game is a Draw 🤝");
        } else {
            System.out.println("Moves still available");
        }
    }
}