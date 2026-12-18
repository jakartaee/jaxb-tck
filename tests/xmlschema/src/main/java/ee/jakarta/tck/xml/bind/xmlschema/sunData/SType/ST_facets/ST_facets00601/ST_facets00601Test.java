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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.SType.ST_facets.ST_facets00601;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/SType/ST_facets/ST_facets00601/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class ST_facets00601Test extends MultiSchemaTestSupport {

    public ST_facets00601Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.stype.st_facets.st_facets00601");
    }

    /**
     * Enumeration values contain several punctuation characters. (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with 7 enumeration values that has the following
     * punctuation characters: hyphen ('-', &#92;u002D, HYPHEN-MINUS), period ('.', &#92;u002E, FULL STOP), underscore
     * ('_', &#92;u005F, LOW LINE), dot ('.', &#92;u00B7, MIDDLE DOT), &#92;u0387, GREEK ANO TELEIA, &#92;u06DD, ARABIC
     * END OF AYAH and &#92;u06DE, ARABIC START OF RUB EL HIZB. The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00601() throws Exception {
        checkSignature("ST_facets00601.xsd");
    }

    /**
     * Legacy test case: ST_facets00601_p
     */
    @Test
    @Tag("positive")
    public void st_facets00601_document() throws Exception {
        validDocument("ST_facets00601.xsd", "ST_facets00601_p.xml", "st_facets00601-ST_facets00601_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00601_validationCheck() throws Exception {
        validationCheck("ST_facets00601.xsd", "ST_facets00601_p.xml");
    }
}
