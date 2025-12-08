// Handles user menu operations, separated from UI concerns.
// This class contains all user management action handlers.

import java.util.List;

public class UserService {
    
    // Handles adding a new user account
    public static void handleAddUser() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Add User Account");
        String newUserUsername = InputValidator.getValidatedString("Enter new user username: ");
        String newUserPassword = InputValidator.getValidatedString("Enter new user password: ");
        UserManager.addUser(newUserUsername, newUserPassword);
        Utility.loadingAnimation();
        System.out.println("New user added: " + newUserUsername);
        Utility.pause();
        Utility.transition("Returning to Admin Menu");
    }

    // Handles viewing all user accounts
    public static void handleViewUsers() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("View User Accounts");
        List<RegularUser> users = UserManager.getAllUsers();
        
        if (users.isEmpty()) {
            System.out.println("No user accounts found.");
            Utility.enterToBackToMenu();
            Utility.transition("\nReturning to Admin Menu...");
        } else {
            System.out.println("User Accounts:");
            DisplayHelper.displayUsersTable(users);
            Utility.enterToBackToMenu();
            Utility.transition("\nReturning to Admin Menu...");
        }
        Utility.pause();
    }

    // Handles updating a user account
    public static void handleUpdateUser() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Update User Account");
        
        List<RegularUser> users = UserManager.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No user accounts to update.");
            Utility.pause();
            Utility.enterToBackToMenu();
            return;
        }

        System.out.println("Select user to update:");
        DisplayHelper.displayUsersTable(users);
        
        int userIndex = InputValidator.getValidatedIndex("Choose user to update (0 to cancel): ", users.size());
        if (userIndex == -1) {
            Utility.pause();
            Utility.transition("Returning to Admin Menu");
            return;
        }

        String newUsername = InputValidator.getValidatedString("Enter new username: ");
        String newPassword = InputValidator.getValidatedString("Enter new password: ");
        
        UserManager.updateUser(userIndex, newUsername, newPassword);
        Utility.loadingAnimation();
        System.out.println("User account updated successfully.");
        Utility.pause();
        Utility.transition("Returning to Admin Menu");
    }

    // Handles deleting a user account
    public static void handleDeleteUser() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Delete User Account");
        
        List<RegularUser> users = UserManager.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No user accounts to delete.");
            Utility.pause();
            Utility.enterToBackToMenu();
            return;
        }

        System.out.println("Select user to delete:");
        DisplayHelper.displayUsersTable(users);
        
        int userIndex = InputValidator.getValidatedIndex("Choose user to delete (0 to cancel): ", users.size());
        if (userIndex == -1) {
            Utility.pause();
            Utility.transition("Returning to Admin Menu");
            return;
        }

        UserManager.deleteUser(userIndex);
        Utility.loadingAnimation();
        System.out.println("User account deleted successfully.");
        Utility.pause();
        Utility.transition("Returning to Admin Menu");
    }
}
