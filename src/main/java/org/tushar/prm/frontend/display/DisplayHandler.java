package org.tushar.prm.frontend.display;

import java.util.List;
import java.util.Scanner;

/**
 * Abstraction over all console output.
 *
 * <p><strong>Rule:</strong> All screen classes MUST use this interface for output.
 * Direct use of {@code System.out}, {@code System.err}, or ANSI escape codes
 * is strictly prohibited inside any {@code ScreenState} implementation.
 *
 * <p>The concrete implementation is {@link ConsoleDisplayHandler}.
 * Access it via {@code context.getDisplay()}.
 */
public interface DisplayHandler {

    /** Prints {@code text} without a trailing newline. */
    void print(String text);

    /** Prints {@code text} followed by a newline. */
    void printLine(String text);

    /** Prints a blank line. */
    void printLine();

    /**
     * Renders a BRD-style box header with a single title line.
     * <pre>
     * ╔══════════════════════════════════════════════╗
     * ║    TITLE                                     ║
     * ╚══════════════════════════════════════════════╝
     * </pre>
     */
    void printHeader(String title);

    /**
     * Renders a BRD-style box header with title and subtitle.
     * <pre>
     * ╔══════════════════════════════════════════════╗
     * ║    TITLE                                     ║
     * ║    Subtitle line                             ║
     * ╚══════════════════════════════════════════════╝
     * </pre>
     */
    void printHeader(String title, String subtitle);

    /**
     * Prints the standard horizontal separator line.
     * <pre>──────────────────────────────────────────────</pre>
     */
    void printSeparator();

    /**
     * Prints a numbered list of menu options followed by a blank line.
     * <pre>
     * 1. First option
     * 2. Second option
     * </pre>
     */
    void printMenu(List<String> options);

    /** Prints a red error indicator: {@code ✗  message}. */
    void printError(String message);

    /** Prints a green success indicator: {@code ✓  message}. */
    void printSuccess(String message);

    /** Clears the terminal screen. */
    void clearScreen();

    /**
     * Prompts the user for visible text input.
     *
     * @param message the label shown before the cursor
     * @param scanner fallback scanner if JLine is unavailable
     * @return trimmed user input
     */
    String prompt(String message, Scanner scanner);

    /**
     * Prompts the user for masked (password) input, echoing {@code *} characters.
     *
     * @param message the label shown before the cursor
     * @param scanner fallback scanner if JLine is unavailable
     * @return trimmed password input
     */
    String promptPassword(String message, Scanner scanner);
}
