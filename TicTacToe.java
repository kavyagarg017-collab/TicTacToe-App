public class TicTacToe {

    // Method to convert slot (1–9) into row & column
    public static int[] convertSlotToIndex(int slot) {

        // Adjust to 0-based index
        int index = slot - 1;

        int row = index / 3;
        int col = index % 3;

        return new int[]{row, col};
    }

    public static void main(String[] args) {
        System.out.println("=== Tic Tac Toe UC4 ===");

        int slot = 5; // Example input

        int[] position = convertSlotToIndex(slot);

        System.out.println("Slot: " + slot);
        System.out.println("Row: " + position[0]);
        System.out.println("Column: " + position[1]);
    }
}