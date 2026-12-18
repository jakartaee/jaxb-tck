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

package ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.Facets.IDREFS;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import ee.jakarta.tck.xml.bind.commons.MultiSchemaTestSupport;

/**
 * Migrated from the test descriptions in {@code xml_schema/tests/xml_schema/msData/datatypes/Facets/IDREFS/jaxb}.
 */
public class IDREFSTest extends MultiSchemaTestSupport {

    public IDREFSTest() {
        super("ee.jakarta.tck.xml.bind.xmlschema.datatypes.facets.idrefs");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_enumeration001_1442() throws Exception {
        checkSignature("IDREFS_enumeration001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_enumeration002_1443() throws Exception {
        checkSignature("IDREFS_enumeration002.xsd");
    }

    /**
     * Legacy test case: IDREFS_enumeration002_1443.v
     */
    @Test
    @Tag("positive")
    public void IDREFS_enumeration002_1443_document() throws Exception {
        validDocument("IDREFS_enumeration002.xsd",
                "IDREFS_enumeration002.xml", "idrefs_enumeration002_1443-IDREFS_enumeration002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREFS_enumeration002_1443_validationCheck() throws Exception {
        validationCheck("IDREFS_enumeration002.xsd", "IDREFS_enumeration002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_enumeration003_1444() throws Exception {
        checkSignature("IDREFS_enumeration003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=enumeration and value=foo foo123 fu1 and document value=foo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_enumeration004_1445() throws Exception {
        checkSignature("IDREFS_enumeration004.xsd");
    }

    /**
     * Legacy test case: IDREFS_enumeration004_1445.v
     */
    @Test
    @Tag("positive")
    public void IDREFS_enumeration004_1445_document() throws Exception {
        validDocument("IDREFS_enumeration004.xsd",
                "IDREFS_enumeration004.xml", "idrefs_enumeration004_1445-IDREFS_enumeration004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREFS_enumeration004_1445_validationCheck() throws Exception {
        validationCheck("IDREFS_enumeration004.xsd", "IDREFS_enumeration004.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=4 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_length001_1432() throws Exception {
        checkSignature("IDREFS_length001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=2 and document value="foofo more"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_length002_1433() throws Exception {
        checkSignature("IDREFS_length002.xsd");
    }

    /**
     * Legacy test case: IDREFS_length002_1433.v
     */
    @Test
    @Tag("positive")
    public void IDREFS_length002_1433_document() throws Exception {
        validDocument("IDREFS_length002.xsd", "IDREFS_length002.xml", "idrefs_length002_1433-IDREFS_length002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREFS_length002_1433_validationCheck() throws Exception {
        validationCheck("IDREFS_length002.xsd", "IDREFS_length002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=length and value=1 and document value="foofo more"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_length003_1434() throws Exception {
        checkSignature("IDREFS_length003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=2 and document value="foofo more"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_maxLength001_1439() throws Exception {
        checkSignature("IDREFS_maxLength001.xsd");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=1 and document value=more
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_maxLength002_1440() throws Exception {
        checkSignature("IDREFS_maxLength002.xsd");
    }

    /**
     * Legacy test case: IDREFS_maxLength002_1440.v
     */
    @Test
    @Tag("positive")
    public void IDREFS_maxLength002_1440_document() throws Exception {
        validDocument("IDREFS_maxLength002.xsd",
                "IDREFS_maxLength002.xml", "idrefs_maxlength002_1440-IDREFS_maxLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREFS_maxLength002_1440_validationCheck() throws Exception {
        validationCheck("IDREFS_maxLength002.xsd", "IDREFS_maxLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=maxLength and value=2 and document value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_maxLength003_1441() throws Exception {
        checkSignature("IDREFS_maxLength003.xsd");
    }

    /**
     * Legacy test case: IDREFS_maxLength003_1441.v
     */
    @Test
    @Tag("positive")
    public void IDREFS_maxLength003_1441_document() throws Exception {
        validDocument("IDREFS_maxLength003.xsd",
                "IDREFS_maxLength003.xml", "idrefs_maxlength003_1441-IDREFS_maxLength003.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREFS_maxLength003_1441_validationCheck() throws Exception {
        validationCheck("IDREFS_maxLength003.xsd", "IDREFS_maxLength003.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=1 and document value="foofo more"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_minLength001_1435() throws Exception {
        checkSignature("IDREFS_minLength001.xsd");
    }

    /**
     * Legacy test case: IDREFS_minLength001_1435.v
     */
    @Test
    @Tag("positive")
    public void IDREFS_minLength001_1435_document() throws Exception {
        validDocument("IDREFS_minLength001.xsd",
                "IDREFS_minLength001.xml", "idrefs_minlength001_1435-IDREFS_minLength001.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREFS_minLength001_1435_validationCheck() throws Exception {
        validationCheck("IDREFS_minLength001.xsd", "IDREFS_minLength001.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=2 and document value="more foofo"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_minLength002_1436() throws Exception {
        checkSignature("IDREFS_minLength002.xsd");
    }

    /**
     * Legacy test case: IDREFS_minLength002_1436.v
     */
    @Test
    @Tag("positive")
    public void IDREFS_minLength002_1436_document() throws Exception {
        validDocument("IDREFS_minLength002.xsd",
                "IDREFS_minLength002.xml", "idrefs_minlength002_1436-IDREFS_minLength002.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREFS_minLength002_1436_validationCheck() throws Exception {
        validationCheck("IDREFS_minLength002.xsd", "IDREFS_minLength002.xml");
    }

    /**
     * TEST :Facet Schemas for string : facet=minLength and value=3 and document value="foofo more"
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_minLength003_1437() throws Exception {
        checkSignature("IDREFS_minLength003.xsd");
    }

    /**
     * TEST :Facet Schemas for string : (facet=minLength and value=4 and facet=maxLength and value=6) and document
     * value=foofo
     */
    @Test
    @Tag("positive")
    @Tag("signature")
    public void IDREFS_minLength004_1438() throws Exception {
        checkSignature("IDREFS_minLength004.xsd");
    }

    /**
     * Legacy test case: IDREFS_minLength004_1438.v
     */
    @Test
    @Tag("positive")
    public void IDREFS_minLength004_1438_document() throws Exception {
        validDocument("IDREFS_minLength004.xsd",
                "IDREFS_minLength004.xml", "idrefs_minlength004_1438-IDREFS_minLength004.jbx");
    }

    /**
     * Unmarshals and marshals the document with the schema set.
     */
    @Test
    @Tag("positive")
    @Tag("optional-validation")
    public void IDREFS_minLength004_1438_validationCheck() throws Exception {
        validationCheck("IDREFS_minLength004.xsd", "IDREFS_minLength004.xml");
    }
}
