// Handles admin CRUD operations (add, update, delete, view).
// This follows Single Responsibility Principle.

import java.util.List;

public class AdminManager {

    // Gets all admins
    public static List<Admin> getAllAdmins() {
        return GlobalStore.getAdmins();
    }

    // === CREATE ===
    // Adds a new admin account to the system
    public static void addAdmin(String username, String password) {
        Admin newAdmin = new Admin(username, password);
        GlobalStore.addAdmin(newAdmin);
    }

    // === UPDATE ===
    // Updates an existing admin at the given index
    public static void updateAdmin(int index, String newUsername, String newPassword) {
        List<Admin> admins = GlobalStore.getAdmins();
        if (index >= 0 && index < admins.size()) {
            Admin updatedAdmin = new Admin(newUsername, newPassword);
            admins.set(index, updatedAdmin);
        }
    }

    // === DELETE ===
    // Deletes an admin at the given index
    public static void deleteAdmin(int index) {
        List<Admin> admins = GlobalStore.getAdmins();
        if (index >= 0 && index < admins.size()) {
            admins.remove(index);
        }
    }
}
