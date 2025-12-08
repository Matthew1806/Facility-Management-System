// ====================================================================
// OOP PRINCIPLE: INHERITANCE - SuperAdmin inherits from User
// OOP PRINCIPLE: POLYMORPHISM - Most comprehensive displayMenu() implementation
// ====================================================================
// SuperAdmin extends User with the highest level of permissions.
// Demonstrates the power of INHERITANCE: write code once in User, use in all subclasses.
// Demonstrates POLYMORPHISM: Three different implementations of displayMenu()
// (RegularUser, Admin, SuperAdmin) all accessible through User reference.
// ====================================================================
public class SuperAdmin extends User {
    // === CONSTRUCTOR ===
    // Calls parent constructor, setting role to "Super Admin"
    // Inherits all User functionality without rewriting code
    public SuperAdmin(String username, String password) {
        super(username, password, "Super Admin");
    }

    // === POLYMORPHISM: SuperAdmin-specific menu with full permissions ===
    // Overrides abstract displayMenu() from User class
    // Demonstrates how polymorphism allows different behaviors for different user types
    // while maintaining a consistent interface (all Users have displayMenu())
    @Override
    public void displayMenu() {
        boolean loggedIn = true;
        while (loggedIn) {
            Utility.clearScreen();
            FMSLogin.FMSBannerTemplate();
            System.out.println("\n--- Super Admin Menu ---");
            System.out.println("1. Add Facility");
            System.out.println("2. Update Facility");
            System.out.println("3. Delete Facility");
            System.out.println("4. View Facilities");
            System.out.println("5. Add Reservation");
            System.out.println("6. Update Reservation");
            System.out.println("7. Delete Reservation");
            System.out.println("8. View Reservations");
            System.out.println("9. Manage Reservation");
            System.out.println("10. Add Admin Account");
            System.out.println("11. View Admin Accounts");
            System.out.println("12. Update Admin Account");
            System.out.println("13. Delete Admin Account");
            System.out.println("14. Add User Account");
            System.out.println("15. View User Accounts");
            System.out.println("16. Update User Account");
            System.out.println("17. Delete User Account");
            System.out.println("18. Logout");
            int choice = InputValidator.getMenuChoice("Choose (1-18): ", 1, 18);

            switch (choice) {
                case 1:
                    FacilityService.addFacilityInteractive();
                    break;
                case 2:
                    FacilityService.updateFacilityInteractive();
                    break;
                case 3:
                    FacilityService.deleteFacilityInteractive();
                    break;
                case 4:
                    FacilityService.viewFacilitiesInteractive();
                    break;
                case 5:
                    ReservationService.addReservation();
                    break;
                case 6:
                    ReservationService.updateReservation();
                    break;
                case 7:
                    ReservationService.deleteReservation();
                    break;
                case 8:
                    ReservationService.viewReservations();
                    break;
                case 9:
                    ReservationService.manageReservation();
                    break;
                case 10:
                    AdminMenuService.handleAddAdminAccount();
                    break;
                case 11:
                    AdminMenuService.handleViewAdminAccounts();
                    break;
                case 12:
                    AdminMenuService.handleUpdateAdminAccount();
                    break;
                case 13:
                    AdminMenuService.handleDeleteAdminAccount();
                    break;
                case 14:
                    UserService.handleAddUser();
                    break;
                case 15:
                    UserService.handleViewUsers();
                    break;
                case 16:
                    UserService.handleUpdateUser();
                    break;
                case 17:
                    UserService.handleDeleteUser();
                    break;
                case 18:
                    ReservationService.logout();
                    loggedIn = false;
                    break;
            }
        }
    }
}
