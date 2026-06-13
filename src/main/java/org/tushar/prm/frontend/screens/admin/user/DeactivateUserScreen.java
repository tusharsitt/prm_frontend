package org.tushar.prm.frontend.screens.admin.user;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.UserClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;

public class DeactivateUserScreen implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("DEACTIVATE USER");

        display.printLine("  You can find User IDs from the View All Users screen.");
        display.printLine("");

        final String idInput = display.prompt("Enter User ID to deactivate (or B to go back): ", context.getScanner());
        if ("B".equalsIgnoreCase(idInput.trim())) {
            context.setState(new ManageUsersMenu());
            return;
        }

        final int userId;
        try {
            userId = Integer.parseInt(idInput.trim());
        } catch (NumberFormatException e) {
            display.printError("Invalid User ID. Must be a number.");
            pause();
            context.setState(new DeactivateUserScreen());
            return;
        }

        display.printLine("");
        display.printLine("  ⚠  You are about to deactivate User ID: " + userId);
        display.printLine("     This will block login access and end all active allocations.");
        display.printLine("     All records (timesheets, allocations) are preserved.");
        display.printLine("     The account can be reactivated from View All Users.");
        display.printLine("");

        final String confirm = display.prompt("  Confirm? [Y] Yes    [B] Back: ", context.getScanner());
        if (!"Y".equalsIgnoreCase(confirm.trim())) {
            context.setState(new ManageUsersMenu());
            return;
        }

        final UserClient userClient = context.getApiFactory().getUserClient();
        try {
            userClient.deactivateUser(userId);
            display.printSuccess("User ID " + userId + " has been deactivated successfully.");
        } catch (ApiException e) {
            display.printError("Failed to deactivate user: " + e.getMessage());
        }

        display.prompt("Press Enter to continue...", context.getScanner());
        context.setState(new ManageUsersMenu());
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
