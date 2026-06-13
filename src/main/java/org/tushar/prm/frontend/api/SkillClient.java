package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.skill.SkillResponse;

import java.util.List;

/**
 * HTTP client for the {@code /v1/api/skills} resource.
 *
 * <p>Provides access to the global skills catalogue used by the Admin
 * to pick skills when managing employee skill assignments.
 */
public class SkillClient extends BaseApiClient {

    public SkillClient(UserSession userSession) {
        super(userSession);
    }

    /**
     * Fetches all skills defined in the system.
     *
     * @return list of all skills (id, name, category)
     * @throws ApiException on HTTP or network error
     */
    public List<SkillResponse> getAllSkills() throws ApiException {
        return getList("/skills", SkillResponse.class);
    }
}
