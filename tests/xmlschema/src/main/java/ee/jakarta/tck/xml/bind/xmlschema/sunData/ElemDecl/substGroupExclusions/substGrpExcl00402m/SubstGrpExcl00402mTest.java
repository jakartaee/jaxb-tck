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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.substGroupExclusions.substGrpExcl00402m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/substGroupExclusions/substGrpExcl00402m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class SubstGrpExcl00402mTest extends MultiSchemaTestSupport {

    public SubstGrpExcl00402mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.substgroupexclusions.substgrpexcl00402m");
    }

    /**
     * Illegal value is used. (invalid schema)
     *
     * <p>The final attribute is set to illegal value.
     */
    @Test
    @Tag("negative")
    public void substgrpexcl00402m1() {
        assertCompilationFails("substGrpExcl00402m1.xsd");
    }

    /**
     * Rule out "#all #illegalValue" (invalid schema)
     *
     * <p>Try to set final attribute to "#all #illegalValue"
     */
    @Test
    @Tag("negative")
    public void substgrpexcl00402m2() {
        assertCompilationFails("substGrpExcl00402m2.xsd");
    }

    /**
     * Rule out "restriction #illegalValue" (invalid schema)
     *
     * <p>Try to set final attribute to "restriction #illegalValue"
     */
    @Test
    @Tag("negative")
    public void substgrpexcl00402m3() {
        assertCompilationFails("substGrpExcl00402m3.xsd");
    }

    /**
     * Rule out "extension #illegalValue" (invalid schema)
     *
     * <p>Try to set final attribute to "extension #illegalValue"
     */
    @Test
    @Tag("negative")
    public void substgrpexcl00402m4() {
        assertCompilationFails("substGrpExcl00402m4.xsd");
    }

    /**
     * Rule out "extension restriction #illegalValue" (invalid schema)
     *
     * <p>Try to set final attribute to "extension restriction #illegalValue"
     */
    @Test
    @Tag("negative")
    public void substgrpexcl00402m5() {
        assertCompilationFails("substGrpExcl00402m5.xsd");
    }

    /**
     * Rule out "restriction extension #illegalValue" (invalid schema)
     *
     * <p>Try to set final attribute to "restriction extension #illegalValue"
     */
    @Test
    @Tag("negative")
    public void substgrpexcl00402m6() {
        assertCompilationFails("substGrpExcl00402m6.xsd");
    }

    /**
     * Various subsets of values for the final attribute. (valid schema)
     *
     * <p>Various subsets of the final attribute values are used for a number of elemen declarations.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpexcl00402m7() throws Exception {
        checkSignature("substGrpExcl00402m7.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void substgrpexcl00402m7_document() throws Exception {
        validDocument("substGrpExcl00402m7.xsd",
                "substGrpExcl00402m7_p.xml", "substgrpexcl00402m7-substGrpExcl00402m7_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpexcl00402m7_validationCheck() throws Exception {
        validationCheck("substGrpExcl00402m7.xsd", "substGrpExcl00402m7_p.xml");
    }
}
