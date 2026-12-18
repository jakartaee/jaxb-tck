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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.disallowedSubst.disallowedSubst00503m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/disallowedSubst/disallowedSubst00503m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class DisallowedSubst00503mTest extends MultiSchemaTestSupport {

    public DisallowedSubst00503mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.disallowedsubst.disallowedsubst00503m");
    }

    /**
     * derived by restriction: prohibiting substitutions is empty (valid schema)
     *
     * <p>Two elements are declared. The second one has type derived by restriction from type of the first element.
     * Prohibiting substitutions of the first element's type is empty, so the second element is substitutable for the
     * first one.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00503m1() throws Exception {
        checkSignature("disallowedSubst00503m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void disallowedsubst00503m1_document() throws Exception {
        validDocument("disallowedSubst00503m1.xsd",
                "disallowedSubst00503m1_p.xml", "disallowedsubst00503m1-disallowedSubst00503m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void disallowedsubst00503m1_validationCheck() throws Exception {
        validationCheck("disallowedSubst00503m1.xsd", "disallowedSubst00503m1_p.xml");
    }

    /**
     * derived by restriction: prohibiting substitutions contains 'extension' (valid schema)
     *
     * <p>Two elements are declared. The second one has type derived by restriction from type of the first element.
     * Prohibiting substitutions of the first element's type contain 'extension', so the second element is substitutable
     * for the first one.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00503m2() throws Exception {
        checkSignature("disallowedSubst00503m2.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void disallowedsubst00503m2_document() throws Exception {
        validDocument("disallowedSubst00503m2.xsd",
                "disallowedSubst00503m2_p.xml", "disallowedsubst00503m2-disallowedSubst00503m2_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void disallowedsubst00503m2_validationCheck() throws Exception {
        validationCheck("disallowedSubst00503m2.xsd", "disallowedSubst00503m2_p.xml");
    }

    /**
     * derived by restriction: prohibiting substitutions contains 'restriction' (valid schema)
     *
     * <p>Two elements are declared. The second one has type derived by restriction from type of the first element.
     * Prohibiting substitutions of the first element's type contain 'restriction', so the second element is not
     * substitutable for the first one.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00503m3() throws Exception {
        checkSignature("disallowedSubst00503m3.xsd");
    }

    /**
     * derived by restriction: prohibiting substitutions contains 'restriction extension' (valid schema)
     *
     * <p>Two elements are declared. The second one has type derived by restriction from type of the first element.
     * Prohibiting substitutions of the first element's type contain 'restriction extension', so the second element is not
     * substitutable for the first one.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00503m4() throws Exception {
        checkSignature("disallowedSubst00503m4.xsd");
    }

    /**
     * derived by restriction: prohibiting substitutions contains '#all' (valid schema)
     *
     * <p>Two elements are declared. The second one has type derived by restriction from type of the first element.
     * Prohibiting substitutions of the first element's type contain '#all', so the second element is not substitutable
     * for the first one.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void disallowedsubst00503m5() throws Exception {
        checkSignature("disallowedSubst00503m5.xsd");
    }
}
