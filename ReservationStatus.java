// ====================================================================
// OOP PRINCIPLE: ENCAPSULATION through Enumerations
// DESIGN PATTERN: Type-Safe Constants
// ====================================================================
// This enum defines valid reservation statuses, preventing invalid values.
// Using enum instead of strings ("PENDING", "APPROVED") provides:
// 1. Type safety - compiler catches errors
// 2. Autocomplete in IDEs
// 3. No typos or invalid values possible
// 4. Encapsulated display logic
// ====================================================================
public enum ReservationStatus {
    PENDING("Pending"),    // Initial status for new reservations
    APPROVED("Approved"),  // Status after admin approval
    REJECTED("Rejected");  // Status after admin rejection

    private final String displayName;  // User-friendly name for display

    // === CONSTRUCTOR ===
    // Private constructor (enums can't be instantiated outside)
    // Sets the display name for each status
    ReservationStatus(String displayName) {
        this.displayName = displayName;
    }

    // === ENCAPSULATION: Controlled access to display name ===
    public String getDisplayName() {
        return displayName;
    }

    // === POLYMORPHISM: Override toString() for easy printing ===
    @Override
    public String toString() {
        return displayName;
    }
}
