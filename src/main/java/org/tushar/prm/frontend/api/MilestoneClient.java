package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.project.MilestoneResponse;
import org.tushar.prm.frontend.dto.project.UpdateMilestoneRequest;

/**
 * HTTP client for the {@code /v1/api/milestones} resource.
 */
public class MilestoneClient extends BaseApiClient {

    public MilestoneClient(UserSession userSession) {
        super(userSession);
    }

    public MilestoneResponse updateMilestone(int id, UpdateMilestoneRequest request) throws ApiException {
        return put("/milestones/" + id, request, MilestoneResponse.class);
    }
}
