/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.integer;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/integer/jaxb}.
 */
public class IntegerTest extends MultiSchemaTestSupport {

    public IntegerTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.integer");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=123 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_enumeration001_1538() throws Exception {
        checkSignature("integer_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=123 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_enumeration002_1539() throws Exception {
        checkSignature("integer_enumeration002.xsd");
    }

    /**
     * Legacy test case: integer_enumeration002_1539.v
     */
    @Test
    @Tag("positive")
    public void integer_enumeration002_1539_document() throws Exception {
        validDocument("integer_enumeration002.xsd",
                "integer_enumeration002.xml", "integer_enumeration002_1539-integer_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_enumeration002_1539_validationCheck() throws Exception {
        validationCheck("integer_enumeration002.xsd", "integer_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=123 456 789 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_enumeration003_1540() throws Exception {
        checkSignature("integer_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=123 456 789 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_enumeration004_1541() throws Exception {
        checkSignature("integer_enumeration004.xsd");
    }

    /**
     * Legacy test case: integer_enumeration004_1541.v
     */
    @Test
    @Tag("positive")
    public void integer_enumeration004_1541_document() throws Exception {
        validDocument("integer_enumeration004.xsd",
                "integer_enumeration004.xml", "integer_enumeration004_1541-integer_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_enumeration004_1541_validationCheck() throws Exception {
        validationCheck("integer_enumeration004.xsd", "integer_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_maxExclusive001_1545() throws Exception {
        checkSignature("integer_maxExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_maxExclusive002_1546() throws Exception {
        checkSignature("integer_maxExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxExclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_maxExclusive003_1547() throws Exception {
        checkSignature("integer_maxExclusive003.xsd");
    }

    /**
     * Legacy test case: integer_maxExclusive003_1547.v
     */
    @Test
    @Tag("positive")
    public void integer_maxExclusive003_1547_document() throws Exception {
        validDocument("integer_maxExclusive003.xsd",
                "integer_maxExclusive003.xml", "integer_maxexclusive003_1547-integer_maxExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_maxExclusive003_1547_validationCheck() throws Exception {
        validationCheck("integer_maxExclusive003.xsd", "integer_maxExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_maxInclusive001_1542() throws Exception {
        checkSignature("integer_maxInclusive001.xsd");
    }

    /**
     * Legacy test case: integer_maxInclusive001_1542.v
     */
    @Test
    @Tag("positive")
    public void integer_maxInclusive001_1542_document() throws Exception {
        validDocument("integer_maxInclusive001.xsd",
                "integer_maxInclusive001.xml", "integer_maxinclusive001_1542-integer_maxInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_maxInclusive001_1542_validationCheck() throws Exception {
        validationCheck("integer_maxInclusive001.xsd", "integer_maxInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_maxInclusive002_1543() throws Exception {
        checkSignature("integer_maxInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxInclusive and value=7 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_maxInclusive003_1544() throws Exception {
        checkSignature("integer_maxInclusive003.xsd");
    }

    /**
     * Legacy test case: integer_maxInclusive003_1544.v
     */
    @Test
    @Tag("positive")
    public void integer_maxInclusive003_1544_document() throws Exception {
        validDocument("integer_maxInclusive003.xsd",
                "integer_maxInclusive003.xml", "integer_maxinclusive003_1544-integer_maxInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_maxInclusive003_1544_validationCheck() throws Exception {
        validationCheck("integer_maxInclusive003.xsd", "integer_maxInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minExclusive001_1553() throws Exception {
        checkSignature("integer_minExclusive001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minExclusive002_1554() throws Exception {
        checkSignature("integer_minExclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minExclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minExclusive003_1555() throws Exception {
        checkSignature("integer_minExclusive003.xsd");
    }

    /**
     * Legacy test case: integer_minExclusive003_1555.v
     */
    @Test
    @Tag("positive")
    public void integer_minExclusive003_1555_document() throws Exception {
        validDocument("integer_minExclusive003.xsd",
                "integer_minExclusive003.xml", "integer_minexclusive003_1555-integer_minExclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_minExclusive003_1555_validationCheck() throws Exception {
        validationCheck("integer_minExclusive003.xsd", "integer_minExclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minExclusive004_1556() throws Exception {
        checkSignature("integer_minExclusive004.xsd");
    }

    /**
     * Legacy test case: integer_minExclusive004_1556.v
     */
    @Test
    @Tag("positive")
    public void integer_minExclusive004_1556_document() throws Exception {
        validDocument("integer_minExclusive004.xsd",
                "integer_minExclusive004.xml", "integer_minexclusive004_1556-integer_minExclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_minExclusive004_1556_validationCheck() throws Exception {
        validationCheck("integer_minExclusive004.xsd", "integer_minExclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minExclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minExclusive005_1557() throws Exception {
        checkSignature("integer_minExclusive005.xsd");
    }

    /**
     * Legacy test case: integer_minExclusive005_1557.v
     */
    @Test
    @Tag("positive")
    public void integer_minExclusive005_1557_document() throws Exception {
        validDocument("integer_minExclusive005.xsd",
                "integer_minExclusive005.xml", "integer_minexclusive005_1557-integer_minExclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_minExclusive005_1557_validationCheck() throws Exception {
        validationCheck("integer_minExclusive005.xsd", "integer_minExclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minInclusive001_1548() throws Exception {
        checkSignature("integer_minInclusive001.xsd");
    }

    /**
     * Legacy test case: integer_minInclusive001_1548.v
     */
    @Test
    @Tag("positive")
    public void integer_minInclusive001_1548_document() throws Exception {
        validDocument("integer_minInclusive001.xsd",
                "integer_minInclusive001.xml", "integer_mininclusive001_1548-integer_minInclusive001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_minInclusive001_1548_validationCheck() throws Exception {
        validationCheck("integer_minInclusive001.xsd", "integer_minInclusive001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=5 and document value=1
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minInclusive002_1549() throws Exception {
        checkSignature("integer_minInclusive002.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=minInclusive and value=1 and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minInclusive003_1550() throws Exception {
        checkSignature("integer_minInclusive003.xsd");
    }

    /**
     * Legacy test case: integer_minInclusive003_1550.v
     */
    @Test
    @Tag("positive")
    public void integer_minInclusive003_1550_document() throws Exception {
        validDocument("integer_minInclusive003.xsd",
                "integer_minInclusive003.xml", "integer_mininclusive003_1550-integer_minInclusive003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_minInclusive003_1550_validationCheck() throws Exception {
        validationCheck("integer_minInclusive003.xsd", "integer_minInclusive003.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxInclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minInclusive004_1551() throws Exception {
        checkSignature("integer_minInclusive004.xsd");
    }

    /**
     * Legacy test case: integer_minInclusive004_1551.v
     */
    @Test
    @Tag("positive")
    public void integer_minInclusive004_1551_document() throws Exception {
        validDocument("integer_minInclusive004.xsd",
                "integer_minInclusive004.xml", "integer_mininclusive004_1551-integer_minInclusive004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_minInclusive004_1551_validationCheck() throws Exception {
        validationCheck("integer_minInclusive004.xsd", "integer_minInclusive004.xml");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minInclusive and value=1 and facet=maxExclusive and value=7) and document
     * value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_minInclusive005_1552() throws Exception {
        checkSignature("integer_minInclusive005.xsd");
    }

    /**
     * Legacy test case: integer_minInclusive005_1552.v
     */
    @Test
    @Tag("positive")
    public void integer_minInclusive005_1552_document() throws Exception {
        validDocument("integer_minInclusive005.xsd",
                "integer_minInclusive005.xml", "integer_mininclusive005_1552-integer_minInclusive005.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_minInclusive005_1552_validationCheck() throws Exception {
        validationCheck("integer_minInclusive005.xsd", "integer_minInclusive005.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=\p{Nd}{1,3} and document value=5
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_pattern001_1537() throws Exception {
        checkSignature("integer_pattern001.xsd");
    }

    /**
     * Legacy test case: integer_pattern001_1537.v
     */
    @Test
    @Tag("positive")
    public void integer_pattern001_1537_document() throws Exception {
        validDocument("integer_pattern001.xsd",
                "integer_pattern001.xml", "integer_pattern001_1537-integer_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_pattern001_1537_validationCheck() throws Exception {
        validationCheck("integer_pattern001.xsd", "integer_pattern001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=2 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_totalDigits001_1558() throws Exception {
        checkSignature("integer_totalDigits001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=3 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_totalDigits002_1559() throws Exception {
        checkSignature("integer_totalDigits002.xsd");
    }

    /**
     * Legacy test case: integer_totalDigits002_1559.v
     */
    @Test
    @Tag("positive")
    public void integer_totalDigits002_1559_document() throws Exception {
        validDocument("integer_totalDigits002.xsd",
                "integer_totalDigits002.xml", "integer_totaldigits002_1559-integer_totalDigits002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_totalDigits002_1559_validationCheck() throws Exception {
        validationCheck("integer_totalDigits002.xsd", "integer_totalDigits002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=totalDigits and value=4 and document value=123
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void integer_totalDigits003_1560() throws Exception {
        checkSignature("integer_totalDigits003.xsd");
    }

    /**
     * Legacy test case: integer_totalDigits003_1560.v
     */
    @Test
    @Tag("positive")
    public void integer_totalDigits003_1560_document() throws Exception {
        validDocument("integer_totalDigits003.xsd",
                "integer_totalDigits003.xml", "integer_totaldigits003_1560-integer_totalDigits003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void integer_totalDigits003_1560_validationCheck() throws Exception {
        validationCheck("integer_totalDigits003.xsd", "integer_totalDigits003.xml");
    }
}
