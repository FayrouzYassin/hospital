package auth.service;

import auth.model.SystemUser;
import auth.repository.UserRepository;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public SystemUser createUser(SystemUser user) {
        // TODO (Member 3)
        return user;
    }

    public void updateUser(SystemUser user) {
        // TODO (Member 3)
    }

    public void deactivateUser(int userId) {
        // TODO (Member 3)
    }
}
