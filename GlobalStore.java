import java.util.ArrayList;
import java.util.List;

// ====================================================================
// DESIGN PATTERN: SINGLETON - Single global data store
// OOP PRINCIPLE: ENCAPSULATION - Private data with controlled access
// ====================================================================
// GlobalStore implements a SINGLETON pattern - there's only one instance of this
// data storage throughout the application. All ArrayLists are centralized here,
// preventing scattered data management and ensuring data consistency.
// 
// This class demonstrates ENCAPSULATION by keeping all data private and providing
// controlled access through public static methods (getters/setters).
// ====================================================================
public final class GlobalStore {
    // === ENCAPSULATION: All data storage is private and static ===
    // Static = shared across entire application (singleton behavior)
    // Final collections = reference cannot be changed (but contents can be modified)
    private static final List<User> users = new ArrayList<>();
    private static final List<Reservation> reservations = new ArrayList<>();
    private static final List<Building> buildings = new ArrayList<>();
    private static final List<Admin> admins = new ArrayList<>();
    private static final List<RegularUser> regularUsers = new ArrayList<>();
    private static final List<SuperAdmin> superAdmins = new ArrayList<>();
    private static User currentUser = null;  // Tracks currently logged-in user

    // === SINGLETON: Private constructor prevents instantiation ===
    // This ensures nobody can create a GlobalStore object - it's purely static
    private GlobalStore() {
        // prevent instantiation
    }

    // === INITIALIZATION: Populates data store with default values ===
    // Called once at application startup to load sample data
    // Demonstrates centralized data initialization
    public static void initialize() {
        if (!buildings.isEmpty()) {
            return; // Already initialized - prevents duplicate data
        }
        
        // Initialize buildings with rooms
        Building cecs = new Building("CECS Building");
        cecs.addRoom("CECS 501");
        cecs.addRoom("CECS 502");
        cecs.addRoom("CECS 503");
        buildings.add(cecs);

        Building vmb = new Building("Valerio Malabanan Building (VMB)");
        vmb.addRoom("Science Lab 1");
        vmb.addRoom("Science Lab 2");
        vmb.addRoom("VMB 301");
        vmb.addRoom("VMB 302");
        vmb.addRoom("VMB 303");
        vmb.addRoom("VMB 401");
        vmb.addRoom("VMB 402");
        vmb.addRoom("VMB 403");
        vmb.addRoom("VMB 502");
        vmb.addRoom("VMB 503");
        vmb.addRoom("Multimedia");
        buildings.add(vmb);

        Building gzb = new Building("Gregorio-Zara Building (GZB)");
        gzb.addRoom("GZB Ground Floor");
        gzb.addRoom("GZB 201");
        gzb.addRoom("GZB 202");
        gzb.addRoom("GZB 203");
        gzb.addRoom("GZB 204");
        gzb.addRoom("GZB 205");
        gzb.addRoom("GZB 301");
        gzb.addRoom("GZB 302");
        gzb.addRoom("GZB 303");
        gzb.addRoom("GZB 304");
        gzb.addRoom("GZB 305");
        buildings.add(gzb);

        Building abb = new Building("Andres Bonifacio Building (ABB)");
        abb.addRoom("ABB 101");
        abb.addRoom("ABB 102");
        abb.addRoom("ABB 103");
        abb.addRoom("ABB 202");
        abb.addRoom("ABB 203");
        abb.addRoom("ABB 301");
        abb.addRoom("ABB 302");
        abb.addRoom("ABB 303");
        abb.addRoom("ABB 401");
        abb.addRoom("ABB 402");
        abb.addRoom("ABB 403");
        buildings.add(abb);

        // Sample Regular Users
        regularUsers.add(new RegularUser("errolmatthew", "errolmatthew"));
        regularUsers.add(new RegularUser("jamesethan", "jamesethan"));
        regularUsers.add(new RegularUser("dianna", "dianna"));
        regularUsers.add(new RegularUser("angelo", "angelo"));

        // Sample Admins
        admins.add(new Admin("admin1", "admin1"));
        admins.add(new Admin("admin2", "admin2"));
        admins.add(new Admin("admin3", "admin3"));

        // Sample Super Admin
        superAdmins.add(new SuperAdmin("superadmin", "superadmin"));

        // Sample reservations
        reservations.add(new Reservation("12-15-2025", "09:00 AM", "11:00 AM", "errolmatthew", "class", "CECS 501"));
        reservations.add(new Reservation("12-16-2025", "02:00 PM", "04:00 PM", "errolmatthew", "event", "Science Lab 1"));
        reservations.add(new Reservation("12-17-2025", "10:00 AM", "12:00 PM", "jamesethan", "class", "VMB 301"));
        reservations.add(new Reservation("12-18-2025", "01:00 PM", "03:00 PM", "jamesethan", "event", "GZB 201"));
        reservations.add(new Reservation("12-19-2025", "08:00 AM", "10:00 AM", "dianna", "class", "ABB 101"));
        reservations.add(new Reservation("12-20-2025", "03:00 PM", "05:00 PM", "dianna", "event", "VMB 502"));
        reservations.add(new Reservation("12-21-2025", "11:00 AM", "01:00 PM", "angelo", "class", "CECS 502"));
        reservations.add(new Reservation("12-22-2025", "09:00 AM", "11:00 AM", "angelo", "event", "Multimedia"));
    }

    // === ENCAPSULATION: Controlled data access through getters ===
    // Returns COPY of lists for users (prevents external modification)
    // Returns DIRECT REFERENCE for others (allows managed modification)
    
    // CURRENTLY UNUSED: Returns defensive copy of all users (combined list)
    // Could be used in: Future user management features that need all user types in one list
    // Note: Currently we use separate lists (getAdmins(), getRegularUsers(), getSuperAdmins())
    public static List<User> getUsers() {
        return new ArrayList<>(users);  // Defensive copy
    }

    public static List<Reservation> getReservations() {
        return reservations;  // Direct reference (managed by ReservationManager)
    }

    public static List<Building> getBuildings() {
        return buildings;  // Direct reference (managed by FacilityManager)
    }

    public static List<Admin> getAdmins() {
        return admins;  // Direct reference for CRUD operations
    }

    public static List<RegularUser> getRegularUsers() {
        return regularUsers;  // Direct reference for CRUD operations
    }

    // Returns list of SuperAdmins
    // USAGE: Called in AuthenticationService.authenticateSuperAdmin() to verify login credentials
    // Used during login process to check if username/password match any SuperAdmin account
    public static List<SuperAdmin> getSuperAdmins() {
        return superAdmins;  // Direct reference for CRUD operations
    }

    // Session management - tracks currently logged-in user
    public static User getCurrentUser() {
        return currentUser;
    }

    // === CONTROLLED MODIFICATION: Session management ===
    // Sets the currently logged-in user
    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    // Clears current user session (logout)
    public static void clearCurrentUser() {
        currentUser = null;
    }

    // === DATA MODIFICATION: Add methods for user types ===
    // These methods provide controlled way to add new users to the system
    public static void addAdmin(Admin admin) {
        admins.add(admin);
    }

    public static void addRegularUser(RegularUser user) {
        regularUsers.add(user);
    }

    // CURRENTLY UNUSED: Method to add new SuperAdmin accounts
    // Could be used in: Future feature for SuperAdmin account creation
    // Note: Currently SuperAdmin is initialized only in initialize() method
    // USAGE: Would be called when implementing "Add SuperAdmin Account" feature
    public static void addSuperAdmin(SuperAdmin superAdmin) {
        superAdmins.add(superAdmin);
    }
}

