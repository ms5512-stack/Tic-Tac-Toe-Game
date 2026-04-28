import java.util.Scanner;

public class UC3 {

    // Added a static scanner to avoid creating multiple instances if called repeatedly
    private static final Scanner scanner = new Scanner(System.in);

    public static int getUserInput() {
        int slot;

        while (true) {
            System.out.print("Enter a slot number (1-9): ");

            if (scanner.hasNextInt()) {
                slot = scanner.nextInt();

                if (slot >= 1 && slot <= 9) {
                    return slot; // Success!
                } else {
                    System.out.println("Error: " + slot + " is out of range.");
                }
            } else {
                // This captures letters, symbols, or empty spaces
                String invalid = scanner.next(); 
                System.out.println("Error: '" + invalid + "' is not a valid number.");
            }
        }
    }

    public static void main(String[] args) {
        int choice = getUserInput();
        System.out.println("You selected slot: " + choice);
    }
}