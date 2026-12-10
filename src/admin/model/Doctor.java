package admin.model;

import auth.model.SystemUser;
import auth.model.UserRole;

public class Doctor extends SystemUser {
    private int departmentId;
    private String specialty;
    private double consultationFee;
    private String workingSchedule;
    private boolean activeStatus;

    @Override
    public UserRole getRole() {
        return UserRole.DOCTOR;
    }

    @Override
    public boolean hasPermission(String permission) {
        // TODO (Member 3): Define doctor permissions
        return false;
    }

    // TODO (Member 3): Add getters and setters
}
