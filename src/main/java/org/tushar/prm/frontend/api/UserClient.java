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

    public java.util.List<org.tushar.prm.frontend.dto.user.UserResponse> getAllUsers() throws ApiException {
        return getList("/users", org.tushar.prm.frontend.dto.user.UserResponse.class);
    }

    public void updateUserPassword(int userId, UpdatePasswordRequest request) throws ApiException {
        put("/users/" + userId + "/password", request, Void.class);
    }

    /**
     * Deactivates a user account, blocking login access and ending all active allocations.
     *
     * @param userId the user ID to deactivate
     * @throws ApiException on HTTP or network error
     */
    public void deactivateUser(int userId) throws ApiException {
        post("/users/" + userId + "/actions/deactivate", "{}", Void.class);
    }

    /**
     * Reactivates a previously deactivated user account.
     *
     * @param userId the user ID to reactivate
     * @throws ApiException on HTTP or network error
     */
    public void activateUser(int userId) throws ApiException {
        post("/users/" + userId + "/actions/activate", "{}", Void.class);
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
