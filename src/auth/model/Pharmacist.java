package auth.model;

public class Pharmacist extends SystemUser {
    @Override
    public UserRole getRole() {
        return UserRole.PHARMACIST;
    }

    @Override
    public boolean hasPermission(String permission) {
        // TODO (Member 3): Define pharmacist permissions
        return false;
    }
}
