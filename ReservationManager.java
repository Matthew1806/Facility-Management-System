// ====================================================================
// DESIGN PRINCIPLE: SINGLE RESPONSIBILITY PRINCIPLE (SRP)
// DESIGN PATTERN: CRUD Operations (Create, Read, Update, Delete)
// ====================================================================
// ReservationManager has ONE responsibility: manage reservation data.
// It provides CRUD operations but doesn't handle user interaction or UI.
// This separation makes the code modular and reusable.
// ====================================================================
public class ReservationManager {
    // Public constructor allows creating instances if needed
    public ReservationManager() {}

    // === CRUD OPERATIONS ===
    // CREATE: Adds a new reservation to the data store
    public void addReservation(Reservation reservation) {
        GlobalStore.getReservations().add(reservation);
    }

    // UPDATE: Replaces an existing reservation at given index
    public void updateReservation(int index, Reservation newReservation) {
        java.util.List<Reservation> reservations = GlobalStore.getReservations();
        if (index >= 0 && index < reservations.size()) {
            reservations.set(index, newReservation);
        }
    }

    // DELETE: Removes a reservation at given index
    public void deleteReservation(int index) {
        java.util.List<Reservation> reservations = GlobalStore.getReservations();
        if (index >= 0 && index < reservations.size()) {
            reservations.remove(index);
        }
    }

    // READ: Retrieves a reservation by index
    public Reservation getReservation(int index) {
        java.util.List<Reservation> reservations = GlobalStore.getReservations();
        if (index >= 0 && index < reservations.size()) {
            return reservations.get(index);
        }
        return null;
    }

    // === DISPLAY OPERATIONS ===
    // Displays all reservations in table format
    public void viewReservations() {
        java.util.List<Reservation> reservations = GlobalStore.getReservations();
        DisplayHelper.displayReservations(reservations);
    }
}
