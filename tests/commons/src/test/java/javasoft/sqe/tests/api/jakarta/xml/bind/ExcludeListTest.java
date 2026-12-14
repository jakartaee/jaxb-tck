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
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Checks the names on the exclude list of the TCK; not a part of the TCK. */
class ExcludeListTest {

    @Test
    void namesExist() throws IOException {
        List<String> unknown = ExcludeList.read("../TCK_Excludes.md").stream().filter(test -> !exists(test)).toList();
        assertEquals(List.of(), unknown, "no such test");
    }

    /** Looks for the source file in all modules, and for the method in it. */
    private static boolean exists(String test) {
        String[] name = test.split("#");
        for (String module : List.of("api", "java2schema", "schema2java", "schema_bind", "xmlschema")) {
            Path source = Path.of("..", module, "src/main/java", name[0].replace('.', '/') + ".java");
            try {
                if (Files.exists(source)) {
                    return name.length == 1 || Files.readString(source).contains(" void " + name[1] + "(");
                }
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        return false;
    }
}
