package auth.factory;

import auth.repository.FileUserRepository;
import auth.repository.UserRepository;
import common.factory.RepositoryCreator;

public class AdministrationRepositoryCreator extends RepositoryCreator<UserRepository> {
    @Override
    public UserRepository createRepository() {
        return new FileUserRepository("data/users.txt");
    }
}
