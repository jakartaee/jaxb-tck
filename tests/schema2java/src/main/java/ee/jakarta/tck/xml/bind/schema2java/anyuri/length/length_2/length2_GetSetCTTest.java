/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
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

package ee.jakarta.tck.xml.bind.schema2java.anyuri.length.length_2;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * length2 GetSet Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the length-2.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines an anyURI restricted SimpleType with length value 48.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/anyURI/length/length-2_GetSet.test.xml}.
 */
@Tag("positive")
public class length2_GetSetCTTest extends GeneratedCodeTestSupport {

    public length2_GetSetCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.anyuri.length.length_2", "length-2.xsd", "length-2.xsd");
    }

    JAXBElement<String> elemObj;

    /**
     * NIST XML anyURI length-2.xsd, unmarshalled content tree GetSet test
     *
     * The test unmarshalls length-2-1.xml, length-2-2.xml, length-2-3.xml,
     * length-2-4.xml, length-2-5.xml documents which specify
     * the values
     * "ftp://ftp.securityfordisseminateusestoperva.edu/",
     * "mailto:applicationsbusi&#64;personalandtheXMLfor.gov",
     * "ftp://availableandtopervasivetheNISTSunsyst.org/",
     * "ftp://ftp.matchandofverticaltestingNSRLandc.edu/",
     * "http://requestingoftestingmeasurementtheane.edu/"
     * for the anyURI restricted SimpleType NISTSchema-anyURI-length-2 element and
     * expects that elemObj.getValue() returns appropriate String, then
     * invokes elemObj.setValue(String), elemObj.getValue() should return set value.
     *
     * <p>Legacy test case: GetSet001
     */
    @Test
    public void GetSet001() throws Exception {
        String[] xmlDocNames = {
            "length-2-1.xml", "length-2-2.xml", "length-2-3.xml",
            "length-2-4.xml", "length-2-5.xml"
        };
        String [] initialValues = {
            "ftp://ftp.securityfordisseminateusestoperva.edu/",
            "mailto:applicationsbusi@personalandtheXMLfor.gov",
            "ftp://availableandtopervasivetheNISTSunsyst.org/",
            "ftp://ftp.matchandofverticaltestingNSRLandc.edu/",
            "http://requestingoftestingmeasurementtheane.edu/"
        };
        String [] setValues = {
            "ftp://ftp.foo.foo/fo/foo/foo/foo/foo/foo/foo/foo",
            "foo.foo/fo/foo/foo/foo/foo/foo/foo/foo/foo/fooo/",
            "ftp://ftp.securityfordisseminateusestoperva.edu/",
            "mailto:applicationsbusi@personalandtheXMLfor.gov",
            "ftp://availableandtopervasivetheNISTSunsyst.org/",
        };
        for (int i = 0; i < xmlDocNames.length; ++i){
            JAXBElement<String> elemObj = (JAXBElement<String>)unmarshal(xmlDocNames[i]);
            if (!elemObj.getValue().equals(initialValues[i])){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.getValue() != " + initialValues[i]);
            }
            elemObj.setValue(setValues[i]);
            if (!elemObj.getValue().equals(setValues[i])){
                throw new AssertionFailedError("used XML document: " + xmlDocNames[i] + ", elemObj.setValue(" + setValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + setValues[i]);
            }
        }
    }

    /**
     * NIST XML anyURI length-2.xsd GetSet test for dynamically created content tree
     *
     * The test creates an instance of anyURI restricted SimpleType NISTSchema-anyURI-length-2 type
     * with the values
     * "ftp://ftp.securityfordisseminateusestoperva.edu",
     * "mailto:applicationsbusi&#64;personalandtheXMLfor.gov",
     * "ftp://availableandtopervasivetheNISTSunsyst.org",
     * "ftp://ftp.matchandofverticaltestingNSRLandc.edu",
     * "http://requestingoftestingmeasurementtheane.edu"
     * and expects that
     * elemObj.getValue() returns specified values, then invokes elemObj.setValue(String) with
     * various values, elemObj.getValue() should return set values.
     *
     * <p>Legacy test case: GetSet002
     */
    @Test
    public void GetSet002() throws Exception {
        String [] initialValues = {
            "ftp://ftp.securityfordisseminateusestoperva.edu",
            "mailto:applicationsbusi@personalandtheXMLfor.gov",
            "ftp://availableandtopervasivetheNISTSunsyst.org",
            "ftp://ftp.matchandofverticaltestingNSRLandc.edu",
            "http://requestingoftestingmeasurementtheane.edu"
        };
        String [] setValues = {
            "ftp://ftp.foo.foo/fo/foo/foo/foo/foo/foo/foo-oo",
            "foo.foo/fo/foo/foo/foo/foo/foo/foo/foo/foo/fooo",
            "ftp://ftp.securityfordisseminateusestoperva.edu",
            "mailto:applicationsbusi@personalandtheXMLfor.gov",
            "ftp://availableandtopervasivetheNISTSunsyst.org",
        };
        for (int i = 0; i < initialValues.length; ++i){

                elemObj = (JAXBElement<String>)(new ObjectFactory()).createNISTSchemaAnyURILength2(initialValues[i]);

            if (!elemObj.getValue().equals(initialValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<String>, elemObj.getValue() != " + initialValues[i]);
            }
            elemObj.setValue(setValues[i]);
            if (!elemObj.getValue().equals(setValues[i])){
                throw new AssertionFailedError("dynamically created JAXBElement<String>, elemObj.setValue(" + setValues[i] + 
                    ") invoked, " + "elemObj.getValue() != " + setValues[i]);
            }
        }
    }

    /**
     * Validation check of length-2-1.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_1() throws Exception {
        validationCheck("length-2-1.xml");
    }

    /**
     * Validation check of length-2-2.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_2() throws Exception {
        validationCheck("length-2-2.xml");
    }

    /**
     * Validation check of length-2-3.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_3() throws Exception {
        validationCheck("length-2-3.xml");
    }

    /**
     * Validation check of length-2-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_4() throws Exception {
        validationCheck("length-2-4.xml");
    }

    /**
     * Validation check of length-2-5.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_length_2_5() throws Exception {
        validationCheck("length-2-5.xml");
    }
}
