import java.util.List;

public class FacilityManager {
    
    // === CREATE ===
    // Adds a new room to a building
    public static void addRoom(Building building, String roomName) {
        if (building != null && roomName != null && !roomName.isEmpty()) {
            building.addRoom(roomName);
        }
    }

    // === READ ===
    // Gets all buildings
    public static List<Building> getAllBuildings() {
        return GlobalStore.getBuildings();
    }

    // Gets a building by index
    public static Building getBuilding(int index) {
        List<Building> buildings = GlobalStore.getBuildings();
        if (index >= 0 && index < buildings.size()) {
            return buildings.get(index);
        }
        return null;
    }

    // Gets rooms in a building
    public static List<String> getRoomsInBuilding(Building building) {
        if (building != null) {
            return building.getRooms();
        }
        return null;
    }

    // === UPDATE ===
    // Updates a room name in a building
    public static void updateRoom(Building building, int roomIndex, String newRoomName) {
        if (building != null && newRoomName != null && !newRoomName.isEmpty()) {
            List<String> rooms = building.getRooms();
            if (roomIndex >= 0 && roomIndex < rooms.size()) {
                rooms.set(roomIndex, newRoomName);
            }
        }
    }

    // === DELETE ===
    // Deletes a room from a building
    public static void deleteRoom(Building building, int roomIndex) {
        if (building != null) {
            List<String> rooms = building.getRooms();
            if (roomIndex >= 0 && roomIndex < rooms.size()) {
                rooms.remove(roomIndex);
            }
        }
    }
}
