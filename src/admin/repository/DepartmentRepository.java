package admin.repository;

import admin.model.Department;
import java.util.List;

public interface DepartmentRepository {
    void save(Department department);
    Department findById(int id);
    List<Department> findAll();
    void update(Department department);
}
