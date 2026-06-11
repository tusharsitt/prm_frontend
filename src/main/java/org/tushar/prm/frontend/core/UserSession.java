package org.tushar.prm.frontend.core;

/**
 * Holds the current authenticated user's session data.
 *
 * <p>Populated by {@code AuthClient} after a successful login.
 * Cleared on logout. Shared via {@link ApplicationContext} with every screen.
 *
 * <p>The {@code forcePasswordChange} flag is {@code true} when the server returns
 * a restricted token (login response has no {@code refreshToken}).
 */
public class UserSession {

    private String accessToken;
    private String refreshToken;
    private Integer userId;
    private String fullName;
    private String role;
    private boolean forcePasswordChange;

    /**
     * Returns {@code true} if an access token is present (user is logged in).
     */
    public boolean isAuthenticated() {
        return accessToken != null;
    }

    /**
     * Resets all session fields. Call on logout.
     */
    public void clear() {
        this.accessToken = null;
        this.refreshToken = null;
        this.userId = null;
        this.fullName = null;
        this.role = null;
        this.forcePasswordChange = false;
    }

    // -------------------------------------------------------------------------
    // Getters and Setters
    // -------------------------------------------------------------------------

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public boolean isForcePasswordChange() {
        return forcePasswordChange;
    }

    public void setForcePasswordChange(boolean forcePasswordChange) {
        this.forcePasswordChange = forcePasswordChange;
    }
}
