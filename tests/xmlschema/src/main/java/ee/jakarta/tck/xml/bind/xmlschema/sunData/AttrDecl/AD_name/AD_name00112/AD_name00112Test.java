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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_name.AD_name00112;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_name/AD_name00112/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_name00112Test extends MultiSchemaTestSupport {

    public AD_name00112Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_name.ad_name00112");
    }

    /**
     * Attribute name contains 7 punctuation characters. (valid schema)
     *
     * <p>Declare an element with two attributes of type int. Name the first one using 7 punctuation characters: hyphen
     * ('-', &#92;u002D, HYPHEN-MINUS), period ('.', &#92;u002E, FULL STOP), underscore ('_', &#92;u005F, LOW LINE), dot
     * ('.', &#92;u00B7, MIDDLE DOT), &#92;u0387, GREEK ANO TELEIA, &#92;u06DD, ARABIC END OF AYAH and &#92;u06DE, ARABIC
     * START OF RUB EL HIZB. Name the second attribute with the same name except the characters described. The document
     * AD_name00112_p.xml sets the attributes to 0 and 1 respectively.
     */
    @Test
    @Tag("positive")
    public void ad_name00112() {
        assertCompiles("AD_name00112.xsd");
    }

    /**
     * Legacy test case: AD_name00112_p
     */
    @Test
    @Tag("positive")
    public void ad_name00112_document() throws Exception {
        validDocument("AD_name00112.xsd", "AD_name00112_p.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00112_validationCheck() throws Exception {
        validationCheck("AD_name00112.xsd", "AD_name00112_p.xml");
    }
}
