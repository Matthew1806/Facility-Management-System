import java.util.List;

// ====================================================================
// DESIGN PRINCIPLE: DON'T REPEAT YOURSELF (DRY)
// DESIGN PATTERN: Helper/Utility class for common selection logic
// ====================================================================
// SelectionHelper eliminates duplicate building/room selection code.
// Before: FacilityService and ReservationService both had similar code
// for selecting buildings and rooms.
// After: Both services call SelectionHelper methods (code reuse).
// ====================================================================
public final class SelectionHelper {
    // === SINGLETON-LIKE: Private constructor prevents instantiation ===
    private SelectionHelper() {
        // prevent instantiation - this is a utility class
    }

    // === BUILDING SELECTION ===
    // Lets user select a building from the global store.
    // allowNew: If true, allows user to create a new building (choice 0)
    // Returns: Selected Building object, or null if cancelled/invalid
    public static Building selectBuilding(boolean allowNew) {
        List<Building> buildings = GlobalStore.getBuildings();
        
        if (buildings.isEmpty()) {
            if (!allowNew) {
                System.out.println("No buildings available.");
                return null;
            }
            System.out.println("No buildings available yet.");
        } else {
            // Display buildings table with appropriate title
            if (allowNew) {
                DisplayHelper.displayBuildingsTable(buildings, "Choose a building number or 0 to create a new building:");
            } else {
                DisplayHelper.displayBuildingsTable(buildings, "Select building number:");
            }
        }

        int choice;
        if (!buildings.isEmpty()) {
            int minChoice;
            String prompt;
            
            if (allowNew) {
                prompt = "Enter building number ('0' if new building): ";
                minChoice = 0;
            } else {
                prompt = "Building number: ";
                minChoice = 1;
            }
            
            choice = InputValidator.getMenuChoice(prompt, minChoice, buildings.size());
        } else {
            choice = 0;
        }

        if (choice == 0) {
            if (!allowNew) {
                return null;
            }
            String buildingName = InputValidator.getValidatedString("Enter new building name: ");
            Building newBuilding = new Building(buildingName);
            GlobalStore.getBuildings().add(newBuilding);
            return newBuilding;
        }

        return buildings.get(choice - 1);
    }

    // === ROOM SELECTION ===
    // Lets user select a room from a building.
    // building: Building to select room from
    // title: Title to display above the room list
    // Returns: Selected room name, or null if building has no rooms
    public static String selectRoom(Building building, String title) {
        List<String> rooms = building.getRooms();
        
        if (rooms.isEmpty()) {
            System.out.println("No rooms in this building.");
            return null;
        }

        DisplayHelper.displayRoomsTable(rooms, title);
        int choice = InputValidator.getMenuChoice("Room number: ", 1, rooms.size());
        return rooms.get(choice - 1);
    }

    // Lets user select a room and returns the index (0-based).
    // building: Building to select room from
    // title: Title to display above the room list
    // Returns: Selected room index, or -1 if building has no rooms
    public static int selectRoomIndex(Building building, String title) {
        List<String> rooms = building.getRooms();
        
        if (rooms.isEmpty()) {
            System.out.println("No rooms in this building.");
            return -1;
        }

        DisplayHelper.displayRoomsTable(rooms, title);
        return InputValidator.getMenuChoice("Room number: ", 1, rooms.size()) - 1;
    }
}
