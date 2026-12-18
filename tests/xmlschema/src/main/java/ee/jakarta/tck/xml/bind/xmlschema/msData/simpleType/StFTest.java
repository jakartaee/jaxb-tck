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

package ee.jakarta.tck.xml.bind.xmlschema.msData.simpleType;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/simpleType/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2004/REC-xmlschema-1-20041028/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class StFTest extends MultiSchemaTestSupport {

    public StFTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.simpletype");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of whitespace
     */
    @Test
    @Tag("negative")
    public void stF005() {
        assertCompilationFails("stF005.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of duration
     */
    @Test
    @Tag("negative")
    public void stF007() {
        assertCompilationFails("stF007.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of encoding
     */
    @Test
    @Tag("negative")
    public void stF008() {
        assertCompilationFails("stF008.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of
     * maxExclusive
     */
    @Test
    @Tag("negative")
    public void stF009() {
        assertCompilationFails("stF009.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of
     * maxInclusive
     */
    @Test
    @Tag("negative")
    public void stF010() {
        assertCompilationFails("stF010.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of
     * minExclusive
     */
    @Test
    @Tag("negative")
    public void stF011() {
        assertCompilationFails("stF011.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of
     * minInclusive
     */
    @Test
    @Tag("negative")
    public void stF012() {
        assertCompilationFails("stF012.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of period
     */
    @Test
    @Tag("negative")
    public void stF013() {
        assertCompilationFails("stF013.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of precision
     */
    @Test
    @Tag("negative")
    public void stF014() {
        assertCompilationFails("stF014.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from List with constraining facet of scale
     */
    @Test
    @Tag("negative")
    public void stF015() {
        assertCompilationFails("stF015.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of length
     */
    @Test
    @Tag("negative")
    public void stF018() {
        assertCompilationFails("stF018.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of maxLength
     */
    @Test
    @Tag("negative")
    public void stF019() {
        assertCompilationFails("stF019.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of minLength
     */
    @Test
    @Tag("negative")
    public void stF020() {
        assertCompilationFails("stF020.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of
     * whitespace
     */
    @Test
    @Tag("negative")
    public void stF021() {
        assertCompilationFails("stF021.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of duration
     */
    @Test
    @Tag("negative")
    public void stF022() {
        assertCompilationFails("stF022.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of encoding
     */
    @Test
    @Tag("negative")
    public void stF023() {
        assertCompilationFails("stF023.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of
     * maxExclusive
     */
    @Test
    @Tag("negative")
    public void stF024() {
        assertCompilationFails("stF024.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of
     * maxInclusive
     */
    @Test
    @Tag("negative")
    public void stF025() {
        assertCompilationFails("stF025.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of
     * minExclusive
     */
    @Test
    @Tag("negative")
    public void stF026() {
        assertCompilationFails("stF026.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of
     * minInclusive
     */
    @Test
    @Tag("negative")
    public void stF027() {
        assertCompilationFails("stF027.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of period
     */
    @Test
    @Tag("negative")
    public void stF028() {
        assertCompilationFails("stF028.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of precision
     */
    @Test
    @Tag("negative")
    public void stF029() {
        assertCompilationFails("stF029.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Derived datatype from Union with constraining facet of scale
     */
    @Test
    @Tag("negative")
    public void stF030() {
        assertCompilationFails("stF030.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Check that simpleType final works for list, union and
     * restriction
     */
    @Test
    @Tag("negative")
    public void stF031() {
        assertCompilationFails("stF031.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Check that simpleType final works for #all
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stF032() throws Exception {
        checkSignature("stF032.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Check that simpleType final works for #all
     */
    @Test
    @Tag("negative")
    public void stF033() {
        assertCompilationFails("stF033.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Check that use of finalDefault = list stops simpleType
     * derivations
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stF034() throws Exception {
        checkSignature("stF034.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Check that use of finalDefault = list stops simpleType
     * derivations
     */
    @Test
    @Tag("negative")
    public void stF035() {
        assertCompilationFails("stF035.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Check that use of finalDefault = union stops simpleType
     * derivations
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void stF036() throws Exception {
        checkSignature("stF036.xsd");
    }

    /**
     * TEST :Syntax Checking for simpleType Declaration : Check that use of finalDefault = union stops simpleType
     * derivations
     */
    @Test
    @Tag("negative")
    public void stF037() {
        assertCompilationFails("stF037.xsd");
    }
}
