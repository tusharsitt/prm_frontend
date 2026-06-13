package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.employee.EmployeeResponse;
import org.tushar.prm.frontend.dto.project.ProjectResponse;

import java.util.List;

public class ManagerClient extends BaseApiClient {

    public ManagerClient(UserSession userSession) {
        super(userSession);
    }

    public List<EmployeeResponse> getMyEmployees() throws ApiException {
        return getList("/managers/me/employees", EmployeeResponse.class);
    }

    public List<ProjectResponse> getMyProjects() throws ApiException {
        return getList("/managers/me/projects", ProjectResponse.class);
    }
}
