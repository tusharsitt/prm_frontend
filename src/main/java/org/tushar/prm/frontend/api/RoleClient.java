package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.user.RoleResponse;

import java.util.List;

public class RoleClient extends BaseApiClient {

    public RoleClient(UserSession userSession) {
        super(userSession);
    }

    public List<RoleResponse> getAllRoles() throws ApiException {
        return getList("/roles", RoleResponse.class);
    }
}
