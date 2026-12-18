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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.SType.ST_facets.ST_facets00604;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/SType/ST_facets/ST_facets00604/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#Simple_Type_Definitions">Simple_Type_Definitions</a>
 */
public class ST_facets00604Test extends MultiSchemaTestSupport {

    public ST_facets00604Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.stype.st_facets.st_facets00604");
    }

    /**
     * Enumeration values contain lower case and upper case letters and non-letter characters. (valid schema)
     *
     * <p>Declare a simple type based on NCName and restricted with several enumeration values that contain lower case and
     * upper case letters and non-letter characters: "aaaa", "bbbB", "ccCc", "ddDD", "eEee", "fFfF", "pPPp", "gGGG",
     * "Hhhh", "IiiI", "JjJj", "KkKK", "LLll", "MMmM", "NNNn", "OOOO", "bbb0", "cc0c", "dd00", "e0ee", "f0f0", "p00p",
     * "g000", "bbb_", "cc_c", "dd__", "e_ee", "f_f_", "p__p", "g___", "H111", "I11I", "J1J1", "K1KK", "LL11", "MM1M",
     * "NNN1", "H---", "I--I", "J-J-", "K-KK", "LL--", "MM-M", "NNN-". The document uses each of the values.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void st_facets00604() throws Exception {
        checkSignature("ST_facets00604.xsd");
    }

    /**
     * Legacy test case: ST_facets00604_p
     */
    @Test
    @Tag("positive")
    public void st_facets00604_document() throws Exception {
        validDocument("ST_facets00604.xsd", "ST_facets00604_p.xml", "st_facets00604-ST_facets00604_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void st_facets00604_validationCheck() throws Exception {
        validationCheck("ST_facets00604.xsd", "ST_facets00604_p.xml");
    }
}
