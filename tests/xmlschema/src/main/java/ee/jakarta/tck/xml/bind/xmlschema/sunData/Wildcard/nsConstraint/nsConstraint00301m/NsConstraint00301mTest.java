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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.Wildcard.nsConstraint.nsConstraint00301m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/Wildcard/nsConstraint/nsConstraint00301m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Wildcards">Wildcards</a>
 */
public class NsConstraint00301mTest extends MultiSchemaTestSupport {

    public NsConstraint00301mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.wildcard.nsconstraint.nsconstraint00301m");
    }

    /**
     * namespace='ns_test1 ns_test2' (valid schema)
     *
     * <p>{namespace constraint} provides for *validation* of attribute and element items that: 4. (a set whose members
     * are either namespace names or *absent*) have any of the specified namespaces and/or, if *absent* is included in the
     * set, are unqualified.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void nsconstraint00301m1() throws Exception {
        checkSignature("nsConstraint00301m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void nsconstraint00301m1_document() throws Exception {
        validDocument("nsConstraint00301m1.xsd",
                "nsConstraint00301m1_p.xml", "nsconstraint00301m1-nsConstraint00301m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void nsconstraint00301m1_validationCheck() throws Exception {
        validationCheck("nsConstraint00301m1.xsd", "nsConstraint00301m1_p.xml");
    }
}
