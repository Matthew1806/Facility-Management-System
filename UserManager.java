import java.util.List;

public class UserManager {
    
    public static void addUser(String username, String password) {
        RegularUser newUser = new RegularUser(username, password);
        GlobalStore.addRegularUser(newUser);
    }

    public static List<RegularUser> getAllUsers() {
        return GlobalStore.getRegularUsers();
    }

    // === UPDATE ===
    // Updates an existing user at the given index
    public static void updateUser(int index, String newUsername, String newPassword) {
        List<RegularUser> users = GlobalStore.getRegularUsers();
        if (index >= 0 && index < users.size()) {
            RegularUser updatedUser = new RegularUser(newUsername, newPassword);
            users.set(index, updatedUser);
        }
    }

    // === DELETE ===
    // Deletes a user at the given index
    public static void deleteUser(int index) {
        List<RegularUser> users = GlobalStore.getRegularUsers();
        if (index >= 0 && index < users.size()) {
            users.remove(index);
        }
    }
}
