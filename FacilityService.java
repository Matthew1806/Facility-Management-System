// Handles facility UI operations (add, update, delete, view).
// This class handles all user interactions for facility management.

import java.util.List;

public class FacilityService {
    
    // === FACILITY CREATION ===
    // Add a room to a building group
    public static void addFacilityInteractive() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Add Facility");

        Building selectedBuilding = SelectionHelper.selectBuilding(true);
        if (selectedBuilding == null) {
            return;
        }

        // Show existing rooms in the building
        List<String> existingRooms = FacilityManager.getRoomsInBuilding(selectedBuilding);
        if (!existingRooms.isEmpty()) {
            System.out.println("\nExisting rooms in " + selectedBuilding.getName() + ":");
            DisplayHelper.displayRoomsTable(existingRooms, "");
            System.out.println();
        }

        String room = InputValidator.getValidatedString("Enter room name to add: ");
        FacilityManager.addRoom(selectedBuilding, room);
        Utility.loadingAnimation();
        System.out.println("Added " + room + " to " + selectedBuilding.getName() + ".");
        Utility.pause();
    }

    // === FACILITY MODIFICATION ===
    // Update a room name
    public static void updateFacilityInteractive() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Update Facility");

        List<Building> buildings = FacilityManager.getAllBuildings();
        if (buildings.isEmpty()) {
            System.out.println("No buildings available.");
            Utility.pause();
            return;
        }

        Building selectedBuilding = SelectionHelper.selectBuilding(false);
        if (selectedBuilding == null) {
            return;
        }

        int rChoice = SelectionHelper.selectRoomIndex(selectedBuilding, "Select room number to rename:");
        if (rChoice == -1) {
            Utility.enterToBackToMenu();
            Utility.transition("\nReturning to  Main menu...");
            return;
        }

        String newName = InputValidator.getValidatedString("Enter new room name: ");
        FacilityManager.updateRoom(selectedBuilding, rChoice, newName);
        Utility.loadingAnimation();
        System.out.println("Room updated.");
        Utility.pause();
    }

    // === FACILITY DELETION ===
    // Delete a room
    public static void deleteFacilityInteractive() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Delete Facility");

        List<Building> buildings = FacilityManager.getAllBuildings();
        if (buildings.isEmpty()) {
            System.out.println("No buildings available.");
            Utility.pause();
            return;
        }

        Building selectedBuilding = SelectionHelper.selectBuilding(false);
        if (selectedBuilding == null) {
            return;
        }

        int rChoice = SelectionHelper.selectRoomIndex(selectedBuilding, "Select room number to delete:");
        if (rChoice == -1) {
            Utility.enterToBackToMenu();
            Utility.transition("\nReturning to  Main menu...");
            return;
        }

        String removed = FacilityManager.getRoomsInBuilding(selectedBuilding).get(rChoice);
        FacilityManager.deleteRoom(selectedBuilding, rChoice);
        Utility.loadingAnimation();
        System.out.println("Removed " + removed + " from " + selectedBuilding.getName() + ".");
        Utility.pause();
    }

    // === FACILITY VIEWING ===
    // View all groups and rooms
    public static void viewFacilitiesInteractive() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("View Facilities");

        List<Building> buildings = FacilityManager.getAllBuildings();
        if (buildings.isEmpty()) {
            System.out.println("No buildings defined.");
            Utility.pause();
            return;
        }

        DisplayHelper.displayBuildingRoomTable(buildings);
        Utility.enterToBackToMenu();
    }
}
