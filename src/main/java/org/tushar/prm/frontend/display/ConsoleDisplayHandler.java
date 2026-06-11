package org.tushar.prm.frontend.display;

import org.jline.reader.LineReader;
import org.jline.reader.LineReaderBuilder;
import org.jline.terminal.Terminal;
import org.jline.terminal.TerminalBuilder;

import java.io.Console;
import java.util.List;
import java.util.Scanner;

/**
 * Console implementation of {@link DisplayHandler} using JLine for enhanced input.
 *
 * <p>Renders BRD-exact box-drawing borders and ANSI colour output.
 * JLine is used for masked password input and arrow-key editing support.
 * Falls back to plain {@code Scanner} / {@code System.console()} if JLine
 * cannot initialise (e.g., in non-interactive environments).
 */
public class ConsoleDisplayHandler implements DisplayHandler {

    // -------------------------------------------------------------------------
    // ANSI colour constants
    // -------------------------------------------------------------------------
    private static final String RESET  = "\033[0m";
    private static final String RED    = "\033[0;31m";
    private static final String GREEN  = "\033[0;32m";

    // -------------------------------------------------------------------------
    // Box-drawing constants (match BRD layout exactly)
    // -------------------------------------------------------------------------
    private static final String HEADER_TOP    = "╔══════════════════════════════════════════════╗";
    private static final String HEADER_BOTTOM = "╚══════════════════════════════════════════════╝";
    private static final String HEADER_ROW_FMT = "║    %-42s║";
    private static final String SEPARATOR      = "──────────────────────────────────────────────";

    private LineReader lineReader;

    public ConsoleDisplayHandler() {
        try {
            final Terminal terminal = TerminalBuilder.builder().system(true).build();
            this.lineReader = LineReaderBuilder.builder().terminal(terminal).build();
        } catch (Exception e) {
            // Non-fatal: fall back to Scanner / System.console() for input
            System.err.println("JLine init failed, using basic input: " + e.getMessage());
        }
    }

    // -------------------------------------------------------------------------
    // Output methods
    // -------------------------------------------------------------------------

    @Override
    public void print(String text) {
        System.out.print(text);
    }

    @Override
    public void printLine(String text) {
        System.out.println(text);
    }

    @Override
    public void printLine() {
        System.out.println();
    }

    @Override
    public void printHeader(String title) {
        System.out.println(HEADER_TOP);
        System.out.printf(HEADER_ROW_FMT + "%n", title);
        System.out.println(HEADER_BOTTOM);
        System.out.println();
    }

    @Override
    public void printHeader(String title, String subtitle) {
        System.out.println(HEADER_TOP);
        System.out.printf(HEADER_ROW_FMT + "%n", title);
        System.out.printf(HEADER_ROW_FMT + "%n", subtitle);
        System.out.println(HEADER_BOTTOM);
        System.out.println();
    }

    @Override
    public void printSeparator() {
        System.out.println(SEPARATOR);
    }

    @Override
    public void printMenu(List<String> options) {
        for (int i = 0; i < options.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, options.get(i));
        }
        System.out.println();
    }

    @Override
    public void printError(String message) {
        System.out.println(RED + "✗  " + message + RESET);
        System.out.println();
    }

    @Override
    public void printSuccess(String message) {
        System.out.println(GREEN + "✓  " + message + RESET);
        System.out.println();
    }

    @Override
    public void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // -------------------------------------------------------------------------
    // Input methods
    // -------------------------------------------------------------------------

    @Override
    public String prompt(String message, Scanner scanner) {
        if (lineReader != null) {
            return lineReader.readLine(message).trim();
        }
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    @Override
    public String promptPassword(String message, Scanner scanner) {
        if (lineReader != null) {
            return lineReader.readLine(message, '*').trim();
        }
        final Console console = System.console();
        if (console != null) {
            return new String(console.readPassword(message));
        }
        // Last resort fallback (password will be visible)
        System.out.print(message);
        return scanner.nextLine().trim();
    }
}
