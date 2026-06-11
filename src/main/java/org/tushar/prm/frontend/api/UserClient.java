package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.auth.AuthResponse;
import org.tushar.prm.frontend.dto.user.UpdatePasswordRequest;

/**
 * Handles user account management API calls.
 *
 * <p>After a successful password change, updates the session with the new
 * full token (which grants access to the role-appropriate menu).
 */
public class UserClient extends BaseApiClient {

    public UserClient(UserSession userSession) {
        super(userSession);
    }

    /**
     * Changes the currently logged-in user's password.
     * On success, replaces the restricted token in the session with a full token.
     *
     * @param request the new password payload
     * @throws ApiException if the request fails (e.g., weak password rejected by server)
     */
    public void changePassword(UpdatePasswordRequest request) throws ApiException {
        final AuthResponse response = put("/users/me/password", request, AuthResponse.class);
        updateSessionAfterPasswordChange(response);
    }

    private void updateSessionAfterPasswordChange(AuthResponse response) {
        userSession.setAccessToken(response.getAccessToken());
        userSession.setRefreshToken(response.getRefreshToken());
        if (response.getFullName() != null) {
            userSession.setFullName(response.getFullName());
        }
        if (response.getRole() != null) {
            userSession.setRole(response.getRole());
        }
        userSession.setForcePasswordChange(false);
    }
}
