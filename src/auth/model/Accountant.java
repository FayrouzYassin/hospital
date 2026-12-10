package auth.model;

public class Accountant extends SystemUser {
    @Override
    public UserRole getRole() {
        return UserRole.ACCOUNTANT;
    }

    @Override
    public boolean hasPermission(String permission) {
        // TODO (Member 3): Define accountant permissions (e.g. billing)
        return false;
    }
}
