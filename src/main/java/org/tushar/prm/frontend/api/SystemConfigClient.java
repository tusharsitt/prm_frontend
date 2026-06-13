package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.system.SystemConfigResponse;
import org.tushar.prm.frontend.dto.system.UpdateSystemConfigRequest;

import java.util.List;

public class SystemConfigClient extends BaseApiClient {

    public SystemConfigClient(UserSession userSession) {
        super(userSession);
    }

    public List<SystemConfigResponse> getAllConfigs() throws ApiException {
        return getList("/system-configs", SystemConfigResponse.class);
    }

    public SystemConfigResponse updateConfig(String key, UpdateSystemConfigRequest request) throws ApiException {
        return put("/system-configs/" + key, request, SystemConfigResponse.class);
    }
}
