package org.tushar.prm.frontend.screens.admin.user;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.AuthClient;
import org.tushar.prm.frontend.api.RoleClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.auth.RegisterRequest;
import org.tushar.prm.frontend.dto.employee.enums.Department;
import org.tushar.prm.frontend.dto.user.RoleResponse;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CreateUserScreen implements ScreenState {

    private static final Department[] DEPARTMENTS = Department.values();

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("CREATE USER ACCOUNT");

        final String fullName = display.prompt("Full Name (or B to go back): ", context.getScanner());
        if (fullName.isBlank() || "B".equalsIgnoreCase(fullName.trim())) {
            context.setState(new ManageUsersMenu());
            return;
        }

        final String username = display.prompt("Username: ", context.getScanner());
        final String email = display.prompt("Email: ", context.getScanner());
        final String password = display.prompt("Password: ", context.getScanner());

        final Department dept = promptDepartment(context);
        if (dept == null) return;

        final Set<String> roles = promptRoles(context);
        if (roles == null || roles.isEmpty()) {
            display.printError("At least one role must be selected.");
            pause();
            return;
        }

        final RegisterRequest request = new RegisterRequest(
                fullName.trim(), username.trim(), password.trim(), email.trim(), roles, dept);

        createUser(request, context);
    }

    private Department promptDepartment(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.printLine("");
        display.printLine("  Select Department:");
        for (int i = 0; i < DEPARTMENTS.length; i++) {
            display.printLine(String.format("  %d. %s", i + 1, DEPARTMENTS[i].name()));
        }

        final String input = display.prompt("Choice: ", context.getScanner());
        try {
            int index = Integer.parseInt(input.trim()) - 1;
            if (index >= 0 && index < DEPARTMENTS.length) {
                return DEPARTMENTS[index];
            }
        } catch (NumberFormatException ignored) {}

        display.printError("Invalid department choice.");
        pause();
        return null;
    }

    private Set<String> promptRoles(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        final RoleClient roleClient = context.getApiFactory().getRoleClient();

        final List<RoleResponse> roles;
        try {
            roles = roleClient.getAllRoles();
        } catch (ApiException e) {
            display.printError("Failed to fetch roles: " + e.getMessage());
            return null;
        }

        display.printLine("");
        display.printLine("  Select Role(s) (comma-separated if multiple):");
        for (int i = 0; i < roles.size(); i++) {
            display.printLine(String.format("  %d. %s", i + 1, roles.get(i).getName()));
        }

        final String input = display.prompt("Choice(s): ", context.getScanner());
        final String[] parts = input.split(",");
        final Set<String> selectedRoles = new HashSet<>();

        for (String part : parts) {
            try {
                int index = Integer.parseInt(part.trim()) - 1;
                if (index >= 0 && index < roles.size()) {
                    selectedRoles.add(roles.get(index).getName());
                }
            } catch (NumberFormatException ignored) {}
        }

        return selectedRoles;
    }

    private void createUser(RegisterRequest request, ApplicationContext context) {
        final AuthClient client = context.getApiFactory().getAuthClient();
        final DisplayHandler display = context.getDisplay();

        try {
            client.register(request);
            display.printSuccess("User created successfully.");
            display.prompt("Press Enter to continue...", context.getScanner());
            context.setState(new ManageUsersMenu());
        } catch (ApiException e) {
            display.printError("Failed to create user: " + e.getMessage());
            pause();
        }
    }

    private void pause() {
        try { Thread.sleep(1500); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
