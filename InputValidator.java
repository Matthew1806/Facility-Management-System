import java.util.List;

// ====================================================================
// DESIGN PRINCIPLE: SINGLE RESPONSIBILITY PRINCIPLE (SRP)
// DESIGN PRINCIPLE: DON'T REPEAT YOURSELF (DRY)
// ====================================================================
// InputValidator has ONE responsibility: validate and sanitize user input.
// Centralizing validation logic here eliminates duplicate validation code
// across the application and ensures consistent input handling.
// ====================================================================
public class InputValidator {
    
    // === VALIDATION LOGIC: Reusable validation methods ===
    // These methods are used across all service classes
    
    // FUNCTIONALITY: Validates and returns non-empty string input
    // Gets a valid string input (non-empty, no whitespace-only)
    // USED IN: UserService, AdminMenuService, ReservationService, FacilityService for username, password, room names, etc.
    // HOW IT WORKS:
    //   1. Gets input from user via Utility.getString()
    //   2. Checks if input is empty after trimming whitespace
    //   3. If empty, shows error and loops back
    //   4. Returns valid non-empty string
    public static String getValidatedString(String prompt) {
        String input;  // Variable to store user input
        do {
            input = Utility.getString(prompt);  // Get input from console
            if (input.trim().isEmpty()) {  // Check if empty after removing spaces
                System.out.println("Input cannot be empty. Please try again.");
            }
        } while (input.trim().isEmpty());  // Keep looping until valid input
        return input;  // Return the validated string
    }

    // FUNCTIONALITY: Validates numeric choice and converts to 0-based index
    // Gets a valid choice (1 to max) and returns 0-based index
    // USED IN: Building/room selection, menu navigation
    // HOW IT WORKS:
    //   1. Gets input and parses as integer
    //   2. Converts from user-friendly 1-based to 0-based index
    //   3. Validates range (must be within 0 to maxChoice-1)
    //   4. Returns valid index or loops back on error
    public static int getValidatedChoice(String prompt, int maxChoice) {
        while (true) {
            String input = Utility.getString(prompt);
            try {
                int choice = Integer.parseInt(input);
                choice = choice - 1;  // Convert to 0-based index
                if (choice < 0 || choice >= maxChoice) {
                    System.out.println("Invalid choice. Please enter a number between 1 and " + maxChoice + ".");
                    continue;
                }
                return choice;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // FUNCTIONALITY: Maps user selection from filtered list to global reservation index
    // Finds global index for a reservation from a visible list
    // USED IN: Update/delete reservation operations where list may be filtered
    // HOW IT WORKS:
    //   1. Gets user input (0 to cancel, 1+ to select)
    //   2. If 0, returns -1 (cancel operation)
    //   3. Converts to 0-based index and validates against visible list
    //   4. Maps selected reservation to its global index in GlobalStore
    //   5. Returns global index for actual update/delete, or -1 if not found
    // Returns -1 if user enters 0 (cancel) or if reservation not found
    public static int getValidatedIndexForList(String prompt, List<Reservation> visibleList) {
        while (true) {
            String input = Utility.getString(prompt);
            try {
                int choice = Integer.parseInt(input);
                if (choice == 0) {
                    return -1;  // User wants to cancel
                }
                int index = choice - 1;  // Convert to 0-based index
                if (index < 0 || index >= visibleList.size()) {
                    System.out.println("Invalid reservation number. Please enter 0 (cancel) or a valid number.");
                    continue;
                }
                Reservation selectedReservation = visibleList.get(index);
                // Map to global index in GlobalStore.getReservations()
                int globalIndex = GlobalStore.getReservations().indexOf(selectedReservation);
                if (globalIndex < 0) {
                    System.out.println("Selected reservation not found in global list.");
                    return -1;
                }
                return globalIndex;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }


    // FUNCTIONALITY: Validates index with cancel option (0 to cancel)
    // Gets a valid index with cancel option (0 to cancel)
    // USED IN: Update/delete operations for admins and users
    // HOW IT WORKS:
    //   1. Gets user input and parses as integer
    //   2. If 0, returns -1 (user wants to cancel)
    //   3. Converts from 1-based to 0-based index
    //   4. Validates range (must be within 0 to maxChoice-1)
    //   5. Returns valid index or -1 for cancel
    // Returns -1 if user enters 0 to cancel
    public static int getValidatedIndex(String prompt, int maxChoice) {
        while (true) {
            String input = Utility.getString(prompt);
            try {
                int choice = Integer.parseInt(input);
                if (choice == 0) {
                    return -1;  // User wants to cancel
                }
                choice = choice - 1;  // Convert to 0-based index
                if (choice < 0 || choice >= maxChoice) {
                    System.out.println("Invalid choice. Please enter a number between 1 and " + maxChoice + " (0 to cancel).");
                    continue;
                }
                return choice;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // === ADDITIONAL VALIDATORS (moved from Utility) ===
    
    // FUNCTIONALITY: Validates and returns integer input
    // Prompts for an integer, validates input, handles errors
    // USED IN: Menu systems and numeric input scenarios
    // HOW IT WORKS:
    //   1. Displays prompt and waits for input
    //   2. Checks if input is valid integer using scanner.hasNextInt()
    //   3. If invalid, shows error and re-prompts
    //   4. Clears newline character to prevent input buffer issues
    //   5. Returns valid integer
    public static int getInt(String prompt) {
        System.out.print(prompt);
        while (!Utility.scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.\n");
            Utility.pause();
            System.out.print(prompt);
            Utility.scanner.next();
        }
        int value = Utility.scanner.nextInt();
        Utility.scanner.nextLine(); // Clear newline.
        return value;
    }

    // FUNCTIONALITY: Validates menu choice within specified range
    // Prompts for a menu choice within range
    // USED IN: All menu systems to ensure valid option selection
    // HOW IT WORKS:
    //   1. Calls getInt() to get validated integer
    //   2. Checks if choice is within min and max range
    //   3. If out of range, shows error and loops back
    //   4. Returns valid choice within range
    public static int getMenuChoice(String prompt, int min, int max) {
        int choice;
        do {
            choice = getInt(prompt);
            if (choice < min || choice > max) {
                System.out.println("Invalid choice. Please choose between " + min + " and " + max + ".\n");
            }
            Utility.pause();
        } while (choice < min || choice > max);
        return choice;
    }

    // === INPUT UTILITIES FOR LOGIN ===
    
    // FUNCTIONALITY: Validates integer input with login-specific error handling
    // Prompts for an integer, validates input in login screen
    // USED IN: Login menu navigation
    // HOW IT WORKS:
    //   1. Displays prompt and waits for input
    //   2. Validates if input is integer
    //   3. If invalid, shows error, clears screen, and redisplays login
    //   4. Returns valid integer
    public static int getIntForLogin(String prompt) {
        System.out.print(prompt);
        while (!Utility.scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number.\n");
            Utility.pause();
            Utility.pause();
            Utility.clearScreen();
            FMSLogin.loginFeature();
            System.out.print(prompt);
            Utility.scanner.next();
        }
        int value = Utility.scanner.nextInt();
        Utility.scanner.nextLine(); // Clear newline.
        return value;
    }

    // FUNCTIONALITY: Validates menu choice for login screen with range validation
    // Prompts for a menu choice within range in login
    // USED IN: Login menu option selection
    // HOW IT WORKS:
    //   1. Calls getIntForLogin() to get validated integer
    //   2. Shows loading animation
    //   3. Validates if choice is within min and max range
    //   4. If out of range, shows error and redisplays login screen
    //   5. Returns valid choice
    public static int getMenuChoiceForLogin(String prompt, int min, int max) {
        int choice;
        do {
            choice = getIntForLogin(prompt);
            Utility.loadingAnimation();
            Utility.pause();
            if (choice < min || choice > max) {
                System.out.println("Invalid choice. Please choose between " + min + " and " + max + ".\n");
                Utility.pause();
                Utility.pause();
                Utility.pause();
            }
            Utility.clearScreen();
            FMSLogin.loginFeature();
        } while (choice < min || choice > max);
        return choice;
    }
}

