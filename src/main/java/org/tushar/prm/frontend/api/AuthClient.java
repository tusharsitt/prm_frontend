package org.tushar.prm.frontend.api;

import org.tushar.prm.frontend.core.UserSession;
import org.tushar.prm.frontend.dto.auth.AuthResponse;
import org.tushar.prm.frontend.dto.auth.LoginRequest;
import org.tushar.prm.frontend.dto.auth.RegisterRequest;
import org.tushar.prm.frontend.dto.auth.RegisterResponse;

/**
 * Handles authentication-related API calls.
 *
 * <p>After a successful login, populates the {@link UserSession} with the
 * token, user info, and role. Sets {@code forcePasswordChange = true} when
 * the server returns a restricted token (identified by a {@code null} refresh token).
 */
public class AuthClient extends BaseApiClient {

    public AuthClient(UserSession userSession) {
        super(userSession);
    }

    /**
     * Authenticates the user and populates the session on success.
     *
     * @param request the login credentials
     * @throws ApiException if the credentials are invalid or the server is unreachable
     */
    public void login(LoginRequest request) throws ApiException {
        final AuthResponse response = postPublic("/auth/login", request, AuthResponse.class);
        populateSession(response);
    }

    public RegisterResponse register(RegisterRequest request) throws ApiException {
        return post("/auth/register", request, RegisterResponse.class);
    }

    private void populateSession(AuthResponse response) {
        userSession.setAccessToken(response.getAccessToken());
        userSession.setRefreshToken(response.getRefreshToken());
        userSession.setUserId(response.getUserId());
        userSession.setFullName(response.getFullName());
        userSession.setRole(response.getRole());
        // Restricted token (force-password-change flow) has no refreshToken
        userSession.setForcePasswordChange(response.getRefreshToken() == null);
    }
}
