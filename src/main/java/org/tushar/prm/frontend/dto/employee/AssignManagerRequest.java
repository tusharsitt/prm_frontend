package org.tushar.prm.frontend.dto.employee;


public class AssignManagerRequest {

    private final Integer managerId;

    public AssignManagerRequest(Integer managerId) {
        this.managerId = managerId;
    }

    public Integer getManagerId() {
        return managerId;
    }
}
