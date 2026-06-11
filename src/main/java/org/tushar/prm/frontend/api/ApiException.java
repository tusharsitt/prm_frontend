package org.tushar.prm.frontend.api;

/**
 * Signals that a call to the backend API failed.
 *
 * <p>This is a checked exception thrown by all API client methods.
 * Callers (screen classes) must catch it and display an appropriate error
 * message via {@code context.getDisplay().printError(e.getMessage())}.
 */
public class ApiException extends Exception {

    /**
     * @param message human-readable description of the failure
     */
    public ApiException(String message) {
        super(message);
    }

    /**
     * @param message human-readable description of the failure
     * @param cause   the underlying exception (network error, parse error, etc.)
     */
    public ApiException(String message, Throwable cause) {
        super(message, cause);
    }
}
