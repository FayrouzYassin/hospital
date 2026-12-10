package auth.security;

public class PasswordHasher {
    private final String algorithm = "PBKDF2";
    private final int iterations = 65536;
    private final int saltLength = 16;

    public String hashPassword(String plainPassword, String salt) {
        // TODO (Member 3): Implement PBKDF2WithHmacSHA256 hashing
        return "";
    }

    public boolean verifyPassword(String plainPassword, String salt, String expectedHash) {
        // TODO (Member 3): Verify PBKDF2 hash
        return false;
    }
}
