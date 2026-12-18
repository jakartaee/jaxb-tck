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

package ee.jakarta.tck.xml.bind.schema_bind.bind_schemaBindings.nameXmlTransform;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.XjcTestSupport;

/**
 * Customization with schemaBindings. (valid schema with bindinfo)
 *
 * Checks customization of prefix and suffix for customizing Java value
 * class to which an anonymous type is bound.
 *
 * <p>Migrated from {@code tests/schema_bind/bind_schemaBindings/nameXmlTransform/nameXmlTransform00101m3.test.xml}.
 */
@Tag("positive")
@Tag("bindinfo")
public class nameXmlTransform00101m3Test extends XjcTestSupport {

    public nameXmlTransform00101m3Test() {
        super("ee.jakarta.tck.xml.bind.schema_bind.namexmltransform.namexmltransform00101m3", "nameXmlTransform00101m3.xsd", "nameXmlTransform00101m3.xsd");
    }

    /**
     * Checks that schema can be loaded. (valid schema)
     *
     * <p>Legacy test case: nameXmlTransform00101m3
     */
    @Test
    public void nameXmlTransform00101m3() throws Exception {
        checkSignature("nameXmlTransform00101m3.sig");
    }

    /**
     * Checks that document can be loaded. (valid document)
     *
     * <p>Legacy test case: nameXmlTransform00101m3_p
     */
    @Test
    public void nameXmlTransform00101m3_p() throws Exception {
        validDocument("nameXmlTransform00101m3_p.xml", "namexmltransform00101m3-nameXmlTransform00101m3_p.jbx");
    }

    /**
     * Validation check of nameXmlTransform00101m3_p.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_nameXmlTransform00101m3_p() throws Exception {
        validationCheck("nameXmlTransform00101m3_p.xml");
    }

    /**
     * Checks that document cannot be loaded. (invalid document)
     *
     * <p>Legacy test case: nameXmlTransform00101m3_n
     */
    @Test
    public void nameXmlTransform00101m3_n() throws Exception {
        invalidDocument("nameXmlTransform00101m3_n.xml");
    }
}
