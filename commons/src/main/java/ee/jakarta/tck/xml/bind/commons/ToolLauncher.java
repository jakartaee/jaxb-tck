/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * https://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

package ee.jakarta.tck.xml.bind.commons;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Runs a tool of the implementation (xjc or schemagen) as a command or as a class in this JVM.
 */
final class ToolLauncher {

    /** Runs the tool in this JVM. */
    interface InVm {
        int run(Object tool, PrintStream out, PrintStream err) throws Exception;
    }

    static final class Result {
        final int rc;
        final String output;

        Result(int rc, String output) {
            this.rc = rc;
            this.output = output;
        }
    }

    private ToolLauncher() {
    }

    /**
     * A tool that can't be found or started is an error (exception), never a "failed" result.
     *
     * @param property system property with the command; with the suffix {@code .class}: with the class
     * @param hint added to the message if not exactly one of the two properties is set
     * @param args arguments for the command
     * @param inVm runs the class
     */
    static Result run(String property, String hint, List<String> args, InVm inVm)
            throws IOException, InterruptedException {
        String command = System.getProperty(property, "").trim();
        String className = System.getProperty(property + ".class", "").trim();
        if (command.isEmpty() == className.isEmpty()) {
            throw new IllegalStateException("Exactly one of the system properties " + property + " (command) and "
                    + property + ".class (class that runs the tool in the test JVM) must be set." + hint);
        }
        return className.isEmpty() ? runCommand(command, args) : runClass(className, inVm);
    }

    private static Result runCommand(String tool, List<String> args) throws IOException, InterruptedException {
        List<String> command = split(tool);
        command.addAll(args);
        // into a file: waiting for the process ends when the test times out (interrupt), reading its output doesn't
        Path log = TempFiles.createFile("jaxb-tck-tool-", ".log");
        int rc;
        String output;
        try {
            Process process = new ProcessBuilder(command).redirectErrorStream(true).redirectOutput(log.toFile()).start();
            try {
                process.getOutputStream().close();
                rc = process.waitFor();
            } finally {
                if (process.isAlive()) {
                    // the command is usually a script: the tool itself is its child
                    process.descendants().forEach(ProcessHandle::destroyForcibly);
                    process.destroyForcibly();
                }
            }
            output = new String(Files.readAllBytes(log));
        } finally {
            Files.deleteIfExists(log);
        }
        if (rc == 126 || rc == 127) {
            throw new IllegalStateException("Cannot start " + command + " (exit code " + rc + "): " + output);
        }
        return new Result(rc, command + "\n" + output);
    }

    /**
     * Splits a command into its words, at white space outside of quotes. Text in double or single quotes is
     * part of a word, without the quotes, so that paths with spaces can be quoted: {@code /bin/sh "/opt/My
     * JAXB/bin/xjc.sh"}. A quote can't be escaped: inside double quotes a single quote is an ordinary
     * character, and the other way round. A backslash is always an ordinary character, as in Windows paths.
     *
     * @throws IllegalStateException if a quote isn't closed
     */
    static List<String> split(String command) {
        List<String> words = new ArrayList<>();
        StringBuilder word = new StringBuilder();
        boolean inWord = false;
        char quote = 0;
        for (int i = 0; i < command.length(); i++) {
            char c = command.charAt(i);
            if (quote != 0) {
                if (c == quote) {
                    quote = 0;
                } else {
                    word.append(c);
                }
            } else if (c == '"' || c == '\'') {
                quote = c;
                inWord = true;
            } else if (Character.isWhitespace(c)) {
                if (inWord) {
                    words.add(word.toString());
                    word.setLength(0);
                    inWord = false;
                }
            } else {
                word.append(c);
                inWord = true;
            }
        }
        if (quote != 0) {
            throw new IllegalStateException("Unclosed quote (" + quote + ") in the command: " + command);
        }
        if (inWord) {
            words.add(word.toString());
        }
        return words;
    }

    private static Result runClass(String className, InVm inVm) {
        Object tool;
        try {
            tool = Class.forName(className).getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException | LinkageError e) {
            throw new IllegalStateException("Cannot load " + className, e);
        }
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(buffer, true);
        int rc;
        // as in the JavaTest version: a tool may write to the standard streams
        PrintStream systemOut = System.out;
        PrintStream systemErr = System.err;
        try {
            System.setOut(out);
            System.setErr(out);
            rc = inVm.run(tool, out, out);
        } catch (Exception | LinkageError e) {
            for (Throwable t = e; t != null; t = t.getCause()) {
                if (t instanceof LinkageError || t instanceof ClassNotFoundException) {
                    throw new IllegalStateException(className + " cannot run the tool", e);
                }
            }
            e.printStackTrace(out);
            rc = -1;
        } finally {
            System.setOut(systemOut);
            System.setErr(systemErr);
        }
        return new Result(rc, className + "\n" + buffer);
    }
}
