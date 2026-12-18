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

package ee.jakarta.tck.xml.bind.schema2java.anyuri.enumeration.enumeration_2;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * enumeration2 Validate Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the length-2.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines an anyURI restricted SimpleType with with enumeration values of
 *     "ftp://theacomputersunambiguousnextOrganizationinvolvedhardw.edu/",
 *     "http://www.canthisthanmoretomanualshavetocommercedefineTherelatedwillu.org/",
 *     "ftp://wellsignifi.edu/",
 *     "ftp://ftp.ofthetremendousandgovernmentwhoDelawareindu.com/",
 *     "gopher://offerforensicsindustryexercisemanagetoensuretolawthelawrapid.edu/",
 *     "http://www.forestablishXML.org/",
 *     "ftp://ftp.ofallofmeettheforofmakevocabularyasbethisthetohelpandthed.org/",
 *     "telnet://filesoftheapplication.org/",
 *     "gopher://definingtheofXMLte.gov/",
 *     "ftp://intoautomatingprojectinclu.edu/",
 *     "ftp://ftp.commercetheadventembeddedtoStructuredandXM.com/",
 *     "telnet://capabilitiesAfromdisplayingkeyindustrykn.com/",
 *     "ftp://ftp.andtheprintmeans.com/",
 *     "gopher://Asaddition.gov/",
 *     "http://www.gprofilesasofrecentobjectsdirectionsandwi.com/",
 *     "http://www.vend.org/",
 *     "http://AnPervasivehasconsortiums.edu/",
 *     "http://toandlanguagetoreferencesetConfo.org/".
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/anyURI/enumeration/enumeration-2_Validate.test.xml}.
 */
@Tag("positive")
public class enumeration2_ValidateCTTest extends GeneratedCodeTestSupport {

    public enumeration2_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.anyuri.enumeration.enumeration_2", "enumeration-2.xsd", "enumeration-2.xsd");
    }


    final String[] validValues = {
          "telnet://capabilitiesAfromdisplayingkeyindustrykn.com/",
          "ftp://ftp.andtheprintmeans.com/",
          "gopher://Asaddition.gov/",
          "http://www.gprofilesasofrecentobjectsdirectionsandwi.com/"
    };

    final String[] invalidValues = {
        "",
        "ftp://ftp.andtheprintmeans.org/"
    };

    JAXBElement<String> elemObj;

    void testInvalid() {
        for (int i = 0; i < invalidValues.length; ++i){

                elemObj.setValue(invalidValues[i]);
                boolean valid = isValid(elemObj);
                if (valid) {
                    throw new AssertionFailedError("" + invalidValues[i] + " is unexpectedly valid");
                }

        }
    }

    void testValid() {
        for (int i = 0; i < validValues.length; ++i){
            elemObj.setValue(validValues[i]);
            boolean valid = isValid(elemObj);
            if (!valid){
                throw new AssertionFailedError("" + validValues[i] + " is unexpectedly invalid");
            }
        }
    }

    /**
     * NIST XML anyURI enumeration-2.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls enumeration-2-4.xml document, sets
     * valid values of
     *           "telnet://capabilitiesAfromdisplayingkeyindustrykn.com/",
     *           "ftp://ftp.andtheprintmeans.com/",
     *           "gopher://Asaddition.gov/",
     *           "http://www.gprofilesasofrecentobjectsdirectionsandwi.com/"
     * for the anyURI restricted SimpleType NISTSchema-anyURI-enumeration-2 element and
     * expects validation to pass.
     *
     * <p>Legacy test case: Unmarshalled001
     */
    @Test
    public void Unmarshalled001() throws Exception {
        elemObj = (JAXBElement<String>)unmarshal("enumeration-2-4.xml");
        testValid();
    }

    /**
     * NIST XML anyURI enumeration-2.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls enumeration-2-4.xml document, sets the invalid values of
     *         "",
     *         "ftp://ftp.andtheprintmeans.org/"
     * for the anyURI
     * restricted SimpleType NISTSchema-anyURI-enumeration-2 element and expects
     * validation to fail.
     *
     * <p>Legacy test case: Unmarshalled002
     */
    @Test
    public void Unmarshalled002() throws Exception {
        elemObj = (JAXBElement<String>)unmarshal("enumeration-2-4.xml");
        testInvalid();
    }

    /**
     * NIST XML anyURI enumeration-2.xsd, validate created content tree with valid content
     *
     * The test creates the anyURI restricted SimpleType NISTSchema-anyURI-enumeration-2 element with
     * a valid value, sets its value to
     *           "telnet://capabilitiesAfromdisplayingkeyindustrykn.com/",
     *           "ftp://ftp.andtheprintmeans.com/",
     *           "gopher://Asaddition.gov/",
     *           "http://www.gprofilesasofrecentobjectsdirectionsandwi.com/"
     * and expects validation to pass.
     *
     * <p>Legacy test case: Created001
     */
    @Test
    public void Created001() throws Exception {

            elemObj = (JAXBElement<String>)(new ObjectFactory()).createNISTSchemaAnyURIEnumeration2(validValues[0]);

        testValid();
    }

    /**
     * NIST XML anyURI enumeration-2.xsd, validate created content tree with invalid content
     *
     * The test creates the anyURI restricted SimpleType NISTSchema-anyURI-enumeration-2 element with
     * a valid value, sets its value to
     *         "",
     *         "ftp://ftp.andtheprintmeans.org/"
     * then expects validation to fail.
     *
     * <p>Legacy test case: Created002
     */
    @Test
    public void Created002() throws Exception {

            elemObj = (JAXBElement<String>)(new ObjectFactory()).createNISTSchemaAnyURIEnumeration2(validValues[0]);

        testInvalid();
    }

    /**
     * Validation check of enumeration-2-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_2_4() throws Exception {
        validationCheck("enumeration-2-4.xml");
    }
}
