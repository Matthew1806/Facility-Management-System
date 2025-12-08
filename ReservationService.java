import java.util.List;
import java.util.ArrayList;

// Handles user interactions for reservation operations
public class ReservationService {
    private static final ReservationManager manager = new ReservationManager();

    // === CRUD OPERATIONS ===
    // Adds a new reservation with user inputs
    public static void addReservation() {
        Utility.displayHeader("Add Reservation");
        
        // Step 1: Show buildings and let user select
        List<Building> buildings = GlobalStore.getBuildings();
        if (buildings.isEmpty()) {
            System.out.println("No buildings available. Please add buildings first.");
            Utility.enterToBackToMenu();
            return;
        }
        
        // Display buildings in a table for consistent formatting
        DisplayHelper.displayBuildingsTable(buildings, "Step 1: Select a building");
        
        int buildingChoice = InputValidator.getValidatedChoice("Enter building number: ", buildings.size());
        if (buildingChoice == -1) {
            Utility.enterToBackToMenu();
            return;
        }
        Building selectedBuilding = buildings.get(buildingChoice);
        
        // Step 2: Show rooms in the selected building and let user select
        String selectedRoom = SelectionHelper.selectRoom(selectedBuilding, "\nStep 2: Select a room in " + selectedBuilding.getName());
        if (selectedRoom == null) {
            Utility.enterToBackToMenu();
            return;
        }
        
        // Step 3: Collect reservation details
        System.out.println("\nStep 3: Enter reservation details for " + selectedRoom);
        String reservationDate = InputValidator.getValidatedString("Enter date (MM-DD-YYYY): ");
        String reservationStartTime = InputValidator.getValidatedString("Enter start time (HH:MM AM/PM): ");
        String reservationEndTime = InputValidator.getValidatedString("Enter end time (HH:MM AM/PM): ");
        String reserveType = InputValidator.getValidatedString("Enter type of reservation (class or event): ");
        
        String reserveBy;
        User currentUser = GlobalStore.getCurrentUser();
        if (currentUser != null && "Regular User".equals(currentUser.getRole())) {
            reserveBy = currentUser.getUsername();
            System.out.println("Reservation will be created under: " + reserveBy);
        } else {
            reserveBy = InputValidator.getValidatedString("Enter name of reservator: ");
        }

        Reservation newReservation = new Reservation(reservationDate, reservationStartTime, reservationEndTime, reserveBy, reserveType, selectedRoom);
        manager.addReservation(newReservation);

        Utility.processingAnimation();
        System.out.println("Reservation added successfully.");
        Utility.transition("\nReturning to  Main menu...");
    }

    // Updates an existing reservation with user inputs
    public static void updateReservation() {
        Utility.displayHeader("Update Reservation");
        List<Reservation> visible = visibleReservations();
        if (visible.isEmpty()) {
            System.out.println("No reservations to update.");
            Utility.enterToBackToMenu();
            Utility.transition("\nReturning to  Main menu...");
            return;
        }

        // show visible reservations with numbering
        System.out.println("Your reservations:");
        DisplayHelper.displayReservationsForUser(visible);
        int choice = InputValidator.getValidatedIndexForList("Enter reservation number to update: ", visible);
        if (choice == -1) return;
        int reservationIndex = choice; // global index returned

        // Step 1: Show buildings and let user select
        List<Building> buildings = GlobalStore.getBuildings();
        if (buildings.isEmpty()) {
            System.out.println("No buildings available. Please add buildings first.");
            Utility.enterToBackToMenu();
            return;
        }
        
        // Display buildings in a tablze for consistent formatting
        DisplayHelper.displayBuildingsTable(buildings, "Step 1: Select a building");
        
        int buildingChoice = InputValidator.getValidatedChoice("Enter building number: ", buildings.size());
        if (buildingChoice == -1) {
            Utility.enterToBackToMenu();
            return;
        }
        Building selectedBuilding = buildings.get(buildingChoice);
        
        // Step 2: Show rooms in the selected building and let user select
        String selectedRoom = SelectionHelper.selectRoom(selectedBuilding, "\nStep 2: Select a room in " + selectedBuilding.getName());
        if (selectedRoom == null) {
            Utility.enterToBackToMenu();
            return;
        }
        
        // Step 3: Collect reservation details
        System.out.println("\nStep 3: Enter reservation details for " + selectedRoom);
        String newReservationDate = InputValidator.getValidatedString("Enter new date (MM-DD-YYYY): ");
        String newReservationStartTime = InputValidator.getValidatedString("Enter new time to start (HH:MM AM/PM): ");
        String newReservationEndTime = InputValidator.getValidatedString("Enter new time to end (HH:MM AM/PM): ");
        String newReserveType = InputValidator.getValidatedString("Enter new type of reservation (class or event): ");
        String newReserveBy;
        User currentUser2 = GlobalStore.getCurrentUser();
        if (currentUser2 != null && "Regular User".equals(currentUser2.getRole())) {
            newReserveBy = currentUser2.getUsername();
        } else {
            newReserveBy = InputValidator.getValidatedString("Enter new name of reservator: ");
        }

        Reservation updatedReservation = new Reservation(newReservationDate, newReservationStartTime, newReservationEndTime, newReserveBy, newReserveType, selectedRoom);
        manager.updateReservation(reservationIndex, updatedReservation);

        Utility.processingAnimation();
        System.out.println("Reservation updated successfully.");
        Utility.transition("\nReturning to  Main menu...");
    }

    // Deletes a reservation with user inputs
    public static void deleteReservation() {
        Utility.displayHeader("Delete Reservation");
        List<Reservation> visible = visibleReservations();
        if (visible.isEmpty()) {
            System.out.println("No reservations to delete.");
            Utility.enterToBackToMenu();
            Utility.transition("\nReturning to  Main menu...");
            return;
        }

        System.out.println("Your reservations:");
        DisplayHelper.displayReservationsForUser(visible);
        int choice = InputValidator.getValidatedIndexForList("Enter reservation number to delete: ", visible);
        if (choice == -1) return;

        manager.deleteReservation(choice);
        Utility.processingAnimation();
        System.out.println("Reservation deleted successfully.");
        Utility.transition("\nReturning to  Main menu...");
    }

    // === VISIBILITY CONTROL ===
    // Returns reservations visible to the currently logged-in user
    // Admin and Super Admin see all reservations
    // Regular users see only their own reservations
    private static List<Reservation> visibleReservations() {
        User user = GlobalStore.getCurrentUser();
        List<Reservation> allReservations = GlobalStore.getReservations();
        
        // If no user logged in or user is admin/super admin, return all reservations
        if (user == null || "Admin".equals(user.getRole()) || "Super Admin".equals(user.getRole())) {
            return allReservations;
        }
        
        // Regular user sees only their own reservations
        List<Reservation> userReservations = new ArrayList<>();
        String username = user.getUsername();
        
        for (Reservation reservation : allReservations) {
            if (reservation.getReservator().equals(username)) {
                userReservations.add(reservation);
            }
        }
        
        return userReservations;
    }

    // Views all reservations
    public static void viewReservations() {
        Utility.displayHeader("View Reservations");
        // Show only visible reservations to the current user
        List<Reservation> visible = visibleReservations();
        if (visible.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            System.out.println("Reservations:");
            DisplayHelper.displayReservationsForUser(visible);
        }
        Utility.enterToBackToMenu();
        Utility.transition("\nReturning to  Main menu...");
    }

    // Manages pending reservations - approve or reject (Admin/SuperAdmin only)
    public static void manageReservation() {
        Utility.displayHeader("Manage Reservations");
        
        List<Reservation> allReservations = GlobalStore.getReservations();
        List<Reservation> pendingReservations = new ArrayList<>();
        
        // Filter only PENDING reservations
        for (Reservation r : allReservations) {
            if (r.getStatus() == ReservationStatus.PENDING) {
                pendingReservations.add(r);
            }
        }
        
        if (pendingReservations.isEmpty()) {
            System.out.println("No pending reservations to manage.");
            Utility.enterToBackToMenu();
            Utility.transition("\nReturning to  Main menu...");
            return;
        }
        
        System.out.println("Pending Reservations:");
        DisplayHelper.displayReservationsWithReservator(pendingReservations);
        
        int choice = InputValidator.getValidatedIndexForList("Enter reservation number to manage: ", pendingReservations);
        if (choice == -1) {
            Utility.transition("\nReturning to  Main menu...");
            return;
        }
        
        // Get the actual reservation from the global list
        Reservation selectedReservation = pendingReservations.get(choice);
        
        // Ask admin to approve or reject
        System.out.println("\n1. Approve");
        System.out.println("2. Reject");
        int action = InputValidator.getValidatedChoice("Choose action: ", 2);
        
        if (action == 0) {  // Approve
            selectedReservation.setStatus(ReservationStatus.APPROVED);
            Utility.processingAnimation();
            System.out.println("Reservation approved successfully.");
        } else if (action == 1) {  // Reject
            selectedReservation.setStatus(ReservationStatus.REJECTED);
            Utility.processingAnimation();
            System.out.println("Reservation rejected.");
        }
        
        Utility.transition("\nReturning to  Main menu...");
    }

    // Handles logout process
    public static void logout() {
        Utility.loadingAnimation();
        System.out.println("Logging out...");
        // clear session
        GlobalStore.clearCurrentUser();
        Utility.pause();
        Utility.transition("Returning to main menu...");
        Utility.clearScreen();
    }
}
