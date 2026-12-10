package auth.repository;

import auth.model.SystemUser;
import java.util.List;

public interface UserRepository {
    void save(SystemUser user);
    SystemUser findByUsername(String username);
    SystemUser findById(int id);
    List<SystemUser> findAll();
    void update(SystemUser user);
}
