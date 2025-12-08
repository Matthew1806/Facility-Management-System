// ====================================================================
// OOP PRINCIPLE: ENCAPSULATION - Data hiding with controlled access
// ====================================================================
// Reservation class demonstrates ENCAPSULATION by keeping all fields private
// and providing public methods for controlled access. Most fields are final
// (immutable) except status which can be changed through its setter.
// ====================================================================
public class Reservation {
    // === ENCAPSULATION: Private fields ensure data protection ===
    private final String date;        // Reservation date (immutable)
    private final String startTime;   // Start time (immutable)
    private final String endTime;     // End time (immutable)
    private final String reservator;  // Who made the reservation (immutable)
    private final String type;        // Type: class or event (immutable)
    private final String room;        // Room name (immutable)
    private ReservationStatus status; // Current status (mutable for approval workflow)

    // === CONSTRUCTOR ===
    // Initializes all reservation fields, automatically sets status to PENDING
    // This ensures all new reservations follow the approval workflow
    public Reservation(String date, String startTime, String endTime, String reservator, String type, String room) {
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.reservator = reservator;
        this.type = type;
        this.room = room;
        this.status = ReservationStatus.PENDING;  // Business rule: all new reservations are pending
    }

    // === ENCAPSULATION: Getters provide read-only access to private fields ===
    // No setters for most fields = immutability = data protection
    public String getDate() { return date; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }
    public String getReservator() { return reservator; }
    public String getType() { return type; }
    public String getRoom() { return room; }
    public ReservationStatus getStatus() { return status; }

    // === CONTROLLED MODIFICATION ===
    // Only status can be changed after creation (for approval workflow)
    // This controlled access is a key benefit of encapsulation
    public void setStatus(ReservationStatus status) {
        this.status = status;
    }

    // === POLYMORPHISM: Overriding Object.toString() ===
    // Provides custom string representation for display purposes
    // Demonstrates method overriding from Object class
    @Override
    public String toString() {
        return String.format("%-20s | %-15s | %-12s | %-8s - %-8s | %-10s | %-10s", 
            reservator, room, date, startTime, endTime, type, status.getDisplayName());
    }
}