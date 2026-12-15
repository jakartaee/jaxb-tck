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

package javasoft.sqe.tests.api.jakarta.xml.bind.JAXBIntrospector;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.JAXBIntrospector;
import javax.xml.namespace.QName;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

import javasoft.sqe.tests.api.jakarta.xml.bind.JAXBIntrospector.binding.*;

/**
 * jakarta.xml.bind.JAXBIntrospector tests
 *
 * Compile a simple schema to create a java binding classes. Test jakarta.xml.bind.JAXBIntrospector using this context.
 *
 * <p>Tested class: {@code jakarta.xml.bind.JAXBIntrospector}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/JAXBIntrospector/JAXBIntrospector_CTTests.test.xml}.
 */
public class JAXBIntrospectorCTTest extends CTTestSupport {

    public JAXBIntrospectorCTTest() {
        super("Introspector.xsd");
    }

    /**
     * isElement(Object object) - true
     *
     * isElement(Object object) returns true if an object is JAXBElement
     *
     * <p>Assertion: isElement(Object object) returns true if an object is JAXBElement
     *
     * <p>Tested member: {@code public abstract boolean isElement(Object object)}
     *
     * <p>Legacy test case: isElement001
     */
    @Test
    public void isElement001() throws Exception {

        JAXBContext context;
        try {
            context = getJAXBContext();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Cannot create an instance of JAXBContext: "+e, e);
        }
        JAXBIntrospector introspector = context.createJAXBIntrospector();
        if(introspector == null){
            throw new AssertionFailedError("JAXBContext.createJAXBIntrospector() has returned null");
        }
        JAXBElement jaxbElement = new JAXBElement<String>(new QName("jck-jaxb-test/Introspector","element"),
                String.class,null,"value");
        boolean test = introspector.isElement(jaxbElement);
        if(!test){
            throw new AssertionFailedError("JAXBIntrospector.isElement() has returned false on passing an instance of JAXBElement as a parameter.");
        }
        return;

    }

    /**
     * isElement(Object object) - true
     *
     * isElement(Object object) returns true if an object is recognized by current JAXBContext and annotated with XmlRootElement
     *
     * <p>Assertion: isElement(Object object) returns true object is recognized by current JAXBContext and annotated with @XmlRootElement.
     *
     * <p>Tested member: {@code public abstract boolean isElement(Object object)}
     *
     * <p>Legacy test case: isElement002
     */
    @Test
    public void isElement002() throws Exception {

        JAXBContext context;
        try {
            context = JAXBContext.newInstance(Element.class);
        } catch (JAXBException e) {
            throw new AssertionFailedError("Cannot create an instance of JAXBContext: "+e, e);
        }
        JAXBIntrospector introspector = context.createJAXBIntrospector();
        if(introspector == null){
            throw new AssertionFailedError("JAXBContext.createJAXBIntrospector() has returned null");
        }
        Element element = new Element();
        boolean test = introspector.isElement(element);
        if(!test){
            throw new AssertionFailedError("JAXBIntrospector.isElement() has returned false on passing an instance of JAXBElement as a parameter.");
        }
        return;

    }

    /**
     * isElement(Object object) - false
     *
     * isElement(Object object) returns false if object is not annotated with XmlRootElement,and not an JAXBElement
     *
     * <p>Assertion: isElement(Object object) returns false if object is not annotated with XmlRootElement,and not an JAXBElement
     *
     * <p>Tested member: {@code public abstract boolean isElement(Object object)}
     *
     * <p>Legacy test case: isElement003
     */
    @Test
    public void isElement003() throws Exception {

        JAXBContext context;
        try {
            context = JAXBContext.newInstance(Element.class);
        } catch (JAXBException e) {
            throw new AssertionFailedError("Cannot create an instance of JAXBContext: "+e, e);
        }
        JAXBIntrospector introspector = context.createJAXBIntrospector();
        if(introspector == null){
            throw new AssertionFailedError("JAXBContext.createJAXBIntrospector() has returned null");
        }
        String testString = "object";
        boolean test = introspector.isElement(testString);
        if(test){
            throw new AssertionFailedError("JAXBIntrospector.isElement() has returned false on passing an java.lang.String as a parameter");
        }
        return;

    }

    /**
     * getElementName(Object object) - null
     *
     * getElementName(Object jaxbElement) returns null if object is not annotated with XmlRootElement,and not an JAXBElement
     *
     * <p>Assertion: getElementName(Object jaxbElement) returns null if object is not annotated with XmlRootElement,and not an JAXBElement
     *
     * <p>Tested member: {@code public abstract javax.xml.namespace.QName getElementName(Object jaxbElement)}
     *
     * <p>Legacy test case: getElementName001
     */
    @Test
    public void getElementName001() throws Exception {

        JAXBContext context;
        try {
            context = JAXBContext.newInstance(Element.class);
        } catch (JAXBException e) {
            throw new AssertionFailedError("Cannot create an instance of JAXBContext: "+e, e);
        }
        JAXBIntrospector introspector = context.createJAXBIntrospector();
        if(introspector == null){
            throw new AssertionFailedError("JAXBContext.createJAXBIntrospector() has returned null");
        }
        String testString = "object";
        QName qname = introspector.getElementName(testString);
        if(qname != null){
            throw new AssertionFailedError("JAXBIntrospector.getElementName() has returned non-null value on passing an java.lang.String as a parameter");
        }
        return;

    }

    /**
     * getElementName(Object object)
     *
     * Test unmarshalls a simple content tree and verifies that
     * getElementName(Object jaxbElement) returns a correct element name.
     *
     * <p>Assertion: getElementName(Object jaxbElement) returns correct element name
     *
     * <p>Tested member: {@code public abstract javax.xml.namespace.QName getElementName(Object jaxbElement)}
     *
     * <p>Legacy test case: getElementName002
     */
    @Test
    public void getElementName002() throws Exception {

        JAXBContext context;
        try {
            context = JAXBContext.newInstance(Element.class);
        } catch (JAXBException e) {
            throw new AssertionFailedError("Cannot create an instance of JAXBContext: "+e, e);
        }
        JAXBIntrospector introspector = context.createJAXBIntrospector();
        if(introspector == null){
            throw new AssertionFailedError("JAXBContext.createJAXBIntrospector() has returned null");
        }
        Object o = unmarshal("Introspector.xml");
        QName qname = introspector.getElementName(o);
        if(qname == null){
            throw new AssertionFailedError("getElementName() returns null");
        }
        if(
                !"jck-jaxb-test/Introspector".equals(qname.getNamespaceURI())||
                !"root".equals(qname.getLocalPart())
        ){
            throw new AssertionFailedError("JAXBIntrospector.getElementName() has returned invalid element name");
        }
        return;

    }

    /**
     * getValue(Object jaxbElement)
     *
     * Tests a convenience method JAXBIntrospector.getValue()
     *
     * <p>Assertion: getValue(Object jaxbElement) returns value of JAXBElement if object is an instance of JAXBElement
     * getValue(Object jaxbElement) returns an object if object is not instance of JAXBElement
     *
     * <p>Tested member: {@code public static Object getValue(Object jaxbElement)}
     *
     * <p>Legacy test case: getValue001
     */
    @Test
    public void getValue001() throws Exception {

        String value = "value";
        Object val = JAXBIntrospector.getValue(new JAXBElement<String>(new QName("jck-jaxb-test/Introspector","element"),
                String.class,null,value));
        if(!value.equals(val)){
            throw new AssertionFailedError("getValue(Object jaxbElement) does not return value of JAXBElement if object is an instance of JAXBElement");
        }

        val = JAXBIntrospector.getValue(value);
        if(!value.equals(val)){
            throw new AssertionFailedError("getValue(Object jaxbElement) does not return an object if object is not instance of JAXBElement");
        }
        return;

    }
}
