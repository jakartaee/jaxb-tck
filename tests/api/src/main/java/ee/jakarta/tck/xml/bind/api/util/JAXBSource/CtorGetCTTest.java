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

package javasoft.sqe.tests.api.jakarta.xml.bind.util.JAXBSource;

import jakarta.xml.bind.util.JAXBSource;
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
 * JAXBSource tests
 *
 * Test descriptions and specifications for JAXBSource tests.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/util/JAXBSource/CtorGet.test.xml}.
 */
public class CtorGetCTTest extends CTTestSupport {

    public CtorGetCTTest() {
        super("enumeration-1-source.xsd");
    }

    /**
     * Constructor test
     *
     * The test checks that JAXBSource(JAXBContext, Object) with valid arguments throws no
     * exceptions.
     *
     * <p>Legacy test case: CtorGet001
     */
    @Test
    public void CtorGet001() throws Exception {
        JAXBContext jc = null;
        Object obj = null;

        obj = unmarshal("enumeration-1-source.xml");
        try {
            jc = getJAXBContext();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create JAXBContext");
        }
        try {
            new JAXBSource(jc, obj);
        } catch (JAXBException je){
            throw new AssertionFailedError("new JAXBSource(context, obj) with valid arguments throws JAXBException");
        }
        return;

    }

    /**
     * Constructor test
     *
     * The test checks that JAXBSource(Marshaller, Object) with valid arguments throws no
     * exceptions.
     *
     * <p>Legacy test case: CtorGet002
     */
    @Test
    public void CtorGet002() throws Exception {
        JAXBContext jc = null;
        Marshaller m = null;
        Object obj = null;

        obj = unmarshal("enumeration-1-source.xml");
        try {
            jc = getJAXBContext();
             m = jc.createMarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or marshaler object");
        }
        try {
            new JAXBSource(m, obj);
        } catch (JAXBException je){
            throw new AssertionFailedError("new JAXBSource(marshaler, obj) with valid arguments throws JAXBException");
        }
        return;

    }

    /**
     * Constructor test
     *
     * The test checks that JAXBSource(JAXBContext, Object) with valid arguments throws no
     * exceptions. Transformed object is equal to the original.
     *
     * <p>Legacy test case: CtorGet003
     */
    @Test
    public void CtorGet003() throws Exception {
        JAXBContext jc = null;
        Unmarshaller um = null;
        JAXBSource src = null;
        Object obj = null;
        Object objRes = null;

        obj = unmarshal("enumeration-1-source.xml");
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaler object");
        }
        try {
            src = new JAXBSource(jc, obj);
        } catch (JAXBException je){
            throw new AssertionFailedError("new JAXBSource(context, obj) with valid arguments throws JAXBException");
        }
        try {
            objRes = um.unmarshal(src);
        } catch (JAXBException je){
            throw new AssertionFailedError("JAXBException: unable to unmarshal from valid JAXBSource");
        }
        if (!((JAXBElement<Long>)obj).getValue().equals(((JAXBElement<Long>)objRes).getValue())){
            throw new AssertionFailedError("transformation result object is not equivalent to the original");
        }
        return;

    }

    /**
     * Constructor test
     *
     * The test checks that JAXBSource(Marshaller, Object) with valid arguments throws no
     * exceptions. Transformed object is equal to the original.
     *
     * <p>Legacy test case: CtorGet004
     */
    @Test
    public void CtorGet004() throws Exception {
        JAXBContext jc = null;
        Unmarshaller um = null;
        Marshaller m = null;
        JAXBSource src = null;
        Object obj = null;
        Object objRes = null;

        obj = unmarshal("enumeration-1-source.xml");
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
             m = jc.createMarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or marshaler or unmarshaller object");
        }
        try {
            src = new JAXBSource(m, obj);
        } catch (JAXBException je){
            throw new AssertionFailedError("new JAXBSource(marshaler, obj) with valid arguments throws JAXBException");
        }
        try {
            objRes = um.unmarshal(src);
        } catch (JAXBException je){
            throw new AssertionFailedError("JAXBException: unable to unmarshal from valid JAXBSource");
        }
        if (!((JAXBElement<Long>)obj).getValue().equals(((JAXBElement<Long>)objRes).getValue())){
            throw new AssertionFailedError("transformation result object is not equivalent to the original");
        }
        return;


    }

    /**
     * The test passes wrong parameters to constructor
     *
     * <p>Legacy test case: CtorGet005
     */
    @Test
    public void CtorGet005() throws Exception {
        try {
            new JAXBSource((JAXBContext)null, unmarshal("enumeration-1-source.xml"));
        } catch (JAXBException je){
            return;
        }
        throw new AssertionFailedError("expected JAXBException was not thrown");

    }

    /**
     * The test passes wrong parameters to constructor
     *
     * <p>Legacy test case: CtorGet006
     */
    @Test
    public void CtorGet006() throws Exception {
        try {
            JAXBContext jc = getJAXBContext();
            try {
                new JAXBSource(jc, null);
            } catch (JAXBException je){
                return;
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create JAXBContext");
        }
        throw new AssertionFailedError("expected JAXBException was not thrown");

    }

    /**
     * The test passes wrong parameters to constructor
     *
     * <p>Legacy test case: CtorGet007
     */
    @Test
    public void CtorGet007() throws Exception {
        try {
            new JAXBSource((JAXBContext)null, null);
        } catch (JAXBException je){
            return;
        }
        throw new AssertionFailedError("expected JAXBException was not thrown");

    }

    /**
     * The test passes wrong parameters to constructor
     *
     * <p>Legacy test case: CtorGet005a
     */
    @Test
    public void CtorGet005a() throws Exception {
        try {
            new JAXBSource((Marshaller)null, unmarshal("enumeration-1-source.xml"));
        } catch (JAXBException je){
            return;
        }
        throw new AssertionFailedError("expected JAXBException was not thrown");

    }

    /**
     * The test passes wrong parameters to constructor
     *
     * <p>Legacy test case: CtorGet006a
     */
    @Test
    public void CtorGet006a() throws Exception {
        try {
            Marshaller mrsh = getJAXBContext().createMarshaller();
            try {
                new JAXBSource(mrsh, null);
            } catch (JAXBException je){
                return;
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or marshaler object");
        }
        throw new AssertionFailedError("expected JAXBException was not thrown");

    }

    /**
     * The test passes wrong parameters to constructor
     *
     * <p>Legacy test case: CtorGet007a
     */
    @Test
    public void CtorGet007a() throws Exception {
        try {
            new JAXBSource((Marshaller)null, null);
        } catch (JAXBException je){
            return;
        }
        throw new AssertionFailedError("expected JAXBException was not thrown");

    }

    /**
     * Validation check for {@code enumeration-1-source.xml}: unmarshals the document with the
     * test's schema set on the {@code Unmarshaller} and marshals the result with the schema set on
     * the {@code Marshaller}.
     *
     * <p>Replaces the {@code JAXBValidationCheckerTest} runs that the JavaTest build generated for
     * this document. An implementation without this optional validation leaves it out by its tag.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_enumeration_1_source() throws Exception {
        validationCheck("enumeration-1-source.xml");
    }
}
