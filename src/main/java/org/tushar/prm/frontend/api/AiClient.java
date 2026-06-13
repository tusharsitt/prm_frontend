package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.ai.RiskSummaryResponse;
import org.tushar.prm.frontend.dto.ai.SkillMatchRequest;
import org.tushar.prm.frontend.dto.ai.SkillMatchResponse;

public class AiClient extends BaseApiClient {

    public AiClient(UserSession userSession) {
        super(userSession);
    }

    public SkillMatchResponse skillMatch(SkillMatchRequest request) throws ApiException {
        return post("/ai/skill-match", request, SkillMatchResponse.class);
    }

    public RiskSummaryResponse getRiskSummary(int projectId) throws ApiException {
        return get("/ai/risk-summary/" + projectId, RiskSummaryResponse.class);
    }
}
