package org.tushar.prm.frontend.dto.auth;

import org.tushar.prm.frontend.dto.employee.enums.Department;
import java.util.Set;

public class RegisterRequest {

    private final String fullName;
    private final String username;
    private final String password;
    private final String email;
    private final Set<String> roles;
    private final Department department;

    public RegisterRequest(String fullName, String username, String password, String email, Set<String> roles, Department department) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.email = email;
        this.roles = roles;
        this.department = department;
    }

    public String getFullName() { return fullName; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getEmail() { return email; }
    public Set<String> getRoles() { return roles; }
    public Department getDepartment() { return department; }
}
