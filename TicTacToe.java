import java.util.Scanner;

public class TicTacToe {

    // Method to accept user slot input
    public static int getUserInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");
        int slot = sc.nextInt();

        return slot;
    }

    public static void main(String[] args) {
        System.out.println("=== Tic Tac Toe UC3 ===");

        int userSlot = getUserInput();
        System.out.println("You selected slot: " + userSlot);
    }
}