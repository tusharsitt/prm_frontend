package org.tushar.prm.frontend.screens.auth;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.user.UpdatePasswordRequest;
import org.tushar.prm.frontend.screens.admin.AdminMenuScreen;
import org.tushar.prm.frontend.screens.employee.EmployeeMenuScreen;
import org.tushar.prm.frontend.screens.manager.ManagerMenuScreen;

/**
 * Forced Password Change Screen — shown on first login for Admin-created accounts.
 *
 * <p>This screen cannot be skipped. No {@code [B] Back} option is presented.
 * Access to all role menus is blocked until the password is successfully changed.
 *
 * <p>Client-side validation enforces the same strength rules as the server:
 * 8+ characters, at least one uppercase letter, at least one digit.
 *
 * <p>BRD reference: Section 4.2, Screen 1 — Forced Password Change Screen.
 */
public class ChangePasswordScreen implements ScreenState {

    private static final int MIN_PASSWORD_LENGTH = 8;
    private static final int PAUSE_MS            = 1500;

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();

        display.clearScreen();
        display.printHeader("CHANGE PASSWORD", "You must set a new password to continue.");
        display.printSeparator();
        display.printLine();

        final String newPassword     = display.promptPassword("New Password     : ", context.getScanner());
        final String confirmPassword = display.promptPassword("Confirm Password : ", context.getScanner());
        display.printLine();

        final String validationError = validate(newPassword, confirmPassword);
        if (validationError != null) {
            display.printError(validationError);
            pause();
            return; // re-renders on next loop iteration
        }

        try {
            context.getApiFactory().getUserClient().changePassword(new UpdatePasswordRequest(newPassword));
            display.printSuccess("Password updated. Welcome, " + context.getUserSession().getFullName() + "!");
            pause();
            navigateToRoleMenu(context);
        } catch (ApiException e) {
            display.printError("Failed to update password: " + e.getMessage());
            pause();
        }
    }

    // -------------------------------------------------------------------------
    // Private helpers
    // -------------------------------------------------------------------------

    /**
     * Validates the new password against strength requirements and confirms both entries match.
     *
     * @return {@code null} if the password is valid, or an error message string if not
     */
    private String validate(String newPassword, String confirmPassword) {
        if (!newPassword.equals(confirmPassword)) {
            return "Passwords do not match. Please try again.";
        }
        if (newPassword.length() < MIN_PASSWORD_LENGTH) {
            return "Password must be at least " + MIN_PASSWORD_LENGTH + " characters long.";
        }
        if (newPassword.chars().noneMatch(Character::isUpperCase)) {
            return "Password must contain at least one uppercase letter.";
        }
        if (newPassword.chars().noneMatch(Character::isDigit)) {
            return "Password must contain at least one number.";
        }
        return null;
    }

    private void navigateToRoleMenu(ApplicationContext context) {
        final String role = context.getUserSession().getRole();
        switch (role) {
            case "ADMIN"    -> context.setState(new AdminMenuScreen());
            case "MANAGER"  -> context.setState(new ManagerMenuScreen());
            case "EMPLOYEE" -> context.setState(new EmployeeMenuScreen());
            default         -> context.setState(null); // Unknown role: exit safely
        }
    }

    private void pause() {
        try {
            Thread.sleep(PAUSE_MS);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }
}
