package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;

/**
 * Lazily creates and caches all API client instances.
 *
 * <p>A single factory is held by {@link org.tushar.prm.frontend.core.ApplicationContext}
 * and accessed from screens via {@code context.getApiFactory()}.
 *
 * <p>Each client is instantiated once and reused. New clients are added here
 * as new screens are implemented. See {@code SKILL.md} for the convention.
 */
public class ApiClientFactory {

    private final UserSession userSession;

    private AuthClient authClient;
    private UserClient userClient;

    public ApiClientFactory(UserSession userSession) {
        this.userSession = userSession;
    }

    /** Returns the {@link AuthClient} (login). */
    public AuthClient getAuthClient() {
        if (authClient == null) {
            authClient = new AuthClient(userSession);
        }
        return authClient;
    }

    /** Returns the {@link UserClient} (password change, user activation). */
    public UserClient getUserClient() {
        if (userClient == null) {
            userClient = new UserClient(userSession);
        }
        return userClient;
    }
}
