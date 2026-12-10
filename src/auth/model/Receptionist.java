package auth.model;

public class Receptionist extends SystemUser {
    @Override
    public UserRole getRole() {
        return UserRole.RECEPTIONIST;
    }

    @Override
    public boolean hasPermission(String permission) {
        // TODO (Member 3): Define receptionist permissions
        return false;
    }
}
