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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.substGroupExclusions.substGrpExcl00202m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/substGroupExclusions/substGrpExcl00202m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class SubstGrpExcl00202mTest extends MultiSchemaTestSupport {

    public SubstGrpExcl00202mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.substgroupexclusions.substgrpexcl00202m");
    }

    /**
     * Rule out extension substitutions (positive case). (valid schema)
     *
     * <p>Define three elements within one substitution group. The first has the same type, the second is derived as
     * restriction and the third derived as extension. All the elments are the memebers of the substitution group. Try to
     * rule out extension by means of {substitution group exclusions} property of the head element declaration.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void substgrpexcl00202m1() throws Exception {
        checkSignature("substGrpExcl00202m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void substgrpexcl00202m1_document() throws Exception {
        validDocument("substGrpExcl00202m1.xsd",
                "substGrpExcl00202m1_p.xml", "substgrpexcl00202m1-substGrpExcl00202m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void substgrpexcl00202m1_validationCheck() throws Exception {
        validationCheck("substGrpExcl00202m1.xsd", "substGrpExcl00202m1_p.xml");
    }

    /**
     * Rule out extension substitutions (negative case). (invalid schema)
     *
     * <p>Define three elements within one substitution group. The first has the same type, the second is derived as
     * restriction and the third derived as extension. All the elments are the memebers of the substitution group. Try to
     * rule out extension by means of {substitution group exclusions} property of the head element declaration.
     */
    @Test
    @Tag("negative")
    public void substgrpexcl00202m2() {
        assertCompilationFails("substGrpExcl00202m2.xsd");
    }
}
