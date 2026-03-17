/**
 * UseCase2RoomInitialization demonstrates the core principles of OOP:
 * Abstraction, Inheritance, and Polymorphism.
 * * @author Your Name
 * @version 2.0
 */

// --- Domain Models ---

/**
 * Abstract class representing a generic Room.
 * It cannot be instantiated on its own.
 */
abstract class Room {
    private String type;
    private double price;

    public Room(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public String getType() { return type; }
    public double getPrice() { return price; }

    // Abstract method to be implemented by specific room types
    public abstract void displayRoomFeatures();
}

class SingleRoom extends Room {
    public SingleRoom() {
        super("Single Room", 100.0);
    }

    @Override
    public void displayRoomFeatures() {
        System.out.println("Features: 1 Twin Bed, Free Wi-Fi, Desk.");
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double Room", 150.0);
    }

    @Override
    public void displayRoomFeatures() {
        System.out.println("Features: 2 Queen Beds, Mini-fridge, Ocean View.");
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite Room", 300.0);
    }

    @Override
    public void displayRoomFeatures() {
        System.out.println("Features: King Bed, Living Area, Private Balcony, Kitchenette.");
    }
}

// --- Main Application ---

public class HotelBookingApp {
    public static void main(String[] args) {
        System.out.println("Book My Stay App - Version 2.0");
        System.out.println("-----------------------------------");

        // Initialize Room Objects (Polymorphism)
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Static Availability (Simple variables as placeholders for a DB or Map)
        int singleAvailability = 10;
        int doubleAvailability = 5;
        int suiteAvailability = 2;

        // Display Room Info
        printRoomDetails(single, singleAvailability);
        printRoomDetails(doubleRoom, doubleAvailability);
        printRoomDetails(suite, suiteAvailability);

        System.out.println("-----------------------------------");
    }

    /**
     * Helper method demonstrating Polymorphism:
     * It accepts any object that 'is-a' Room.
     */
    public static void printRoomDetails(Room room, int count) {
        System.out.println("Room Type: " + room.getType());
        System.out.println("Price per Night: $" + room.getPrice());
        room.displayRoomFeatures();
        System.out.println("Rooms Available: " + count);
        System.out.println();
    }
}