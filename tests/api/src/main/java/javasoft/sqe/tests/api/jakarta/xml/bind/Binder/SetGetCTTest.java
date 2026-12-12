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

package javasoft.sqe.tests.api.jakarta.xml.bind.Binder;

import java.util.Map;
import java.util.LinkedHashMap;
import jakarta.xml.bind.Binder;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import org.w3c.dom.Node;
import jakarta.xml.bind.ValidationEventHandler;
import jakarta.xml.bind.util.ValidationEventCollector;
import jakarta.xml.bind.PropertyException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Binder setXXX getXXX tests.
 *
 * Test descriptions and specifications for Binder setXXX getXXX tests.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/Binder/SetGet.test.xml}.
 */
public class SetGetCTTest extends CTTestSupport {

    public SetGetCTTest() {
        super("Binder.xsd");
    }

    public static final String[] SUPPORTED_PROPERTY_NAMES = new String[]{
            "jaxb.encoding",
            "jaxb.formatted.output",
            "jaxb.schemaLocation",
            "jaxb.noNamespaceSchemaLocation",
            "jaxb.fragment"
        };
    public static final String NOT_SUPPORTED_PROPERTY = "__!not_supported_by_jaxbimpl???";
    public static final Object[] SAMPLE_SUPPORTED_PROPERTY_VALUES = new Object[]{
            "UTF-8",
            Boolean.TRUE,
            "schema-location",
            "no-namespace-schema-location",
            Boolean.TRUE
        };

    public Binder<Node> getBinder() throws JAXBException{
        JAXBContext jaxbContext = getJAXBContext();
        return jaxbContext.createBinder();
    }


    /**
     * getEventHandler() - default
     *
     * The test checks the presence of eventHandler by default. EventHandler property of javax.xml.Binder is not null.
     *
     * <p>Legacy test case: SetGet001
     */
    @Test
    public void SetGet001() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }
        try {
            if(binder.getEventHandler() == null){
                throw new AssertionFailedError("Binder.getEventHandler() returns null");
            }
            return;
        } catch (JAXBException e) {
            throw new AssertionFailedError("Binder.getEventHandler has thrown an exception: "+e, e);
        }

    }

    /**
     * setEventHandler(ValidationEventHandler)
     *
     * The test sets validation event handler to binder and checks that
     *                 event handler property is not null.
     *
     * <p>Legacy test case: SetGet002
     */
    @Test
    public void SetGet002() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }
        ValidationEventHandler validationEventHandler = new ValidationEventCollector();
        try {
            binder.setEventHandler(validationEventHandler);
            ref.println("Binder.setEventHandler(new ValidationEventCollector()) - ok");
        } catch (JAXBException e) {
            throw new AssertionFailedError("Binder.setEventHandler() has thrown an exception "+e, e);
        }
        try {
            if(binder.getEventHandler() == null){
                throw new AssertionFailedError("Binder.getEventHandler() returns null after validation event handler has been set");
            }
            return;
        } catch (JAXBException e) {
            throw new AssertionFailedError("Binder.getEventHandler() has thrown an exception: "+e, e);
        }   

    }

    /**
     * setEventHandler with null parameter
     *
     * The test calls setEventHandler(null) to force binder to revert
     * back to default event handler. getEventHandler() returns non-null value.
     *
     * <p>Legacy test case: SetGet003
     */
    @Test
    public void SetGet003() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }
        try {
            binder.setEventHandler(null);
            ref.println("Binder.setEventHandler(null) - ok");
        } catch (JAXBException e) {
            throw new AssertionFailedError("Binder.setEventHandler(null) has thrown an exception "+e, e);
        }
        try{
            if(binder.getEventHandler() == null){
                throw new AssertionFailedError("Binder.getEventHandler() returns null after validation event handler has been unset");
            }
            return;
        } catch (JAXBException e) {
            throw new AssertionFailedError("Binder.getEventHandler() has thrown an exception: "+e, e);
        }

    }

    /**
     * getProperty(null) throws IllegalArgumentException
     *
     * getProperty(String name) throws IllegalArgumentException - If the name parameter is null
     *
     * <p>Legacy test case: SetGet004
     */
    @Test
    public void SetGet004() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }
        try{
            binder.getProperty(null);
            throw new AssertionFailedError("Binder.getProperty(null) should throw IllegalArgumentException");
        }catch(PropertyException pe){
            throw new AssertionFailedError("Binder.getProperty(null) has thrown PropertyException but should throw IllegalArgumentException");
        }catch(IllegalArgumentException ie){
            //ok
            return;
        }
    }

    /**
     * getProperty(String name) - standard Jakarta XML Binding defined unmarshal/marshal properties
     *
     * The test calls getProperty for standard Jakarta XML Binding defined unmarshal/marshal properties.
     *                 No exception should be thrown.
     *
     * <p>Legacy test case: SetGet005
     */
    @Test
    public void SetGet005() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }

        LinkedHashMap<String,PropertyException> unsupportedRequiredProperties = new LinkedHashMap<String,PropertyException>();

        for(String property:SUPPORTED_PROPERTY_NAMES){
            try {
                binder.getProperty(property);
                ref.println("Binder.getProperty(\""+property+"\") - ok");
            } catch (PropertyException e) {
                unsupportedRequiredProperties.put(property,e);
            }
        }
        if(!unsupportedRequiredProperties.isEmpty()){
            StringBuffer buffer = new StringBuffer();
            buffer.append('[');
            for(Map.Entry<String,PropertyException> e:unsupportedRequiredProperties.entrySet()){
                String property = e.getKey();
                ref.println(property);
                e.getValue().printStackTrace();
                buffer.append(property).append(',');
            }
            buffer.setLength(buffer.length()-1);
            buffer.append(']');
            throw new AssertionFailedError("Unexpected PropertyException on getting following properties: "+buffer);
        }
        return;

    }

    /**
     * getProperty(String name) - unsupported property.
     *
     * getProperty(String name) throws PropertyException if property name is undefined.
     *
     * <p>Legacy test case: SetGet006
     */
    @Test
    public void SetGet006() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }
        try {
            binder.getProperty(NOT_SUPPORTED_PROPERTY);
            throw new AssertionFailedError("PropertyException is not thrown from Binder.getProperty(\""+NOT_SUPPORTED_PROPERTY+"\")");
        } catch (PropertyException e) {
            //ok
            return;
        }
    }

    /**
     * setProperty(String name,Object value) - name is null
     *
     * setProperty(String name,Object value) throws
     * IllegalArgumentException if the name parameter is null
     *
     * <p>Legacy test case: SetGet007
     */
    @Test
    public void SetGet007() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }

        try{
            binder.setProperty(null,"-");
            throw new AssertionFailedError("Binder.setProperty(null,someValue) should throw IllegalArgumentException");
        }catch(PropertyException pe){
            throw new AssertionFailedError("Binder.setProperty(null,someValue) has thrown PropertyException but should throw IllegalArgumentException");
        }catch(IllegalArgumentException ie){
            //ok
            return;
        }
    }

    /**
     * setProperty(String name,Object value) - standard Jakarta XML Binding-defined properties
     *
     * The test calls setProperty for standard Jakarta XML Binding defined unmarshal/marshal properties.
     * No exception should be thrown.
     *
     * <p>Legacy test case: SetGet008
     */
    @Test
    public void SetGet008() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }

        LinkedHashMap<Integer,PropertyException> indexToException = new LinkedHashMap<Integer,PropertyException>();
        for(int i = 0; i<SUPPORTED_PROPERTY_NAMES.length;i++){
            try {
                binder.setProperty(SUPPORTED_PROPERTY_NAMES[i],SAMPLE_SUPPORTED_PROPERTY_VALUES[i]);
                ref.println("Binder.setProperty(\""+SUPPORTED_PROPERTY_NAMES[i]+"\","+SAMPLE_SUPPORTED_PROPERTY_VALUES[i]+") - ok");
            } catch (PropertyException e) {
                indexToException.put(i,e);
            }
        }

        if(!indexToException.isEmpty()){
            StringBuffer buffer = new StringBuffer();
            buffer.append('[');
            for(Map.Entry<Integer,PropertyException> e: indexToException.entrySet()){
                int index = e.getKey().intValue();
                String property = SUPPORTED_PROPERTY_NAMES[index];
                Object value = SAMPLE_SUPPORTED_PROPERTY_VALUES[index];
                ref.println(property);
                e.getValue().printStackTrace();
                buffer.append(property).append('=').append(SAMPLE_SUPPORTED_PROPERTY_VALUES[index]).append(',');
            }
            buffer.setLength(buffer.length()-1);
            buffer.append(']');
            throw new AssertionFailedError("Unexpected PropertyException on setting following properties: "+buffer);
        }
        return;

    }

    /**
     * setProperty(String name,Object value) - unsupported property
     *
     * setProperty(String name,Object value) throws PropertyException if
     *             property name is undefined
     *
     * <p>Legacy test case: SetGet009
     */
    @Test
    public void SetGet009() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }

        try {
            binder.setProperty(NOT_SUPPORTED_PROPERTY,"-");
            throw new AssertionFailedError("PropertyException is not thrown from Binder.setProperty(\""+NOT_SUPPORTED_PROPERTY+"\",\"-\")");
        } catch (PropertyException e) {
            return;
        }

    }

    /**
     * getSchema: Gets the last Schema object (including null) set by the setSchema(Schema) method.
     * setSchema: Specifies whether marshal, unmarshal and update methods performs validation on their XML content.
     *
     * <p>Legacy test case: SetGet_Schema001
     */
    @Test
    public void SetGet_Schema001() throws Exception {
        try {
            Binder<Node> binder = getBinder();
            if( binder.getSchema() != null )
                throw new AssertionFailedError("Binder.getSchema() initial value isn't null");
            binder.setSchema( schema );
            if( !schema.equals( binder.getSchema() ) )
                throw new AssertionFailedError("Binder.getSchema() isn't equal to a schema that set right before");
            binder.setSchema( null );
            if( binder.getSchema() != null )
                throw new AssertionFailedError("Binder.getSchema() isn't null after 'binder.setSchema( null )'");
            return;
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }

    }
}
