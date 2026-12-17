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

import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Checks how the commands of the schema compiler and the schema generator are split into words; not a part
 * of the TCK.
 */
class ToolLauncherTest {

    @Test
    void plainWords() {
        assertEquals(List.of("/bin/sh", "/opt/jaxb/bin/xjc.sh", "-cp", "a.jar"),
                ToolLauncher.split("  /bin/sh   /opt/jaxb/bin/xjc.sh\t-cp a.jar "));
    }

    @Test
    void quotedPathsWithSpaces() {
        assertEquals(List.of("/bin/sh", "/opt/My JAXB/bin/schemagen.sh", "-cp", "/opt/My JAXB/mod/a.jar"),
                ToolLauncher.split("/bin/sh \"/opt/My JAXB/bin/schemagen.sh\" -cp '/opt/My JAXB/mod/a.jar'"));
    }

    @Test
    void quotesInsideAWord() {
        assertEquals(List.of("/opt/My JAXB/bin/xjc.sh", "-Dname=a b"),
                ToolLauncher.split("/opt/\"My JAXB\"/bin/xjc.sh -Dname='a b'"));
    }

    @Test
    void otherQuoteAndBackslashAreOrdinary() {
        assertEquals(List.of("it's", "say \"hi\"", "C:\\Program Files\\JAXB\\bin\\xjc.bat"),
                ToolLauncher.split("\"it's\" 'say \"hi\"' \"C:\\Program Files\\JAXB\\bin\\xjc.bat\""));
    }

    @Test
    void emptyQuotesAreAnEmptyWord() {
        assertEquals(List.of("a", "", "b"), ToolLauncher.split("a \"\" b"));
    }

    @Test
    void unclosedQuote() {
        assertThrows(IllegalStateException.class, () -> ToolLauncher.split("/bin/sh \"/opt/My JAXB/bin/xjc.sh"));
    }
}
