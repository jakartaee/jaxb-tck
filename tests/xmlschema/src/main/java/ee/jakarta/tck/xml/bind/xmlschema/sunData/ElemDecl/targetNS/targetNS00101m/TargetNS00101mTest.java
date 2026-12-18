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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.ElemDecl.targetNS.targetNS00101m;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/ElemDecl/targetNS/targetNS00101m/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cElement_Declarations">cElement_Declarations</a>
 */
public class TargetNS00101mTest extends MultiSchemaTestSupport {

    public TargetNS00101mTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.elemdecl.targetns.targetns00101m");
    }

    /**
     * Different target namespaces. (valid schema)
     *
     * <p>Define two elements with the same name in two different Namespaces. Make their content types incompatible. Check
     * that validation takes into account the property {target namespace}.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void targetns00101m() throws Exception {
        checkSignature("targetNS00101m.xsd");
    }
}
