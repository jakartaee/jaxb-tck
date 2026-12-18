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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.anyURI;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/anyURI/jaxb}.
 */
public class AnyURITest extends MultiSchemaTestSupport {

    public AnyURITest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.anyuri");
    }

    /**
     * TEST :Facet Schemas for string : test that the numbers are allowed as anyURI in, any, anyAttribute, notation,
     * appinfo, documentation, schema, include, redefine, import
     */
    @Test
    @Tag("positive")
    public void anyURI_a001_1336() {
        assertCompiles("anyURI_a001.xsd");
    }

    /**
     * Legacy test case: anyURI_a001_1336.v
     */
    @Test
    @Tag("positive")
    public void anyURI_a001_1336_document() throws Exception {
        validDocument("anyURI_a001.xsd", "anyURI_a001.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_a001_1336_validationCheck() throws Exception {
        validationCheck("anyURI_a001.xsd", "anyURI_a001.xml");
    }

    /**
     * TEST :Facet Schemas for string : test that dbcs charanters are allowed as anyURI in, any, anyAttribute, notation,
     * appinfo, documentation, schema, include, redefine, import
     */
    @Test
    @Tag("positive")
    public void anyURI_a002_1337() {
        assertCompiles("anyURI_a002.xsd");
    }

    /**
     * Legacy test case: anyURI_a002_1337.v
     */
    @Test
    @Tag("positive")
    public void anyURI_a002_1337_document() throws Exception {
        validDocument("anyURI_a002.xsd", "anyURI_a002.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_a002_1337_validationCheck() throws Exception {
        validationCheck("anyURI_a002.xsd", "anyURI_a002.xml");
    }

    /**
     * TEST :Facet Schemas for string : test that uri starts or ends with a colons are invalid as anyURI using simpleType
     * enumeration of anyURI
     */
    @Test
    @Tag("positive")
    public void anyURI_a003_1338() {
        assertCompiles("anyURI_a003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test that uri with ftp:// gofer:// mailto: news: telnet: are accepted in anyURI
     */
    @Test
    @Tag("positive")
    public void anyURI_a004_1339() {
        assertCompiles("anyURI_a004.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test include/schemaLocation as anyURI type, by setting value to excluded uri
     * character '&gt;' or '"'(http://www.ietf.org/rfc/rfc2396.txt)
     */
    @Test
    @Tag("positive")
    public void anyURI_a006_1341() {
        assertCompiles("anyURI_a006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test import/schemaLocation as anyURI type, by setting value to excluded uri
     * character '&gt;' or '"'(http://www.ietf.org/rfc/rfc2396.txt)
     */
    @Test
    @Tag("positive")
    public void anyURI_a008_1343() {
        assertCompiles("anyURI_a008.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test redefine/schemaLocation as anyURI type, by setting value to excluded uri
     * character '&gt;' or '"'(http://www.ietf.org/rfc/rfc2396.txt)
     */
    @Test
    @Tag("positive")
    public void anyURI_a009_1344() {
        assertCompiles("anyURI_a009.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test appinfo/source as anyURI type, by setting value to excluded uri character
     * '&gt;' or '"'(http://www.ietf.org/rfc/rfc2396.txt)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_a012_1347() throws Exception {
        checkSignature("anyURI_a012.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test documentation/source as anyURI type, by setting value to excluded uri
     * character '&gt;' or '"'(http://www.ietf.org/rfc/rfc2396.txt)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_a013_1348() throws Exception {
        checkSignature("anyURI_a013.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test anyAttribute/namespace as anyURI type, by setting value to excluded uri
     * character '&gt;' or '"'(http://www.ietf.org/rfc/rfc2396.txt)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_a014_1349() throws Exception {
        checkSignature("anyURI_a014.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test any/namespace as anyURI type, by setting value to excluded uri character
     * '&gt;' or '"'(http://www.ietf.org/rfc/rfc2396.txt)
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_a015_1350() throws Exception {
        checkSignature("anyURI_a015.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test enumeration of anyURI type, by setting value to excluded uri character '&gt;'
     * or '"'(http://www.ietf.org/rfc/rfc2396.txt)
     */
    @Test
    @Tag("positive")
    public void anyURI_a016_1351() {
        assertCompiles("anyURI_a016.xsd");
    }

    /**
     * TEST :Facet Schemas for string : enum of anyURI: c, and instance has anyURI:c
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_b001_1352() throws Exception {
        checkSignature("anyURI_b001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : enum of anyURI: with dbcs char, and instance has valid dbcs char
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_b002_1353() throws Exception {
        checkSignature("anyURI_b002.xsd");
    }

    /**
     * Legacy test case: anyURI_b002_1353.v
     */
    @Test
    @Tag("positive")
    public void anyURI_b002_1353_document() throws Exception {
        validDocument("anyURI_b002.xsd", "anyURI_b002.xml", "anyuri_b002_1353-anyURI_b002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_b002_1353_validationCheck() throws Exception {
        validationCheck("anyURI_b002.xsd", "anyURI_b002.xml");
    }

    /**
     * TEST :Facet Schemas for string : enumeration of many anyURI: a b c d e f g h i j k l m n o p q r s t u v w x y z 1
     * 2 3 4 5 6 7 8 9 0 + - _ &#64; ! ~ ? ., instance has . &#64;
     */
    @Test
    @Tag("positive")
    public void anyURI_b004_1354() {
        assertCompiles("anyURI_b004.xsd");
    }

    /**
     * Legacy test case: anyURI_b004_1354.v
     */
    @Test
    @Tag("positive")
    public void anyURI_b004_1354_document() throws Exception {
        validDocument("anyURI_b004.xsd", "anyURI_b004.xml", null);
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_b004_1354_validationCheck() throws Exception {
        validationCheck("anyURI_b004.xsd", "anyURI_b004.xml");
    }

    /**
     * TEST :Facet Schemas for string : 2 spaces should not match one %20, enumeration of anyURI: http://a/x%20y, and
     * instance has http://a/x y
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_b005_1355() throws Exception {
        checkSignature("anyURI_b005.xsd");
    }

    /**
     * TEST :Facet Schemas for string : test with //, \\, \, /, and many combinations of \ and /
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_b006_1356() throws Exception {
        checkSignature("anyURI_b006.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_enumeration001_1332() throws Exception {
        checkSignature("anyURI_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_enumeration002_1333() throws Exception {
        checkSignature("anyURI_enumeration002.xsd");
    }

    /**
     * Legacy test case: anyURI_enumeration002_1333.v
     */
    @Test
    @Tag("positive")
    public void anyURI_enumeration002_1333_document() throws Exception {
        validDocument("anyURI_enumeration002.xsd",
                "anyURI_enumeration002.xml", "anyuri_enumeration002_1333-anyURI_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_enumeration002_1333_validationCheck() throws Exception {
        validationCheck("anyURI_enumeration002.xsd", "anyURI_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo http://www.microsoft.com
     * mailto:davebrow&#64;microsoft.com and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_enumeration003_1334() throws Exception {
        checkSignature("anyURI_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo http://www.microsoft.com
     * mailto:davebrow&#64;microsoft.com and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_enumeration004_1335() throws Exception {
        checkSignature("anyURI_enumeration004.xsd");
    }

    /**
     * Legacy test case: anyURI_enumeration004_1335.v
     */
    @Test
    @Tag("positive")
    public void anyURI_enumeration004_1335_document() throws Exception {
        validDocument("anyURI_enumeration004.xsd",
                "anyURI_enumeration004.xml", "anyuri_enumeration004_1335-anyURI_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_enumeration004_1335_validationCheck() throws Exception {
        validationCheck("anyURI_enumeration004.xsd", "anyURI_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_length001_1322() throws Exception {
        checkSignature("anyURI_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_length002_1323() throws Exception {
        checkSignature("anyURI_length002.xsd");
    }

    /**
     * Legacy test case: anyURI_length002_1323.v
     */
    @Test
    @Tag("positive")
    public void anyURI_length002_1323_document() throws Exception {
        validDocument("anyURI_length002.xsd", "anyURI_length002.xml", "anyuri_length002_1323-anyURI_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_length002_1323_validationCheck() throws Exception {
        validationCheck("anyURI_length002.xsd", "anyURI_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_length003_1324() throws Exception {
        checkSignature("anyURI_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_maxLength001_1329() throws Exception {
        checkSignature("anyURI_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_maxLength002_1330() throws Exception {
        checkSignature("anyURI_maxLength002.xsd");
    }

    /**
     * Legacy test case: anyURI_maxLength002_1330.v
     */
    @Test
    @Tag("positive")
    public void anyURI_maxLength002_1330_document() throws Exception {
        validDocument("anyURI_maxLength002.xsd",
                "anyURI_maxLength002.xml", "anyuri_maxlength002_1330-anyURI_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_maxLength002_1330_validationCheck() throws Exception {
        validationCheck("anyURI_maxLength002.xsd", "anyURI_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_maxLength003_1331() throws Exception {
        checkSignature("anyURI_maxLength003.xsd");
    }

    /**
     * Legacy test case: anyURI_maxLength003_1331.v
     */
    @Test
    @Tag("positive")
    public void anyURI_maxLength003_1331_document() throws Exception {
        validDocument("anyURI_maxLength003.xsd",
                "anyURI_maxLength003.xml", "anyuri_maxlength003_1331-anyURI_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_maxLength003_1331_validationCheck() throws Exception {
        validationCheck("anyURI_maxLength003.xsd", "anyURI_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_minLength001_1325() throws Exception {
        checkSignature("anyURI_minLength001.xsd");
    }

    /**
     * Legacy test case: anyURI_minLength001_1325.v
     */
    @Test
    @Tag("positive")
    public void anyURI_minLength001_1325_document() throws Exception {
        validDocument("anyURI_minLength001.xsd",
                "anyURI_minLength001.xml", "anyuri_minlength001_1325-anyURI_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_minLength001_1325_validationCheck() throws Exception {
        validationCheck("anyURI_minLength001.xsd", "anyURI_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_minLength002_1326() throws Exception {
        checkSignature("anyURI_minLength002.xsd");
    }

    /**
     * Legacy test case: anyURI_minLength002_1326.v
     */
    @Test
    @Tag("positive")
    public void anyURI_minLength002_1326_document() throws Exception {
        validDocument("anyURI_minLength002.xsd",
                "anyURI_minLength002.xml", "anyuri_minlength002_1326-anyURI_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_minLength002_1326_validationCheck() throws Exception {
        validationCheck("anyURI_minLength002.xsd", "anyURI_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_minLength003_1327() throws Exception {
        checkSignature("anyURI_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void anyURI_minLength004_1328() throws Exception {
        checkSignature("anyURI_minLength004.xsd");
    }

    /**
     * Legacy test case: anyURI_minLength004_1328.v
     */
    @Test
    @Tag("positive")
    public void anyURI_minLength004_1328_document() throws Exception {
        validDocument("anyURI_minLength004.xsd",
                "anyURI_minLength004.xml", "anyuri_minlength004_1328-anyURI_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void anyURI_minLength004_1328_validationCheck() throws Exception {
        validationCheck("anyURI_minLength004.xsd", "anyURI_minLength004.xml");
    }
}
