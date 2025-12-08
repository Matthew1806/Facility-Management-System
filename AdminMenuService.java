// Handles admin menu operations, separated from UI concerns.
// This class contains all admin menu action handlers.

import java.util.List;

public class AdminMenuService {
    
    // Handles adding a new admin account
    public static void handleAddAdminAccount() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Add Admin Account");
        String newAdminUsername = InputValidator.getValidatedString("Enter new admin username: ");
        String newAdminPassword = InputValidator.getValidatedString("Enter new admin password: ");
        AdminManager.addAdmin(newAdminUsername, newAdminPassword);
        Utility.loadingAnimation();
        System.out.println("New admin added: " + newAdminUsername);
        Utility.pause();
        Utility.transition("Returning to Admin Menu");
    }

    // Handles viewing all admin accounts
    public static void handleViewAdminAccounts() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("View Admin Accounts");
        List<Admin> admins = AdminManager.getAllAdmins();
        
        DisplayHelper.displayAdminsTable(admins);
        Utility.pause();
        Utility.enterToBackToMenu();
        Utility.transition("Returning to Admin Menu");
    }

    // Handles updating an admin account
    public static void handleUpdateAdminAccount() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Update Admin Account");
        
        List<Admin> admins = AdminManager.getAllAdmins();
        if (admins.isEmpty()) {
            System.out.println("No admin accounts to update.");
            Utility.pause();
            Utility.enterToBackToMenu();
            Utility.transition("Returning to Admin Menu");
            return;
        }

        System.out.println("Select admin to update:");
        DisplayHelper.displayAdminsTable(admins);
        
        int adminIndex = InputValidator.getValidatedIndex("Choose admin number to update (0 to cancel): ", admins.size());
        if (adminIndex == -1) {
            Utility.pause();
            Utility.transition("Returning to Admin Menu");
            return;
        }

        String newUsername = InputValidator.getValidatedString("Enter new username: ");
        String newPassword = InputValidator.getValidatedString("Enter new password: ");
        
        AdminManager.updateAdmin(adminIndex, newUsername, newPassword);
        Utility.loadingAnimation();
        System.out.println("Admin account updated successfully.");
        Utility.pause();
        Utility.transition("Returning to Admin Menu");
    }

    // Handles deleting an admin account
    public static void handleDeleteAdminAccount() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Delete Admin Account");
        
        List<Admin> admins = AdminManager.getAllAdmins();
        if (admins.isEmpty()) {
            System.out.println("No admin accounts to delete.");
            Utility.pause();
            Utility.enterToBackToMenu();
            Utility.transition("Returning to Admin Menu");
            return;
        }

        System.out.println("Select admin to delete:");
        DisplayHelper.displayAdminsTable(admins);
        
        int adminIndex = InputValidator.getValidatedIndex("Choose admin number to delete (0 to cancel): ", admins.size());
        if (adminIndex == -1) {
            Utility.pause();
            Utility.transition("Returning to Admin Menu");
            return;
        }

        AdminManager.deleteAdmin(adminIndex);
        Utility.loadingAnimation();
        System.out.println("Admin account deleted successfully.");
        Utility.pause();
        Utility.transition("Returning to Admin Menu");
    }
}
