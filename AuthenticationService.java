// ====================================================================
// DESIGN PRINCIPLE: SINGLE RESPONSIBILITY PRINCIPLE (SRP)
// OOP PRINCIPLE: SEPARATION OF CONCERNS
// ====================================================================
// AuthenticationService has ONE responsibility: authenticate users.
// It doesn't handle UI, data storage, or business logic - just authentication.
// This makes the code easier to test, maintain, and modify.
// ====================================================================
public class AuthenticationService {
    
    // === AUTHENTICATION LOGIC: Separated by user type ===
    // Each method follows the same pattern: search list, compare credentials
    // Returns user object if found, null if not found
    
    // Authenticates a regular user by username and password
    public static RegularUser authenticateUser(String username, String password) {
        for (RegularUser user : GlobalStore.getRegularUsers()) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;  // Authentication successful
            }
        }
        return null;  // Authentication failed
    }

    // Authenticates an admin by username and password
    public static Admin authenticateAdmin(String username, String password) {
        for (Admin admin : GlobalStore.getAdmins()) {
            if (admin.getUsername().equals(username) && admin.getPassword().equals(password)) {
                return admin;
            }
        }
        return null;
    }

    // Authenticates a super admin by username and password
    public static SuperAdmin authenticateSuperAdmin(String username, String password) {
        for (SuperAdmin superAdmin : GlobalStore.getSuperAdmins()) {
            if (superAdmin.getUsername().equals(username) && superAdmin.getPassword().equals(password)) {
                return superAdmin;
            }
        }
        return null;
    }
}
