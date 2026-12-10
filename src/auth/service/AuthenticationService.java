package auth.service;

import auth.model.SystemUser;
import auth.repository.UserRepository;
import auth.security.PasswordHasher;

public class AuthenticationService {
    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private SystemUser currentUser;

    public AuthenticationService(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    public SystemUser login(String username, String password) {
        // TODO (Member 3): Validate credentials using PasswordHasher
        return null;
    }

    public void logout() {
        this.currentUser = null;
    }

    public boolean authenticate(String username, String password) {
        return login(username, password) != null;
    }

    public SystemUser getCurrentUser() {
        return currentUser;
    }
}
