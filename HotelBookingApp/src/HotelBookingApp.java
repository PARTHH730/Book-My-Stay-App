import java.util.HashMap;
import java.util.Map;

/**
 * UseCase3InventorySetup demonstrates centralized state management
 * using the HashMap data structure.
 * * @author Your Name
 * @version 3.0
 */

// --- Room Domain (From Use Case 2) ---
abstract class Room {
    private String type;
    public Room(String type) { this.type = type; }
    public String getType() { return type; }
}

class SingleRoom extends Room { public SingleRoom() { super("Single Room"); } }
class DoubleRoom extends Room { public DoubleRoom() { super("Double Room"); } }
class SuiteRoom extends Room { public SuiteRoom() { super("Suite Room"); } }

// --- New Inventory Management Class ---
class RoomInventory {
    // The Single Source of Truth
    private Map<String, Integer> inventory;

    public RoomInventory() {
        this.inventory = new HashMap<>();
    }

    /**
     * Registers or updates the count for a specific room type.
     */
    public void updateInventory(String roomType, int count) {
        inventory.put(roomType, count);
    }

    /**
     * Retrieves the current count for a room type.
     * Returns 0 if the room type is not found.
     */
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    /**
     * Prints the entire state of the inventory.
     */
    public void displayInventory() {
        System.out.println("--- Current Hotel Inventory ---");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " available");
        }
    }
}

// --- Main Application ---
public class HotelBookingApp {

    public static void main(String[] args) {
        System.out.println("Book My Stay App v3.0 - Inventory Management");
        System.out.println("--------------------------------------------");

        // Initialize the Centralized Inventory
        RoomInventory hotelInventory = new RoomInventory();

        // Register room types and their initial counts
        hotelInventory.updateInventory("Single Room", 10);
        hotelInventory.updateInventory("Double Room", 5);
        hotelInventory.updateInventory("Suite Room", 2);

        // Display initial state
        hotelInventory.displayInventory();

        // Demonstrate a controlled update (e.g., after a booking)
        System.out.println("\n[System Update] One Single Room booked...");
        int currentSingle = hotelInventory.getAvailability("Single Room");
        hotelInventory.updateInventory("Single Room", currentSingle - 1);

        // Display final state
        System.out.println();
        hotelInventory.displayInventory();

        System.out.println("--------------------------------------------");
    }
}