package org.tushar.prm.frontend.core;

import org.tushar.prm.frontend.api.ApiClientFactory;
import org.tushar.prm.frontend.display.ConsoleDisplayHandler;
import org.tushar.prm.frontend.display.DisplayHandler;
import org.tushar.prm.frontend.screens.auth.StartScreen;

import java.util.Scanner;

/**
 * The central hub of the application.
 *
 * <p>Manages the current {@link ScreenState} and provides access to all shared
 * services. An instance is created once in {@code main()} and passed to every
 * screen via {@link ScreenState#render(ApplicationContext)}.
 *
 * <p>The main loop terminates when any screen calls {@code setState(null)}.
 */
public class ApplicationContext {

    private final Scanner scanner;
    private final UserSession userSession;
    private final ApiClientFactory apiFactory;
    private final DisplayHandler display;

    private ScreenState currentState;

    /**
     * Creates the context and initialises all shared services.
     * The initial state is {@link StartScreen}.
     */
    public ApplicationContext() {
        this.scanner = new Scanner(System.in);
        this.userSession = new UserSession();
        this.display = new ConsoleDisplayHandler();
        this.apiFactory = new ApiClientFactory(userSession);
        this.currentState = new StartScreen();
    }

    /**
     * Runs the main application loop.
     * Each iteration delegates to the current state's {@code render()} method.
     * The loop exits when {@link #setState(ScreenState)} is called with {@code null}.
     */
    public void start() {
        while (currentState != null) {
            currentState.render(this);
        }
    }

    /**
     * Transitions to the next screen state.
     *
     * @param state the next screen to render, or {@code null} to terminate the application
     */
    public void setState(ScreenState state) {
        this.currentState = state;
    }

    // -------------------------------------------------------------------------
    // Service Accessors
    // -------------------------------------------------------------------------

    public Scanner getScanner() {
        return scanner;
    }

    public UserSession getUserSession() {
        return userSession;
    }

    public ApiClientFactory getApiFactory() {
        return apiFactory;
    }

    public DisplayHandler getDisplay() {
        return display;
    }
}
