import java.util.Scanner;

public class UC5 {
    private static final Scanner scanner = new Scanner(System.in);
    private static final char EMPTY = ' ';

    public static void main(String[] args) {
        // Initialize a 3x3 board with empty spaces
        char[][] board = {
            {EMPTY, EMPTY, EMPTY},
            {EMPTY, EMPTY, EMPTY},
            {EMPTY, EMPTY, EMPTY}
        };

        System.out.println("--- Tic-Tac-Toe Move Validator ---");
        
        // Example Game Loop Logic
        int slot = getUserInput();
        int row = (slot - 1) / 3; // UC4: Conversion Logic
        int col = (slot - 1) % 3; // UC4: Conversion Logic

        if (isValidMove(board, row, col)) { // UC5: Validation
            board[row][col] = 'X'; 
            System.out.println("Move accepted! Board updated.");
        } else {
            System.out.println("Move rejected. Try again.");
        }
    }

    /**
     * UC3: Get and validate raw user input (1-9)
     */
    public static int getUserInput() {
        while (true) {
            System.out.print("Enter a slot number (1-9): ");
            if (scanner.hasNextInt()) {
                int slot = scanner.nextInt();
                if (slot >= 1 && slot <= 9) return slot;
                System.out.println("Out of range! Enter 1-9.");
            } else {
                System.out.println("Invalid input! Enter a number.");
                scanner.next(); // Clear buffer
            }
        }
    }

    /**
     * UC5: Defensive check for board boundaries and cell vacancy
     */
    public static boolean isValidMove(char[][] board, int row, int col) {
        // Boundary Check
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        // Vacancy Check
        if (board[row][col] != EMPTY) {
            System.out.println("Spot taken!");
            return false;
        }
        return true;
    }
}