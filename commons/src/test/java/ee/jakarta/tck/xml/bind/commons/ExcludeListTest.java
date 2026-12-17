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

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import ee.jakarta.tck.xml.bind.generator.DefaultMappingGenerator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Checks the names on the exclude list of the TCK; not a part of the TCK. The build passes the list in
 * {@value ExcludeList#FILE_PROPERTY} and the source folders of the test suites in {@value #SOURCES_PROPERTY}; the
 * tests that the build of the java2schema suite generates are generated here as well.
 */
class ExcludeListTest {

    /** System property with the source folders of the test suites, separated by commas. */
    static final String SOURCES_PROPERTY = "jakarta.xml.bind.tck.testSources";

    @Test
    void namesExist(@TempDir Path generated) throws IOException {
        String file = property(ExcludeList.FILE_PROPERTY);
        assertTrue(Files.isRegularFile(Path.of(file)), "no exclude list " + file);
        // the tests that the java2schema build generates
        DefaultMappingGenerator.main(new String[] {"--dest=" + generated});
        List<Path> sources = Stream.concat(Stream.of(property(SOURCES_PROPERTY).split(",")).map(String::strip)
                .filter(folder -> !folder.isEmpty()).map(Path::of), Stream.of(generated)).toList();
        for (Path folder : sources) {
            assertTrue(Files.isDirectory(folder), "no source folder " + folder);
        }
        List<String> unknown = ExcludeList.read(file).stream().filter(test -> !exists(sources, test)).sorted().toList();
        assertEquals(List.of(), unknown, "no such test");
    }

    private static String property(String name) {
        String value = System.getProperty(name, "").strip();
        assertFalse(value.isEmpty(), "system property " + name + " is not set");
        return value;
    }

    /** Looks for the source file in the source folders, and for the method in it. */
    private static boolean exists(List<Path> sources, String test) {
        String[] name = test.split("#");
        for (Path folder : sources) {
            Path source = folder.resolve(name[0].replace('.', '/') + ".java");
            try {
                if (Files.exists(source)) {
                    return name.length == 1 || Files.readString(source).contains(" void " + name[1] + "(");
                }
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        }
        return false;
    }
}
