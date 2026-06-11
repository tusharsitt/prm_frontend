package org.tushar.prm.frontend;

import org.tushar.prm.frontend.core.ApplicationContext;

/**
 * Entry point for the PRM Console Application.
 *
 * <p>Creates a fresh {@link ApplicationContext} — which initialises all shared services
 * and sets the initial state to {@code StartScreen} — then starts the state machine loop.
 */
public class PrmConsoleApplication {

    public static void main(String[] args) {
        new ApplicationContext().start();
    }
}
