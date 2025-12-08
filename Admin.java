// ====================================================================
// OOP PRINCIPLE: INHERITANCE - Admin inherits from User
// OOP PRINCIPLE: POLYMORPHISM - Different displayMenu() implementation
// ====================================================================
// Admin class extends User, gaining all User properties and methods.
// Demonstrates POLYMORPHISM: same displayMenu() method name, different behavior
// than RegularUser (more permissions and options).
// ====================================================================
public class Admin extends User {
    // === CONSTRUCTOR ===
    // Calls parent constructor, automatically setting role to "Admin"
    // Code reuse through inheritance - don't need to redefine username/password fields
    public Admin(String username, String password) {
        super(username, password, "Admin");
    }

    // === POLYMORPHISM: Admin-specific menu implementation ===
    // Same method signature as RegularUser.displayMenu(), but different behavior
    // This is runtime polymorphism - decision of which displayMenu() to call
    // is made at runtime based on the actual object type
    @Override
    public void displayMenu() {
        boolean loggedIn = true;
        while (loggedIn) {
            Utility.clearScreen();
            FMSLogin.FMSBannerTemplate();
            System.out.println("\n--- Admin Menu ---");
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
            System.out.println("11. Add User Account");
            System.out.println("12. Logout");
            int choice = InputValidator.getMenuChoice("Choose (1-12): ", 1, 12);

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
                    UserService.handleAddUser();
                    break;
                case 12:
                    ReservationService.logout();
                    loggedIn = false;
                    break;
            }
        }
    }
}
