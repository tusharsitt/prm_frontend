package org.tushar.prm.frontend.dto.employee;

import org.tushar.prm.frontend.dto.employee.enums.Department;

public class EmployeeResponse {

    private Integer id;
    private String name;
    private Department department;
    private String status;
    private Integer managerId;
    private String managerName;

    

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getManagerId() { return managerId; }
    public void setManagerId(Integer managerId) { this.managerId = managerId; }

    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }
}
