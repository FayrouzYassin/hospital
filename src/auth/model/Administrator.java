package auth.model;

public class Administrator extends SystemUser {
    @Override
    public UserRole getRole() {
        return UserRole.ADMINISTRATOR;
    }

    @Override
    public boolean hasPermission(String permission) {
        return true; // Administrator has full system permissions
    }
}
