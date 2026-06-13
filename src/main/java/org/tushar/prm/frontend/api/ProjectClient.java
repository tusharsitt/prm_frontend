package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.project.CreateMilestoneRequest;
import org.tushar.prm.frontend.dto.project.CreateProjectRequest;
import org.tushar.prm.frontend.dto.project.MilestoneResponse;
import org.tushar.prm.frontend.dto.project.ProjectResponse;
import org.tushar.prm.frontend.dto.project.UpdateProjectRequest;

import java.util.List;

/**
 * HTTP client for the {@code /v1/api/projects} resource.
 */
public class ProjectClient extends BaseApiClient {

    public ProjectClient(UserSession userSession) {
        super(userSession);
    }

    public ProjectResponse createProject(CreateProjectRequest request) throws ApiException {
        return post("/projects", request, ProjectResponse.class);
    }

    public List<ProjectResponse> getAllProjects() throws ApiException {
        return getList("/projects", ProjectResponse.class);
    }

    public ProjectResponse updateProject(int id, UpdateProjectRequest request) throws ApiException {
        return put("/projects/" + id, request, ProjectResponse.class);
    }

    public List<MilestoneResponse> getMilestonesForProject(int projectId) throws ApiException {
        return getList("/projects/" + projectId + "/milestones", MilestoneResponse.class);
    }

    public MilestoneResponse addMilestone(int projectId, CreateMilestoneRequest request) throws ApiException {
        return post("/projects/" + projectId + "/milestones", request, MilestoneResponse.class);
    }

    public ProjectResponse getProjectById(int id) throws ApiException {
        return get("/projects/" + id, ProjectResponse.class);
    }

    public List<org.tushar.prm.frontend.dto.timesheet.AllocationResponse> getAllocationsForProject(int projectId) throws ApiException {
        return getList("/projects/" + projectId + "/allocations", org.tushar.prm.frontend.dto.timesheet.AllocationResponse.class);
    }
}
