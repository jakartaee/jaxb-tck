/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2020 Oracle and/or its affiliates. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

package javasoft.sqe.tests.api.jakarta.xml.bind.util.JAXBResult;

import jakarta.xml.bind.util.JAXBResult;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.Marshaller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

/**
 * JAXBResult tests
 *
 * Test descriptions and specifications for JAXBResult tests.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/util/JAXBResult/CtorGet.test.xml}.
 */
public class CtorGetCTTest extends CTTestSupport {

    public CtorGetCTTest() {
        super("enumeration-1-result.xsd");
    }

    /**
     * Constructor test
     *
     * The test checks that JAXBResult(JAXBContext context) with valid context throws
     * no exceptions.
     *
     * <p>Legacy test case: CtorGet001
     */
    @Test
    public void CtorGet001() throws Exception {
        JAXBContext jc = null;
        try {
            jc = getJAXBContext();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create a valid context");
        }
        try {
            new JAXBResult(jc);
        } catch (JAXBException je){
            throw new AssertionFailedError("JAXBResult(context) with valid JAXBContext throws JAXBException");
        }
        return;


    }

    /**
     * Constructor test
     *
     * The test checks that getResult() throws IllegalStateException if the method is called
     * before an object is unmarshalled. JAXBResult(JAXBContext) constructor is used.
     *
     * <p>Legacy test case: CtorGet002
     */
    @Test
    public void CtorGet002() throws Exception {
        JAXBContext jc = null;
        JAXBResult res = null;

        try {
            jc = getJAXBContext();
            res = new JAXBResult(jc);
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            res.getResult();
        } catch (JAXBException je){
            throw new AssertionFailedError("new JAXBResult(JAXBContext).getResult() throws JAXBException");
        } catch (IllegalStateException ise){
            return;
        }
        throw new AssertionFailedError("new JAXBResult(JAXBContext).getResult() does not throw IllegalStateException");


    }

    /**
     * Constructor test
     *
     * The test checks that JAXBResult((JAXBContext)null) throws JAXBException.
     *
     * <p>Legacy test case: CtorGet003
     */
    @Test
    public void CtorGet003() throws Exception {
        try {
            new JAXBResult((JAXBContext)null);
        } catch (JAXBException je){
            return;
        }
        throw new AssertionFailedError("JAXBResult((JAXBContext)null) throws no exceptions");


    }

    /**
     * Constructor test
     *
     * The test checks that JAXBResult(Unmarshaller unmarshaller) with valid unmarshaller throws
     * no exceptions.
     *
     * <p>Legacy test case: CtorGet004
     */
    @Test
    public void CtorGet004() throws Exception {
        JAXBContext jc = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
            new JAXBResult(um);
            return;
        } catch (JAXBException je){
            throw new AssertionFailedError("JAXBException: unable to create valid context or unmarshaller");
        }


    }

    /**
     * Constructor test
     *
     * The test checks that JAXBResult((Unmarshaller)null) throws JAXBException.
     *
     * <p>Legacy test case: CtorGet005
     */
    @Test
    public void CtorGet005() throws Exception {
        try {
            new JAXBResult((Unmarshaller)null);
        } catch (JAXBException je){
            return;
        }
        throw new AssertionFailedError("JAXBResult((Unmarshaller)null) throws no exceptions");


    }

    /**
     * Constructor test
     *
     * The test checks that getResult() throws IllegalStateException if the method is
     * called before an object is unmarshalled. JAXBResult(Unmarshaller) constructor is used.
     *
     * <p>Legacy test case: CtorGet006
     */
    @Test
    public void CtorGet006() throws Exception {
        JAXBContext jc = null;
        Unmarshaller um = null;
        JAXBResult res = null;

        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
            res = new JAXBResult(um);
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            res.getResult();
        } catch (JAXBException je){
            throw new AssertionFailedError("new JAXBResult(Unmarshaller).getResult() throws JAXBException");
        } catch (IllegalStateException ise){
            return;
        }
        throw new AssertionFailedError("new JAXBResult(Unmarshaller).getResult() does not throw IllegalStateException");


    }

    /**
     * Constructor test
     *
     * The test checks that getResult() returns the unmarshalled object created by the transformation -
     * non-null object. Resulted object is equal to the original.
     *
     * <p>Legacy test case: CtorGet007
     */
    @Test
    public void CtorGet007() throws Exception {
        JAXBContext jc = null;
        Unmarshaller um = null;
        Marshaller m = null;
        JAXBResult res = null;
        Object obj = null;
        Object objRes = null;

        obj = unmarshal("enumeration-1-result.xml");
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
             m = jc.createMarshaller();
            res = new JAXBResult(um);
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or marshaller or unmarshaller object");
        }

        try {
            m.marshal(obj, res);
        } catch (JAXBException je){
            throw new AssertionFailedError("JAXBException: unable to marshal valid object into JAXBResult");
        }
        try {
            if ((objRes = res.getResult()) == null){
                throw new AssertionFailedError("after marshalling of valid object into JAXBResult, getResult() returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("after successfull unmarshalling JAXBResult.getResult() throws JAXBException");
        }
        if (!((JAXBElement<Long>)obj).getValue().equals(((JAXBElement<Long>)objRes).getValue())){
            throw new AssertionFailedError("transformation result object is not equivalent to the original");
        }
        try {
            if ((objRes = res.getResult()) == null){
                throw new AssertionFailedError("after marshalling of valid object into JAXBResult, second call to getResult() returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("after successfull unmarshalling second call to JAXBResult.getResult() throws JAXBException");
        }
        return;


    }

    /**
     * Validation check for {@code enumeration-1-result.xml}: unmarshals the document with the
     * test's schema set on the {@code Unmarshaller} and marshals the result with the schema set on
     * the {@code Marshaller}.
     *
     * <p>Replaces the {@code JAXBValidationCheckerTest} runs that the JavaTest build generated for
     * this document. An implementation without this optional validation leaves it out by its tag.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_1_result() throws Exception {
        validationCheck("enumeration-1-result.xml");
    }
}
