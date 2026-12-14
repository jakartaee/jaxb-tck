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

package javasoft.sqe.tests.api.jakarta.xml.bind;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * The tests on the exclude list. Surefire leaves out test classes and methods itself; test factories have to
 * leave out the tests that they generate from data.
 */
public final class ExcludeList {

    /** System property with the path of the list. Without it, no test is excluded. */
    public static final String FILE_PROPERTY = "jakarta.xml.bind.tck.excludesFile";

    private static final Set<String> TESTS = read(System.getProperty(FILE_PROPERTY, ""));

    private ExcludeList() {
    }

    /** Whether a test, or all tests with the same ID before {@code #}, is on the list. */
    public static boolean isExcluded(String id) {
        return TESTS.contains(id) || TESTS.contains(id.replaceFirst("#.*", ""));
    }

    /** One test per line; headings, the lines around the header and empty lines are ignored. */
    static Set<String> read(String file) {
        if (file.isEmpty()) {
            return Set.of();
        }
        try (Stream<String> lines = Files.lines(Path.of(file))) {
            return lines.map(String::strip).filter(line -> !line.isEmpty() && !line.startsWith("#") && !line.equals("---"))
                    .collect(Collectors.toSet());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
