package org.tushar.prm.frontend.dto.auth;

/**
 * Response from {@code POST /v1/api/auth/login} and {@code PUT /v1/api/users/me/password}.
 *
 * <p>When {@code refreshToken} is {@code null}, the server issued a restricted token
 * that only permits a password change — the user must change their password before
 * accessing any other feature.
 */
public class AuthResponse {

    private String accessToken;
    private String refreshToken;
    private Integer userId;
    private String fullName;
    private String role;

    /** Required by Jackson for deserialization. */
    public AuthResponse() {}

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
}
