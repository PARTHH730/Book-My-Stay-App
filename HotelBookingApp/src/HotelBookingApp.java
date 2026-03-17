import java.util.LinkedList;
import java.util.Queue;

/**
 * UseCase5BookingRequestQueue demonstrates the use of a Queue to handle
 * booking requests fairly using the FIFO (First-In, First-Out) principle.
 * * @author Your Name
 * @version 5.0
 */

// --- Domain Model: Reservation ---
/**
 * Represents a guest's intent to book a room.
 * This class encapsulates the data for a single booking request.
 */
class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() { return guestName; }
    public String getRoomType() { return roomType; }

    @Override
    public String toString() {
        return "Request [Guest: " + guestName + ", Room: " + roomType + "]";
    }
}

// --- Main Application ---
public class HotelBookingApp {

    public static void main(String[] args) {
        System.out.println("Book My Stay App v5.0 - Booking Request Queue");
        System.out.println("----------------------------------------------");

        // Step 1: Initialize the Queue
        // We use LinkedList as the implementation for the Queue interface
        Queue<Reservation> bookingQueue = new LinkedList<>();

        // Step 2: Simulate incoming requests (Intake Phase)
        System.out.println("[System] Receiving incoming booking requests...");

        bookingQueue.add(new Reservation("Alice", "Suite Room"));
        bookingQueue.add(new Reservation("Bob", "Single Room"));
        bookingQueue.add(new Reservation("Charlie", "Double Room"));
        bookingQueue.add(new Reservation("Diana", "Suite Room"));

        // Step 3: Display the Queue state
        // Note: No inventory is reduced yet; we are just "lining up" the requests.
        System.out.println("\n--- Current Booking Queue (Waiting for Processing) ---");
        for (Reservation res : bookingQueue) {
            System.out.println(res);
        }

        System.out.println("\nTotal Pending Requests: " + bookingQueue.size());
        System.out.println("----------------------------------------------");
        System.out.println("Requests are ordered by arrival. Ready for allocation.");
    }
}