package org.tushar.prm.frontend.screens.admin.user;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.UserClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.user.UserResponse;

import java.util.List;

public class ViewAllUsersScreen implements ScreenState {

    private static final String ROW_FORMAT = "%-6s %-15s %-25s %-20s %-10s";
    private static final String SEPARATOR = "─────────────────────────────────────────────────────────────────────────────────";

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("ALL USERS");

        final UserClient client = context.getApiFactory().getUserClient();
        final List<UserResponse> users;

        try {
            users = client.getAllUsers();
        } catch (ApiException e) {
            display.printError("Failed to load users: " + e.getMessage());
            pause();
            context.setState(new ManageUsersMenu());
            return;
        }

        displayTable(users, display);
        display.printLine("");
        display.printLine("  [R] Reactivate User    [B] Back");
        display.printLine("");

        final String input = display.prompt("Enter option: ", context.getScanner());
        if ("R".equalsIgnoreCase(input.trim())) {
            final String idInput = display.prompt("Enter User ID to reactivate: ", context.getScanner());
            try {
                int userId = Integer.parseInt(idInput.trim());
                context.getApiFactory().getUserClient().activateUser(userId);
                display.printSuccess("User ID " + userId + " has been reactivated successfully.");
            } catch (NumberFormatException e) {
                display.printError("Invalid User ID.");
            } catch (ApiException e) {
                display.printError("Failed to reactivate user: " + e.getMessage());
            }
            pause();
            context.setState(new ViewAllUsersScreen());
        } else {
            context.setState(new ManageUsersMenu());
        }
    }

    private void displayTable(List<UserResponse> users, DisplayHandler display) {
        display.printLine(String.format(ROW_FORMAT, "ID", "Username", "Full Name", "Roles", "Status"));
        display.printLine(SEPARATOR);

        for (UserResponse user : users) {
            String roleStr = user.getRoles() != null ? String.join(", ", user.getRoles()) : "N/A";
            String status = Boolean.TRUE.equals(user.getIsActive()) ? "Active" : "Inactive";
            
            display.printLine(String.format(ROW_FORMAT,
                    user.getId(),
                    truncate(user.getUsername(), 15),
                    truncate(user.getFullName(), 25),
                    truncate(roleStr, 20),
                    status
            ));
        }
        display.printLine(SEPARATOR);
        display.printLine("Total Users: " + users.size());
    }

    private String truncate(String value, int maxLen) {
        if (value == null) return "";
        return value.length() <= maxLen ? value : value.substring(0, maxLen - 1) + "…";
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
