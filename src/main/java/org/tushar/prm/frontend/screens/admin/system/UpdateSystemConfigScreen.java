package org.tushar.prm.frontend.screens.admin.system;

import org.tushar.prm.frontend.api.ApiException;
import org.tushar.prm.frontend.api.SystemConfigClient;
import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.dto.system.UpdateSystemConfigRequest;
import org.tushar.prm.frontend.dto.system.enums.ValueType;

public class UpdateSystemConfigScreen implements ScreenState {

    private static final ValueType[] VALUE_TYPES = ValueType.values();

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("UPDATE SYSTEM CONFIG");

        final String key = display.prompt("Enter Config Key (or B to go back): ", context.getScanner());
        if (key.isBlank() || "B".equalsIgnoreCase(key.trim())) {
            context.setState(new ManageSystemConfigScreen());
            return;
        }

        final String newValue = display.prompt("New Value: ", context.getScanner());
        final String newDescription = display.prompt("New Description: ", context.getScanner());
        
        final ValueType type = promptValueType(context);
        if (type == null) return;

        final UpdateSystemConfigRequest request = new UpdateSystemConfigRequest(
                newValue.trim(), type, newDescription.trim());

        updateConfig(key.trim(), request, context);
    }

    private ValueType promptValueType(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.printLine("");
        display.printLine("  Select Value Type:");
        for (int i = 0; i < VALUE_TYPES.length; i++) {
            display.printLine(String.format("  %d. %s", i + 1, VALUE_TYPES[i].name()));
        }
        
        final String input = display.prompt("Choice: ", context.getScanner());
        try {
            int index = Integer.parseInt(input.trim()) - 1;
            if (index >= 0 && index < VALUE_TYPES.length) {
                return VALUE_TYPES[index];
            }
        } catch (NumberFormatException ignored) {}

        display.printError("Invalid choice.");
        pause();
        return null;
    }

    private void updateConfig(String key, UpdateSystemConfigRequest request, ApplicationContext context) {
        final SystemConfigClient client = context.getApiFactory().getSystemConfigClient();
        final DisplayHandler display = context.getDisplay();

        try {
            client.updateConfig(key, request);
            display.printSuccess("Config updated successfully.");
        } catch (ApiException e) {
            display.printError("Failed to update config: " + e.getMessage());
        }

        pause();
        context.setState(new ManageSystemConfigScreen());
    }

    private void pause() {
        try { Thread.sleep(1200); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }
}
