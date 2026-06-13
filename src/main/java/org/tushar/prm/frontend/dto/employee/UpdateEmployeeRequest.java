package org.tushar.prm.frontend.dto.employee;


public class UpdateEmployeeRequest {

    private final String department;


    public UpdateEmployeeRequest(String department) {
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }
}
