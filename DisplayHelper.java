import java.util.List;

// ====================================================================
// DESIGN PRINCIPLE: SEPARATION OF CONCERNS
// DESIGN PRINCIPLE: DON'T REPEAT YOURSELF (DRY)
// OOP PRINCIPLE: STATIC UTILITY CLASS for display logic
// ====================================================================
// DisplayHelper centralizes ALL display/UI rendering logic in one place.
// Instead of each class formatting its own output, they call DisplayHelper.
// Benefits:
// 1. Consistent UI across application
// 2. Easy to change display format (modify once, affects everywhere)
// 3. Service classes focus on logic, not formatting
// 4. Eliminates duplicate formatting code
// ====================================================================
public final class DisplayHelper {
    // === SINGLETON-LIKE: Private constructor prevents instantiation ===
    // This class is purely static utility methods, no objects needed
    private DisplayHelper() {
        // prevent instantiation
    }

    // === TABLE DISPLAY ===
    // Displays buildings in a formatted table with consistent styling.
    // buildings: List of Building objects
    // title: Title to display above table
    public static void displayBuildingsTable(List<Building> buildings, String title) {
        System.out.println(title);
        // Wider columns - NO TRUNCATE
        System.out.println("┌──────┬──────────────────────────────────────────────────────┐");
        System.out.println("│ No.  │ Building Name                                        │");
        System.out.println("├──────┼──────────────────────────────────────────────────────┤");
        for (int i = 0; i < buildings.size(); i++) {
            System.out.printf("│ %-4d │ %-52s │%n", (i + 1), buildings.get(i).getName());
        }
        System.out.println("└──────┴──────────────────────────────────────────────────────┘");
    }

    // Displays rooms in a formatted table.
    // rooms: List of room names
    // title: Title to display above table
    public static void displayRoomsTable(List<String> rooms, String title) {
        System.out.println(title);
        // Wider room column - NO TRUNCATE
        System.out.println("┌──────┬──────────────────────────────────────────────────────┐");
        System.out.println("│ No.  │ Room Name                                            │");
        System.out.println("├──────┼──────────────────────────────────────────────────────┤");
        for (int i = 0; i < rooms.size(); i++) {
            System.out.printf("│ %-4d │ %-52s │%n", (i + 1), rooms.get(i));
        }
        System.out.println("└──────┴──────────────────────────────────────────────────────┘");
    }

    // Displays building-room combined view (2-column table).
    // buildings: List of Building objects
    public static void displayBuildingRoomTable(List<Building> buildings) {
        // Wider building and room columns - NO TRUNCATE
        System.out.println("┌────┬──────────────────────────────────────────────────────┬────┬──────────────────────────────────────────────────────┐");
        System.out.println("│Bldg│ Building Name                                        │Room│ Room Name                                            │");
        System.out.println("├────┼──────────────────────────────────────────────────────┼────┼──────────────────────────────────────────────────────┤");
        for (int i = 0; i < buildings.size(); i++) {
            Building building = buildings.get(i);
            List<String> rooms = building.getRooms();
            if (!rooms.isEmpty()) {
                for (int j = 0; j < rooms.size(); j++) {
                    if (j == 0) {
                        System.out.printf("│%2d  │ %-52s │%2d  │ %-52s │%n", (i + 1), building.getName(), (j + 1), rooms.get(j));
                    } else {
                        System.out.printf("│    │ %-52s │%2d  │ %-52s │%n", "", (j + 1), rooms.get(j));
                    }
                }
            } else {
                System.out.printf("│%2d  │ %-52s │    │ (no rooms)                                           │%n", (i + 1), building.getName());
            }
        }
        System.out.println("└────┴──────────────────────────────────────────────────────┴────┴──────────────────────────────────────────────────────┘");
    }

    // === RESERVATION DISPLAY ===
    // Displays a list of reservations in simple numbered format.
    // reservations: List of Reservation objects
    public static void displayReservations(List<Reservation> reservations) {
    if (reservations == null || reservations.isEmpty()) {
        System.out.println("No reservations to display.");
        System.out.println();
        return;
    }

        // Print table header - NO TRUNCATE, FULL INFO!
        System.out.println("┌────┬──────────────────────────────────┬──────────────┬──────────────────────┬──────────────┬────────────┐");
        System.out.printf("│ %-2s │ %-32s │ %-12s │ %-20s │ %-12s │ %-10s │%n",
            "No", "Room", "Date", "Time", "Type", "Status");
        System.out.println("├────┼──────────────────────────────────┼──────────────┼──────────────────────┼──────────────┼────────────┤");

        // Print table rows - NO TRUNCATE!
        for (int i = 0; i < reservations.size(); i++) {
            Reservation r = reservations.get(i);
            String time = r.getStartTime() + "-" + r.getEndTime();
            System.out.printf("│ %-2d │ %-32s │ %-12s │ %-20s │ %-12s │ %-10s │%n",
                (i + 1),
                r.getRoom(),
                r.getDate(),
                time,
                r.getType(),
                r.getStatus().getDisplayName()
            );
        }
        System.out.println("└────┴──────────────────────────────────┴──────────────┴──────────────────────┴──────────────┴────────────┘");
    System.out.println();
}

    // Displays reservations with reservator name (for admins and super admins)
    // reservations: List of Reservation objects
    public static void displayReservationsWithReservator(List<Reservation> reservations) {
        if (reservations == null || reservations.isEmpty()) {
            System.out.println("No reservations to display.");
            System.out.println();
            return;
        }

        // Print table header - FULL INFO, NO TRUNCATE!
        System.out.println("┌────┬──────────────────────┬──────────────────────────────────┬──────────────┬──────────────────────┬──────────────┬────────────┐");
        System.out.printf("│ %-2s │ %-20s │ %-32s │ %-12s │ %-20s │ %-12s │ %-10s │%n",
            "No", "Reservator", "Room", "Date", "Time", "Type", "Status");
        System.out.println("├────┼──────────────────────┼──────────────────────────────────┼──────────────┼──────────────────────┼──────────────┼────────────┤");

        // Print table rows - NO TRUNCATE!
        for (int i = 0; i < reservations.size(); i++) {
            Reservation r = reservations.get(i);
            String time = r.getStartTime() + "-" + r.getEndTime();
            System.out.printf("│ %-2d │ %-20s │ %-32s │ %-12s │ %-20s │ %-12s │ %-10s │%n",
                (i + 1),
                r.getReservator(),
                r.getRoom(),
                r.getDate(),
                time,
                r.getType(),
                r.getStatus().getDisplayName()
            );
        }
        System.out.println("└────┴──────────────────────┴──────────────────────────────────┴──────────────┴──────────────────────┴──────────────┴────────────┘");
        System.out.println();
    }

    // === UTILITY METHODS ===
    // Displays reservations based on user role
    // Shows reservator column for admins/super admins, hides it for regular users
    public static void displayReservationsForUser(List<Reservation> reservations) {
        User currentUser = GlobalStore.getCurrentUser();
        if (currentUser != null && ("Admin".equals(currentUser.getRole()) || "Super Admin".equals(currentUser.getRole()))) {
            displayReservationsWithReservator(reservations);
        } else {
            displayReservations(reservations);
        }
    }

    // Displays admin accounts in a simple table format
    public static void displayAdminsTable(java.util.List<Admin> admins) {
        if (admins == null || admins.isEmpty()) {
            System.out.println("No admin accounts to display.");
            System.out.println();
            return;
        }

        // Print table header - NO TRUNCATE
        System.out.println("┌────┬──────────────────────────────────┐");
        System.out.printf("│ %-2s │ %-32s │%n", "No", "Username");
        System.out.println("├────┼──────────────────────────────────┤");

        // Print table rows - NO TRUNCATE
        for (int i = 0; i < admins.size(); i++) {
            Admin admin = admins.get(i);
            System.out.printf("│ %-2d │ %-32s │%n", (i + 1), admin.getUsername());
        }
        System.out.println("└────┴──────────────────────────────────┘");
        System.out.println();
    }

    // Displays user accounts in a simple table format
    public static void displayUsersTable(java.util.List<RegularUser> users) {
        if (users == null || users.isEmpty()) {
            System.out.println("No user accounts to display.");
            System.out.println();
            return;
        }

        // Print table header - NO TRUNCATE
        System.out.println("┌────┬──────────────────────────────────┐");
        System.out.printf("│ %-2s │ %-32s │%n", "No", "Username");
        System.out.println("├────┼──────────────────────────────────┤");

        // Print table rows - NO TRUNCATE
        for (int i = 0; i < users.size(); i++) {
            RegularUser user = users.get(i);
            System.out.printf("│ %-2d │ %-32s │%n", (i + 1), user.getUsername());
        }
        System.out.println("└────┴──────────────────────────────────┘");
        System.out.println();
    }
}
