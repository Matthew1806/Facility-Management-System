import java.util.Scanner;

// ====================================================================
// DESIGN PRINCIPLE: DON'T REPEAT YOURSELF (DRY)
// OOP PRINCIPLE: CODE REUSABILITY through static utility methods
// ====================================================================
// Utility class provides commonly used functions as static methods.
// Instead of copying the same code (animations, input validation, etc.)
// across multiple files, we write it ONCE here and reuse everywhere.
// This demonstrates:
// - Code reusability (write once, use many times)
// - Maintainability (fix bugs in one place)
// - Consistency (same behavior everywhere)
// ====================================================================
public class Utility {
    // === SHARED RESOURCE: Single Scanner for all input ===
    // Static = one instance shared across entire application
    // Prevents multiple Scanner objects which can cause resource leaks
    public static final Scanner scanner = new Scanner(System.in);

    // === UI UTILITIES: Reusable visual effects ===
    // These methods are used across the entire application for consistent UX
    
    // === CLEAR SCREEN ===
    // Clears terminal screen (works on Windows and Unix-like systems)
    // Reusable: called before every menu display
    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows"))
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            else
                System.out.print("\033[H\033[2J");
            System.out.flush();
        } catch (Exception e) {
            System.out.println();
        }
    }

    // === LOADING ANIMATIONS ===
    // These provide visual feedback during operations
    // Reusable across all service classes (UserService, AdminService, etc.)
    
    // Shows a loading animation with dots - used after user actions
    public static void loadingAnimation() {
        System.out.print("Loading, please wait");
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(500); // Simulate real processing delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.print(".");
        }
        System.out.println();
    }

    // === PROCESSING LOADING ===
    public static void processingAnimation() {
        String[] frames = {"|", "/", "-", "\\"};
        System.out.print("Processing ");
        long end = System.currentTimeMillis() + 3000; // 3 seconds duration
        int i = 0;
        while (System.currentTimeMillis() < end) {
            System.out.print("\rProcessing " + frames[i++ % frames.length]);
            try {
                Thread.sleep(120);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.print("\rProcessing Complete...\n");
        // Pause for 1 second before returning to menu
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


    // === TYPEWRITER ANIMATION ===
    public static void typeWriterAnimation(String text, long delay) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }

    // === PROGRESS BAR ===
    public static void progressBar(String task, int totalBlocks, int delay) {
        System.out.println();
        System.out.print(task + " ");

        for (int i = 0; i <= totalBlocks; i++) {
            int percent = (i * 100) / totalBlocks;
            String bar = "█".repeat(i) + " ".repeat(totalBlocks - i);

            // "\r" moves the cursor to the start of the line (overwrites old text)
            System.out.print("\r[" + bar + "] " + percent + "%");

            try {
                Thread.sleep(100); // control speed
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("\r[" + "█".repeat(totalBlocks) + "] 100%");
        System.out.println(task + " complete!\n");
        Utility.pause();
    }

    // === TRANSITION EFFECT ===
    public static void transition(String message) {
        System.out.print("" + message);
        for (int i = 0; i < 3; i++) {
            System.out.print(".");
            try {
                Thread.sleep(400);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        Utility.pause();
        System.out.println();
    }

    // === PAUSE AND EXIT ===
    public static void pause() {
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void exit() {
        System.out.print("Exiting...");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // === ENTER TO BACK TO MENU ===
    public static void enterToBackToMenu() {
        System.out.println("\nPress Enter to return to menu...");
        scanner.nextLine();
    }

    // === DISPLAY HEADER ===
    // Displays a header with title for a screen
    public static void displayHeader(String title) {
        clearScreen();
        FMSLogin.FMSBannerTemplate();
        System.out.println("\n-------- " + title + " --------");
    }
    
    // === INPUT UTILITIES: Basic input methods ===
    // Note: All validation methods have been moved to InputValidator class
    
    // Prompts for a string.
    public static String getString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}
