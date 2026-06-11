package org.tushar.prm.frontend.screens.manager;

import org.tushar.prm.frontend.core.ApplicationContext;
import org.tushar.prm.frontend.core.ScreenState;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.screens.auth.StartScreen;

/**
 * Screen 4 — Manager Menu.
 *
 * <p><strong>Not yet implemented.</strong> This placeholder allows Screen 1
 * routing to compile and run. Full implementation is in the next iteration.
 */
public class ManagerMenuScreen implements ScreenState {

    @Override
    public void render(ApplicationContext context) {
        final DisplayHandler display = context.getDisplay();
        display.clearScreen();
        display.printHeader("MANAGER MENU", "Welcome, " + context.getUserSession().getFullName());
        display.printLine("[ Manager menu coming soon — press Enter to logout ]");
        display.printLine();
        display.prompt("", context.getScanner());
        context.getUserSession().clear();
        context.setState(new StartScreen());
    }
}
