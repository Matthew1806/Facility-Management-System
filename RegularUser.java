// ====================================================================
// OOP PRINCIPLE: INHERITANCE - RegularUser inherits from User
// OOP PRINCIPLE: POLYMORPHISM - Overrides displayMenu() with specific behavior
// ====================================================================
// This class demonstrates INHERITANCE by extending User, gaining all User's
// properties (username, password, role) and methods (getters).
// It demonstrates POLYMORPHISM by providing its own implementation of displayMenu().
// ====================================================================
public class RegularUser extends User {

    // === CONSTRUCTOR ===
    // Calls parent constructor using super(), automatically setting role to "Regular User"
    // This ensures consistency - all RegularUser objects have the same role
    public RegularUser(String username, String password) {
        super(username, password, "Regular User");
    }

    // === POLYMORPHISM IN ACTION ===
    // This method OVERRIDES the abstract displayMenu() from User class
    // Provides RegularUser-specific menu options (limited permissions)
    // @Override annotation ensures we're actually overriding a parent method
    @Override
    public void displayMenu() {
        boolean loggedIn = true;
        while (loggedIn) {
            Utility.clearScreen();
            FMSLogin.FMSBannerTemplate();
            Utility.displayHeader("Regular User Menu");
            System.out.println("1. Add Reservation");
            System.out.println("2. Update Reservation");
            System.out.println("3. Delete Reservation");
            System.out.println("4. View My Reservation");
            System.out.println("5. Logout");
            int choice = InputValidator.getMenuChoice("Choose (1-5): ", 1, 5);

            switch (choice) {
                case 1:
                    ReservationService.addReservation();
                    break;

                case 2:
                    ReservationService.updateReservation();
                    break;

                case 3:
                    ReservationService.deleteReservation();
                    break;

                case 4:
                    ReservationService.viewReservations();
                    break;

                case 5:
                    ReservationService.logout();
                    loggedIn = false;
                    break;
            }
        }
    }
}