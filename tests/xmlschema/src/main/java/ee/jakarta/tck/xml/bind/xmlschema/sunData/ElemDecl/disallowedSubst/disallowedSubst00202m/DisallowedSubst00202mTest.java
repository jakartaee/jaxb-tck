/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.disallowedSubst.disallowedSubst00202m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/disallowedSubst/disallowedSubst00202m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class DisallowedSubst00202mTest extends MultiSchemaTestSupport {

    public DisallowedSubst00202mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.disallowedsubst.disallowedsubst00202m");
    }

    /**
     * Illegal value is used. (invalid schema)
     *
     * <p>The block attribute is set to illegal value.
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m1() {
        assertCompilationFails("disallowedSubst00202m1.xsd");
    }

    /**
     * Try blocking "substitution extension restriction #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "substitution extension restriction #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m10() {
        assertCompilationFails("disallowedSubst00202m10.xsd");
    }

    /**
     * Try blocking "extension substitution restriction #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "extension substitution restriction #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m11() {
        assertCompilationFails("disallowedSubst00202m11.xsd");
    }

    /**
     * Various subsets of blocking values. (valid schema)
     *
     * <p>Various subsets of blocking values are used for a number of elemen declarations.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00202m12() throws Exception {
        checkSignature("disallowedSubst00202m12.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void disallowedsubst00202m12_document() throws Exception {
        validDocument("disallowedSubst00202m12.xsd",
                "disallowedSubst00202m12_p.xml", "disallowedsubst00202m12-disallowedSubst00202m12_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void disallowedsubst00202m12_validationCheck() throws Exception {
        validationCheck("disallowedSubst00202m12.xsd", "disallowedSubst00202m12_p.xml");
    }

    /**
     * Try blocking "#all #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "#all #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m2() {
        assertCompilationFails("disallowedSubst00202m2.xsd");
    }

    /**
     * Try blocking "substitution #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "substitution #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m3() {
        assertCompilationFails("disallowedSubst00202m3.xsd");
    }

    /**
     * Try blocking "restriction #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "restriction #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m4() {
        assertCompilationFails("disallowedSubst00202m4.xsd");
    }

    /**
     * Try blocking "extension #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "extension #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m5() {
        assertCompilationFails("disallowedSubst00202m5.xsd");
    }

    /**
     * Try blocking "substitution restriction #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "substitution restriction #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m6() {
        assertCompilationFails("disallowedSubst00202m6.xsd");
    }

    /**
     * Try blocking "extension substitution #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "extension substitution #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m7() {
        assertCompilationFails("disallowedSubst00202m7.xsd");
    }

    /**
     * Try blocking "restriction substitution #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "restriction substitution #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m8() {
        assertCompilationFails("disallowedSubst00202m8.xsd");
    }

    /**
     * Try blocking "substitution restriction extension #illegalValue" (invalid schema)
     *
     * <p>Try to set block attribute to "substitution restriction extension #illegalValue"
     */
    @Test
    @Tag("negative")
    public void disallowedsubst00202m9() {
        assertCompilationFails("disallowedSubst00202m9.xsd");
    }
}
