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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.QName;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/QName/jaxb}.
 */
public class QNameTest extends MultiSchemaTestSupport {

    public QNameTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.qname");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo:fo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_enumeration001_1368() throws Exception {
        checkSignature("QName_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo:fo and document value=foo:fo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_enumeration002_1369() throws Exception {
        checkSignature("QName_enumeration002.xsd");
    }

    /**
     * Legacy test case: QName_enumeration002_1369.v
     */
    @Test
    @Tag("positive")
    public void QName_enumeration002_1369_document() throws Exception {
        validDocument("QName_enumeration002.xsd",
                "QName_enumeration002.xml", "qname_enumeration002_1369-QName_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName_enumeration002_1369_validationCheck() throws Exception {
        validationCheck("QName_enumeration002.xsd", "QName_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo:fo foo:foo123 foo:fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_enumeration003_1370() throws Exception {
        checkSignature("QName_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo:fo foo:foo123 foo:fu1 and document value=foo:fo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_enumeration004_1371() throws Exception {
        checkSignature("QName_enumeration004.xsd");
    }

    /**
     * Legacy test case: QName_enumeration004_1371.v
     */
    @Test
    @Tag("positive")
    public void QName_enumeration004_1371_document() throws Exception {
        validDocument("QName_enumeration004.xsd",
                "QName_enumeration004.xml", "qname_enumeration004_1371-QName_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName_enumeration004_1371_validationCheck() throws Exception {
        validationCheck("QName_enumeration004.xsd", "QName_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_length001_1357() throws Exception {
        checkSignature("QName_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_length002_1358() throws Exception {
        checkSignature("QName_length002.xsd");
    }

    /**
     * Legacy test case: QName_length002_1358.v
     */
    @Test
    @Tag("positive")
    public void QName_length002_1358_document() throws Exception {
        validDocument("QName_length002.xsd", "QName_length002.xml", "qname_length002_1358-QName_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName_length002_1358_validationCheck() throws Exception {
        validationCheck("QName_length002.xsd", "QName_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_length003_1359() throws Exception {
        checkSignature("QName_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_maxLength001_1364() throws Exception {
        checkSignature("QName_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_maxLength002_1365() throws Exception {
        checkSignature("QName_maxLength002.xsd");
    }

    /**
     * Legacy test case: QName_maxLength002_1365.v
     */
    @Test
    @Tag("positive")
    public void QName_maxLength002_1365_document() throws Exception {
        validDocument("QName_maxLength002.xsd",
                "QName_maxLength002.xml", "qname_maxlength002_1365-QName_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName_maxLength002_1365_validationCheck() throws Exception {
        validationCheck("QName_maxLength002.xsd", "QName_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_maxLength003_1366() throws Exception {
        checkSignature("QName_maxLength003.xsd");
    }

    /**
     * Legacy test case: QName_maxLength003_1366.v
     */
    @Test
    @Tag("positive")
    public void QName_maxLength003_1366_document() throws Exception {
        validDocument("QName_maxLength003.xsd",
                "QName_maxLength003.xml", "qname_maxlength003_1366-QName_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName_maxLength003_1366_validationCheck() throws Exception {
        validationCheck("QName_maxLength003.xsd", "QName_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_minLength001_1360() throws Exception {
        checkSignature("QName_minLength001.xsd");
    }

    /**
     * Legacy test case: QName_minLength001_1360.v
     */
    @Test
    @Tag("positive")
    public void QName_minLength001_1360_document() throws Exception {
        validDocument("QName_minLength001.xsd",
                "QName_minLength001.xml", "qname_minlength001_1360-QName_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName_minLength001_1360_validationCheck() throws Exception {
        validationCheck("QName_minLength001.xsd", "QName_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=5 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_minLength002_1361() throws Exception {
        checkSignature("QName_minLength002.xsd");
    }

    /**
     * Legacy test case: QName_minLength002_1361.v
     */
    @Test
    @Tag("positive")
    public void QName_minLength002_1361_document() throws Exception {
        validDocument("QName_minLength002.xsd",
                "QName_minLength002.xml", "qname_minlength002_1361-QName_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName_minLength002_1361_validationCheck() throws Exception {
        validationCheck("QName_minLength002.xsd", "QName_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=6 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_minLength003_1362() throws Exception {
        checkSignature("QName_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_minLength004_1363() throws Exception {
        checkSignature("QName_minLength004.xsd");
    }

    /**
     * Legacy test case: QName_minLength004_1363.v
     */
    @Test
    @Tag("positive")
    public void QName_minLength004_1363_document() throws Exception {
        validDocument("QName_minLength004.xsd",
                "QName_minLength004.xml", "qname_minlength004_1363-QName_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName_minLength004_1363_validationCheck() throws Exception {
        validationCheck("QName_minLength004.xsd", "QName_minLength004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=pattern and value=[a-z]{3} and document value=abc
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void QName_pattern001_1367() throws Exception {
        checkSignature("QName_pattern001.xsd");
    }

    /**
     * Legacy test case: QName_pattern001_1367.v
     */
    @Test
    @Tag("positive")
    public void QName_pattern001_1367_document() throws Exception {
        validDocument("QName_pattern001.xsd", "QName_pattern001.xml", "qname_pattern001_1367-QName_pattern001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void QName_pattern001_1367_validationCheck() throws Exception {
        validationCheck("QName_pattern001.xsd", "QName_pattern001.xml");
    }
}
