package auth.repository;

import auth.model.SystemUser;
import java.util.ArrayList;
import java.util.List;

public class FileUserRepository implements UserRepository {
    private final String credentialsFilePath;

    public FileUserRepository(String credentialsFilePath) {
        this.credentialsFilePath = credentialsFilePath;
    }

    @Override
    public void save(SystemUser user) {
        // TODO (Member 3): Persist username, salt, passwordHash, and role
    }

    @Override
    public SystemUser findByUsername(String username) {
        // TODO (Member 3)
        return null;
    }

    @Override
    public SystemUser findById(int id) {
        // TODO (Member 3)
        return null;
    }

    @Override
    public List<SystemUser> findAll() {
        // TODO (Member 3)
        return new ArrayList<>();
    }

    @Override
    public void update(SystemUser user) {
        // TODO (Member 3)
    }
}
