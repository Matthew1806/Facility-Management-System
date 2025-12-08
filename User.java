// ====================================================================
// OOP PRINCIPLE: ABSTRACTION - Abstract base class defining user contract
// OOP PRINCIPLE: ENCAPSULATION - Private fields with controlled access
// ====================================================================
// This abstract class serves as the foundation for all user types in the system.
// It demonstrates ABSTRACTION by defining what a user IS (fields) and what a user
// MUST DO (displayMenu), while hiding HOW they do it (implementation in subclasses).
// ====================================================================
public abstract class User {
    // === ENCAPSULATION: Private fields protect data integrity ===
    // final keyword ensures these cannot be changed after object creation
    private final String username;  // Unique identifier for the user
    private final String password;  // Authentication credential
    private final String role;      // Defines user type (Regular User, Admin, Super Admin)

    // === CONSTRUCTOR ===
    // Called by subclasses using super() to initialize common user properties
    // This promotes code reuse and ensures all users have these essential fields
    public User(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    // === ENCAPSULATION: Public getters provide controlled read-only access ===
    // No setters means these fields are immutable after creation (data protection)
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    // === ABSTRACTION: Abstract method enforces contract ===
    // Every subclass MUST implement displayMenu(), but HOW they implement it
    // is up to them. This is polymorphism in action.
    public abstract void displayMenu();
}
