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

package ee.jakarta.tck.xml.bind.xmlschema.sunData.AttrDecl.AD_name.AD_name00114;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/sunData/AttrDecl/AD_name/AD_name00114/jaxb}.
 *
 * @see <a href="http://www.w3.org/TR/2001/REC-xmlschema-1-20010502/#cAttribute_Declarations">cAttribute_Declarations</a>
 */
public class AD_name00114Test extends MultiSchemaTestSupport {

    public AD_name00114Test() {
        super("ee.jakarta.tck.xml.bind.xmlschema.attrdecl.ad_name.ad_name00114");
    }

    /**
     * Attribute names contain lower case and upper case letters and non-letter characters. (valid schema)
     *
     * <p>Declare an element with several attributes of type int. Name them as follows: "aaaa", "bbbB", "ccCc", "ddDD",
     * "eEee", "fFfF", "pPPp", "gGGG", "Hhhh", "IiiI", "JjJj", "KkKK", "LLll", "MMmM", "NNNn", "OOOO", "bbb0", "cc0c",
     * "dd00", "e0ee", "f0f0", "p00p", "g000", "bbb_", "cc_c", "dd__", "e_ee", "f_f_", "p__p", "g___", "H111", "I11I",
     * "J1J1", "K1KK", "LL11", "MM1M", "NNN1", "H---", "I--I", "J-J-", "K-KK", "LL--", "MM-M", "NNN-". The document
     * AD_name00114_p.xml sets all the attributes.
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void ad_name00114() throws Exception {
        checkSignature("AD_name00114.xsd");
    }

    /**
     * Legacy test case: AD_name00114_p
     */
    @Test
    @Tag("positive")
    public void ad_name00114_document() throws Exception {
        validDocument("AD_name00114.xsd", "AD_name00114_p.xml", "ad_name00114-AD_name00114_p.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void ad_name00114_validationCheck() throws Exception {
        validationCheck("AD_name00114.xsd", "AD_name00114_p.xml");
    }
}
