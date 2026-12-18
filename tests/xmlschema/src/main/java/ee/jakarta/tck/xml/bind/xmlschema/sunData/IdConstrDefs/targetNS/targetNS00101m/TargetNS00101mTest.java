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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.IdConstrDefs.targetNS.targetNS00101m;

import java.util.List;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/IdConstrDefs/targetNS/targetNS00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cIdentity-constraint_Definitions">cIdentity-constraint_Definitions</a>
 */
public class TargetNS00101mTest extends MultiSchemaTestSupport {

    public TargetNS00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.idconstrdefs.targetns.targetns00101m");
    }

    /**
     * Identity-constraint definition identities must be unique: different namespaces (valid schema)
     *
     * <p>Declare an element. Define a key identity constraint and a keyref to that key inside the element declaration.
     * Declare another element with the same key and keyref. Check that if the second element declaration is in the same
     * namespace, that the schema is invalid, otherwise it is valid.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void targetns00101m1() throws Exception {
        checkSignature("targetNS00101m1.xsd");
    }

    /**
     * Legacy test case: Positive
     */
    @Test
    @Tag("positive")
    public void targetns00101m1_document() throws Exception {
        validDocument("targetNS00101m1.xsd", "targetNS00101m1_p.xml", "targetns00101m1-targetNS00101m1_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void targetns00101m1_validationCheck() throws Exception {
        validationCheck(List.of("targetNS00101m1.xsd"),
                "targetNS00101m1_p.xml", "targetNS00101m1.xsd", "targetNS00101m1a.xsd");
    }

    /**
     * Identity-constraint definition identities must be unique: the same namespace (invalid schema)
     *
     * <p>Declare an element. Define a key identity constraint and a keyref to that key inside the element declaration.
     * Declare another element with the same key and keyref. Check that if the second element declaration is in the same
     * namespace, that the schema is invalid, otherwise it is valid.
     */
    @Test
    @Tag("negative")
    public void targetns00101m2() {
        assertCompilationFails("targetNS00101m2.xsd");
    }
}
