package admin.repository;

import admin.model.Department;
import java.util.ArrayList;
import java.util.List;

public class FileDepartmentRepository implements DepartmentRepository {
    private final String filePath;

    public FileDepartmentRepository(String filePath) {
        this.filePath = filePath;
    }

    @Override
    public void save(Department department) {
        // TODO (Member 3)
    }

    @Override
    public Department findById(int id) {
        // TODO (Member 3)
        return null;
    }

    @Override
    public List<Department> findAll() {
        // TODO (Member 3)
        return new ArrayList<>();
    }

    @Override
    public void update(Department department) {
        // TODO (Member 3)
    }
}
