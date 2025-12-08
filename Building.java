import java.util.ArrayList;
import java.util.List;

// ====================================================================
// OOP PRINCIPLE: ENCAPSULATION - Data hiding and controlled access
// ====================================================================
// Building class encapsulates building data (name, rooms) and provides
// controlled access through public methods. Internal list management is
// hidden from outside code, protecting data integrity.
// ====================================================================
public class Building {
    // === ENCAPSULATION: Private fields ===
    private String name;              // Building name (can be changed via setter)
    private final List<String> rooms; // Room list (final reference, but list contents can change)

    // === CONSTRUCTOR ===
    // Initializes building with name and empty room list
    public Building(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();  // Encapsulation: list created internally
    }

    // === ENCAPSULATION: Controlled access through getters/setters ===
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;  // Allows controlled modification of building name
    }

    public List<String> getRooms() {
        return rooms;  // Returns reference to internal list for direct access
    }

    // === ENCAPSULATION: Business logic encapsulated in methods ===
    // These methods hide the implementation details of room management
    // Outside code doesn't need to know HOW rooms are stored or managed
    
    // Adds a room only if it doesn't already exist (prevents duplicates)
    public void addRoom(String room) {
        if (!rooms.contains(room)) {
            rooms.add(room);
        }
    }

    // Removes a room from the building
    public void removeRoom(String room) {
        rooms.remove(room);
    }

    // Checks if a specific room exists in this building
    public boolean hasRoom(String room) {
        return rooms.contains(room);
    }
}
