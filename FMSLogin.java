// Handles login UI and authentication flow
public class FMSLogin {

    // === WELCOME INTRO ===
    public static void welcomeIntro() {
        Utility.clearScreen();
        Utility.typeWriterAnimation("      Welcome to the BSU Lipa Facility Management System!", 50);
        Utility.typeWriterAnimation("Reserve with ease. Manage with confidence. Powered by BSU Lipa.", 20);
        Utility.pause();
        Utility.pause();
        Utility.pause();
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n");
        Utility.progressBar("Loading", 55, 60);
        Utility.pause();
        System.out.println("Initializing system...");
        Utility.pause();
        Utility.transition("Launching application");
        Utility.pause();
        Utility.pause();
    }

    // Displays the application banner
    public static void FMSBannerTemplate() {
        System.out.println("╔══════════════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                              Batangas State University TNEU - Lipa Campus                        ║");
        System.out.println("║                                      Facility Management System                                  ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════════════════════╝");
    }

    // Displays the login menu options
    public static void loginFeature() {
        FMSLogin.FMSBannerTemplate();
        Utility.displayHeader("Login Menu");
        System.out.println("1. Login as User");
        System.out.println("2. Login as Admin");
        System.out.println("3. Login as Super Admin");
        System.out.println("4. Exit");
    }

    // Main login loop
    public static void run() {
        boolean running = true;
        while (running) {
            Utility.clearScreen();
            FMSLogin.loginFeature();
            int choice = InputValidator.getMenuChoiceForLogin("Choose (1-4): ", 1, 4);

            switch (choice) {
                case 1:
                    handleUserLogin();
                    break;
                case 2:
                    handleAdminLogin();
                    break;
                case 3:
                    handleSuperAdminLogin();
                    break;
                case 4:
                    Utility.clearScreen();
                    handleExit();
                    running = false;
                    break;
            }
        }
    }

    // Handles regular user login
    private static void handleUserLogin() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        System.out.println("\nEnter your credentials to login as User.");
        String userUsername = InputValidator.getValidatedString("Enter username: ");
        String userPassword = InputValidator.getValidatedString("Enter password: ");
        RegularUser loggedInUser = AuthenticationService.authenticateUser(userUsername, userPassword);
        if (loggedInUser != null) {
            System.out.println("Login successful as " + loggedInUser.getRole() + ".");
            Utility.transition("\nAccessing user dashboard");
            GlobalStore.setCurrentUser(loggedInUser);
            loggedInUser.displayMenu();
        } else {
            System.out.println("Invalid credentials.");
            Utility.pause();
            Utility.transition("\nReturning to main menu");
        }
    }

    // Handles admin login
    private static void handleAdminLogin() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        System.out.println("\nEnter your credentials to login as Admin.");
        String adminUsername = InputValidator.getValidatedString("Enter username: ");
        String adminPassword = InputValidator.getValidatedString("Enter password: ");
        Admin loggedInAdmin = AuthenticationService.authenticateAdmin(adminUsername, adminPassword);
        if (loggedInAdmin != null) {
            System.out.println("Login successful as " + loggedInAdmin.getRole() + ".");
            Utility.transition("\nAccessing admin dashboard");
            GlobalStore.setCurrentUser(loggedInAdmin);
            loggedInAdmin.displayMenu();
        } else {

            System.out.println("Invalid credentials.");
            Utility.pause();
            Utility.transition("\nReturning to main menu");
        }
    }

    // Handles super admin login
    private static void handleSuperAdminLogin() {
        Utility.clearScreen();
        FMSLogin.FMSBannerTemplate();
        System.out.println("\nEnter your credentials to login as Super Admin.");
        String superAdminUsername = InputValidator.getValidatedString("Enter username: ");
        String superAdminPassword = InputValidator.getValidatedString("Enter password: ");
        SuperAdmin loggedInSuperAdmin = AuthenticationService.authenticateSuperAdmin(superAdminUsername, superAdminPassword);
        if (loggedInSuperAdmin != null) {
            System.out.println("Login successful as " + loggedInSuperAdmin.getRole() + ".");
            Utility.transition("\nAccessing super admin dashboard");
            GlobalStore.setCurrentUser(loggedInSuperAdmin);
            loggedInSuperAdmin.displayMenu();
        } else {
            System.out.println("Invalid credentials.");
            Utility.pause();
            Utility.transition("\nReturning to main menu");
        }
    }

    // Handles application exit
    private static void handleExit() {
        Utility.exit();
        Utility.clearScreen();
        System.out.println("Thank you for using the Facility Management System. Goodbye!");
    }

    
}
