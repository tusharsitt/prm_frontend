package org.tushar.prm.frontend.dto.auth;

/**
 * Request payload for {@code POST /v1/api/auth/login}.
 */
public class LoginRequest {

    private final String username;
    private final String password;

    public LoginRequest(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
