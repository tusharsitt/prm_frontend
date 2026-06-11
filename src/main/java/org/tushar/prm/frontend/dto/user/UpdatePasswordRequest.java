package org.tushar.prm.frontend.dto.user;

/**
 * Request payload for {@code PUT /v1/api/users/me/password}.
 */
public class UpdatePasswordRequest {

    private final String newPassword;

    public UpdatePasswordRequest(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }
}
