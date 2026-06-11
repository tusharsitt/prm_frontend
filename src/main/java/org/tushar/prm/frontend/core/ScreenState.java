package org.tushar.prm.frontend.core;

/**
 * Represents a single screen in the application's State Pattern navigation.
 *
 * <p>Each implementation handles its own rendering and transitions to the next state.
 * Screens MUST NOT contain while loops for navigation — render once, handle input,
 * and transition by calling {@code context.setState(nextState)}.
 *
 * @see ApplicationContext#setState(ScreenState)
 */
public interface ScreenState {

    /**
     * Renders this screen and handles user interaction for one cycle.
     *
     * @param context the shared application context providing access to all services
     */
    void render(ApplicationContext context);
}
