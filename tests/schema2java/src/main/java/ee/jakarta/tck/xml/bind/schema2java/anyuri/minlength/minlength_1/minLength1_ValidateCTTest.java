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

package ee.jakarta.tck.xml.bind.schema2java.anyuri.minlength.minlength_1;

import jakarta.xml.bind.*;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.opentest4j.AssertionFailedError;

import ee.jakarta.tck.xml.bind.commons.GeneratedCodeTestSupport;

/**
 * minLength1 Validate Tree Content tests
 *
 * The tests for validating the content of changed trees got by unmarshalling
 * of the minLength-1.xsd based XML documents or created dynamically
 * via ObjectFactory.
 * The schema defines an anyURI restricted SimpleType with minLength value 11.
 * Various XML documents specify various values in the element.
 *
 * <p>Migrated from {@code tests/schema2java/nisttest/anyURI/minLength/minLength-1_Validate.test.xml}.
 */
@Tag("positive")
public class minLength1_ValidateCTTest extends GeneratedCodeTestSupport {

    public minLength1_ValidateCTTest() {
        super("ee.jakarta.tck.xml.bind.schema2java.anyuri.minlength.minlength_1", "minLength-1.xsd", "minLength-1.xsd");
    }

    final String[] validValues = {
        "ftp://x.gov/",
        "ftp://ftp.networkingint.gov/",
        "mailto:thosebas@withbyofinformationXSLthi.gov",
        "gopher://wirelesscreatedbothincludesmatcharoundindustryco.org/",
        "mailto:metrologya@improvedmechanismcomputingprocessWithinErrorsimagestheref.com"
    };

    final String[] invalidValues = {
        "",
        "ftp://x.g/",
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
     * NIST XML anyURI minLength-1.xsd, validate unmarshalled then legally changed content tree
     *
     * The test unmarshalls minLength-1-4.xml document, sets
     * valid values
     *         "ftp://x.gov/",
     *         "ftp://ftp.networkingint.gov/",
     *         "mailto:thosebas&#64;withbyofinformationXSLthi.gov",
     *         "gopher://wirelesscreatedbothincludesmatcharoundindustryco.org/",
     *         "mailto:metrologya&#64;improvedmechanismcomputingprocessWithinErrorsimagestheref.com"
     * for the anyURI restricted SimpleType NISTSchema-anyURI-minLength-1 element and
     * expects validation to pass.
     *
     * <p>Legacy test case: Unmarshalled001
     */
    @Test
    public void Unmarshalled001() throws Exception {
        elemObj = (JAXBElement<String>)unmarshal("minLength-1-4.xml");
        testValid();
    }

    /**
     * NIST XML anyURI minLength-1.xsd, validate unmarshalled then illegally changed content tree
     *
     * The test unmarshalls minLength-1-4.xml document, sets the invalid values
     *         "",
     *         "ftp://x.g/",
     * for the anyURI
     * restricted SimpleType NISTSchema-anyURI-minLength-1 element and expects
     * validation to fail.
     *
     * <p>Legacy test case: Unmarshalled002
     */
    @Test
    public void Unmarshalled002() throws Exception {
        elemObj = (JAXBElement<String>)unmarshal("minLength-1-4.xml");
        testInvalid();
    }

    /**
     * NIST XML anyURI minLength-1.xsd, validate created content tree with valid content
     *
     * The test creates the anyURI restricted SimpleType NISTSchema-anyURI-minLength-1 element with
     * a valid value, sets its value to
     *         "ftp://x.gov/",
     *         "ftp://ftp.networkingint.gov/",
     *         "mailto:thosebas&#64;withbyofinformationXSLthi.gov",
     *         "gopher://wirelesscreatedbothincludesmatcharoundindustryco.org/",
     *         "mailto:metrologya&#64;improvedmechanismcomputingprocessWithinErrorsimagestheref.com"
     * and expects validation to pass.
     *
     * <p>Legacy test case: Created001
     */
    @Test
    public void Created001() throws Exception {

            elemObj = (JAXBElement<String>)(new ObjectFactory()).createNISTSchemaAnyURIMinLength1(validValues[0]);

        testValid();
    }

    /**
     * NIST XML anyURI minLength-1.xsd, validate created content tree with invalid content
     *
     * The test creates the anyURI restricted SimpleType NISTSchema-anyURI-minLength-1 element with
     * a valid value, sets its value to
     *         "",
     *         "ftp://x.g/",
     * then expects validation to fail.
     *
     * <p>Legacy test case: Created002
     */
    @Test
    public void Created002() throws Exception {

            elemObj = (JAXBElement<String>)(new ObjectFactory()).createNISTSchemaAnyURIMinLength1(validValues[0]);

        testInvalid();
    }

    /**
     * Validation check of minLength-1-4.xml: unmarshals and marshals it with the schema set.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_minLength_1_4() throws Exception {
        validationCheck("minLength-1-4.xml");
    }
}
