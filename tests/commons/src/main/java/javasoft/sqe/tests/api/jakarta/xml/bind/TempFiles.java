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
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.extension.AnnotatedElementContext;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.io.TempDirFactory;

/**
 * Temporary files and directories of the tests.
 *
 * <p>They are created in the directory named by the system property {@value #PROPERTY}, which is created if it
 * doesn't exist. Without the property, they are created in the temporary directory of the system
 * ({@code java.io.tmpdir}). The runner sets the property to a directory below its build directory.
 */
public final class TempFiles {

    /** System property: the directory for temporary files and directories. */
    public static final String PROPERTY = "jakarta.xml.bind.tck.tmpdir";

    private TempFiles() {
    }

    /** The directory for temporary files and directories; created if it doesn't exist. */
    static Path root() throws IOException {
        String dir = System.getProperty(PROPERTY, "").trim();
        if (dir.isEmpty()) {
            return Path.of(System.getProperty("java.io.tmpdir"));
        }
        return Files.createDirectories(Path.of(dir).toAbsolutePath());
    }

    /** Creates a new, empty directory, like {@code Files.createTempDirectory}. */
    public static Path createDirectory(String prefix) throws IOException {
        return Files.createTempDirectory(root(), prefix);
    }

    /** Creates a new, empty file, like {@code Files.createTempFile}. */
    public static Path createFile(String prefix, String suffix) throws IOException {
        return Files.createTempFile(root(), prefix, suffix);
    }

    /** For {@code @TempDir(factory = TempFiles.Factory.class)}: JUnit deletes the directory after the test. */
    public static final class Factory implements TempDirFactory {

        @Override
        public Path createTempDirectory(AnnotatedElementContext elementContext, ExtensionContext extensionContext)
                throws IOException {
            return createDirectory("junit-");
        }
    }
}
