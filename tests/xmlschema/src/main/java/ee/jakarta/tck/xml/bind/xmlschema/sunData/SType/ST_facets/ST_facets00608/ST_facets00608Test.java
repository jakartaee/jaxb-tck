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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.SType.ST_facets.ST_facets00608;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/SType/ST_facets/ST_facets00608/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class ST_facets00608Test extends MultiSchemaTestSupport {

    public ST_facets00608Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.stype.st_facets.st_facets00608");
    }

    /**
     * Enumeration values contain an uncased letter followed by upper or lower case letter. (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with enumeration values that contain one Unicode letter
     * #x01BB which is neither upper nor lower. The document ST_facets00608_p.xml uses all the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00608() throws Exception {
        checkSignature("ST_facets00608.xsd");
    }

    /**
     * Legacy test case: ST_facets00608_p
     */
    @Test
    @Tag("positive")
    public void st_facets00608_document() throws Exception {
        validDocument("ST_facets00608.xsd", "ST_facets00608_p.xml", "st_facets00608-ST_facets00608_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00608_validationCheck() throws Exception {
        validationCheck("ST_facets00608.xsd", "ST_facets00608_p.xml");
    }
}
