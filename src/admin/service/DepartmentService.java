package admin.service;

import admin.model.Department;
import admin.repository.DepartmentRepository;
import java.util.List;

public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public void addDepartment(Department department) {
        // TODO (Member 3)
    }

    public void updateDepartment(Department department) {
        // TODO (Member 3)
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }
}
