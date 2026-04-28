public class UC4 {

    public static void convertSlotToIndex(int slot) {
        // Step 1: Adjust to zero-based indexing (0-8)
        int adjustedSlot = slot - 1;

        // Step 2: Calculate Row (0, 1, or 2)
        // Formal: row = floor(adjustedSlot / gridWidth)
        int row = adjustedSlot / 3;

        // Step 3: Calculate Column (0, 1, or 2)
        // Formal: col = adjustedSlot % gridWidth
        int col = adjustedSlot % 3;

        System.out.println("Slot " + slot + " maps to: Row " + row + ", Column " + col);
    }

    public static void main(String[] args) {
        // Example Test
        convertSlotToIndex(1); // Output: 0, 0
        convertSlotToIndex(5); // Output: 1, 1
        convertSlotToIndex(9); // Output: 2, 2
    }
}