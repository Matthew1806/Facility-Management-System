// Handles application startup and initialization.
// Single entry point for starting the entire FMS system.

public class ApplicationStartup {
    // === APPLICATION STARTUP ===
    // Initializes the system and starts the FMS application
    public static void start() {
        GlobalStore.initialize();
        FMSLogin.welcomeIntro();
        FMSLogin.run();
    }
}