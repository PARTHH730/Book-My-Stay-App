import java.util.*;

class BookingRequest {
    String guestName;
    String roomType;

    public BookingRequest(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

public class HotelBookingApp {
    // FIFO Queue for processing requests in order
    private Queue<BookingRequest> requestQueue = new LinkedList<>();

    // Inventory Service: Tracks available count per room type
    private Map<String, Integer> inventory = new HashMap<>();

    // Booking Service: Tracks assigned unique room IDs per room type
    private Map<String, Set<String>> allocatedRooms = new HashMap<>();

    public HotelBookingApp() {
        // Mock Inventory Setup
        inventory.put("Deluxe", 2);
        inventory.put("Suite", 1);

        // Initialize empty sets for room tracking
        allocatedRooms.put("Deluxe", new HashSet<>());
        allocatedRooms.put("Suite", new HashSet<>());
    }

    // Method to add requests to the queue (Actor: Booking Service)
    public void receiveRequest(String name, String type) {
        requestQueue.add(new BookingRequest(name, type));
    }

    // Main logic for Use Case 6: Room Allocation
    public void processBookings() {
        System.out.println("--- Processing Booking Requests ---");

        while (!requestQueue.isEmpty()) {
            // 1. Dequeue the request (FIFO)
            BookingRequest request = requestQueue.poll();
            String type = request.roomType;

            // 2. Check availability in Inventory Service
            if (inventory.containsKey(type) && inventory.get(type) > 0) {

                // 3. Generate a unique room ID
                // Logic: Type prefix + Current Size + 1 to ensure uniqueness
                String roomID = type.substring(0, 3).toUpperCase() + "-" + (101 + allocatedRooms.get(type).size());

                // 4. Record the ID in a Set to prevent reuse (Double-booking prevention)
                allocatedRooms.get(type).add(roomID);

                // 5. Decrement Inventory immediately
                inventory.put(type, inventory.get(type) - 1);

                // 6. Confirm Reservation
                System.out.println("SUCCESS: " + request.guestName + " assigned to room " + roomID);
            } else {
                System.out.println("REJECTED: No inventory available for " + request.guestName + " (" + type + ")");
            }
        }
        System.out.println("--- All requests processed ---\n");
    }

    public static void main(String[] args) {
        HotelBookingApp app = new HotelBookingApp();

        // Simulate incoming requests
        app.receiveRequest("Alice", "Deluxe");
        app.receiveRequest("Bob", "Deluxe");
        app.receiveRequest("Charlie", "Suite");
        app.receiveRequest("Diana", "Deluxe"); // This should fail as inventory is only 2

        // Run allocation logic
        app.processBookings();
    }
}