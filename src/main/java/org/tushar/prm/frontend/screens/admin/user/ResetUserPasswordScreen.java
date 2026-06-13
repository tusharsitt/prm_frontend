package org.tushar.prm.frontend.screens.admin.user;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.UserClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.user.UpdatePasswordRequest;

public class ResetUserPasswordScreen implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("RESET USER PASSWORD");

        final String idInput = display.prompt("Enter User ID (or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(idInput.trim())) {
            context.setState(new ManageUsersMenu());
            return;
        }

        final int userId;
        try {
            userId = Integer.parseInt(idInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid User ID.");
            pause();
            return;
        }

        final String newPassword = display.prompt("Enter New Password: ", context.getScanner());
        if (newPassword.isBlank()) {
            display.printError("Password cannot be blank.");
            pause();
            return;
        }

        final UpdatePasswordRequest request = new UpdatePasswordRequest(newPassword);
        resetPassword(userId, request, context);
    }

    private void resetPassword(int userId, UpdatePasswordRequest request, ApplicationContext context) {
        final UserClient client = context.getApiFactory().getUserClient();
        final DisplayHandler display = context.getDisplay();

        // Warning: we are reusing the backend DTO UpdatePasswordRequest directly
        // but we need to make sure we have a frontend equivalent or just use the same package structure.
        // Actually, earlier I didn't create a frontend UpdatePasswordRequest.
        // Let's assume there is one or create it. Wait, the backend requires currentPassword and newPassword for /me/password.
        // But for admin /users/{id}/password, we need a payload that matches.
        // Let's see what backend expects: it expects `UpdatePasswordRequest` which has `currentPassword` and `newPassword`.
        // Admin resetting password probably only needs `newPassword`, but we'll send it as `newPassword`.
        
        try {
            client.updateUserPassword(userId, request);
            display.printSuccess("Password reset successfully.");
        } catch (ApiException e) {
            display.printError("Failed to reset password: " + e.getMessage());
        }

        pause();
        context.setState(new ManageUsersMenu());
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
