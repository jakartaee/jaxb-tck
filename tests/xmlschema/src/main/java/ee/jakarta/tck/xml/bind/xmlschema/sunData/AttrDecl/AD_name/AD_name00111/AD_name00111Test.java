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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_name.AD_name00111;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_name/AD_name00111/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_name00111Test extends MultiSchemaTestSupport {

    public AD_name00111Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_name.ad_name00111");
    }

    /**
     * Attribute names contain several punctuation characters. (valid schema)
     *
     * <p>Declare an element with several attributes of type int. Name the attributes using 7 punctuation characters:
     * hyphen ('-', &#92;u002D, HYPHEN-MINUS), period ('.', &#92;u002E, FULL STOP), underscore ('_', &#92;u005F, LOW
     * LINE), dot ('.', &#92;u00B7, MIDDLE DOT), &#92;u0387, GREEK ANO TELEIA, &#92;u06DD, ARABIC END OF AYAH and
     * &#92;u06DE, ARABIC START OF RUB EL HIZB. The document AD_name00111_p.xml sets the attributes to 0, 1, 2, ..., 6
     * respectively.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00111() throws Exception {
        checkSignature("AD_name00111.xsd");
    }

    /**
     * Legacy test case: AD_name00111_p
     */
    @Test
    @Tag("positive")
    public void ad_name00111_document() throws Exception {
        validDocument("AD_name00111.xsd", "AD_name00111_p.xml", "ad_name00111-AD_name00111_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00111_validationCheck() throws Exception {
        validationCheck("AD_name00111.xsd", "AD_name00111_p.xml");
    }
}
