package auth.model;

public abstract class SystemUser {
    private int userId;
    private String username;
    private String passwordSalt;
    private String passwordHash;

    public abstract UserRole getRole();
    public abstract boolean hasPermission(String permission);

    // TODO (Member 3): Add constructors, getters, and setters
}
