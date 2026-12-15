/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2018, 2021 Oracle and/or its affiliates. All rights reserved.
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

package javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext;

import java.net.URL;
import javasoft.sqe.tests.api.jakarta.xml.bind.ErrorCollector;
import jakarta.xml.bind.Binder;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.JAXBIntrospector;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

import javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.binding.*;

/**
 * createMarshaller, createUnmarshaller tests. (content tree test)
 *
 * Compile a simple schema to create a java binding classes. Test the methods
 *         createMarshaller, createUnmarshaller using this context.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/JAXBContext/JAXBContext_CTTests.test.xml}.
 */
public class JAXBContextCTTest extends CTTestSupport {

    public JAXBContextCTTest() {
        super("JAXBContext.xsd");
    }

    /**
     * createMarshaller creates a marshaller object
     *
     * The test creates a marshaller object, creates a java content tree and marshals it
     * using the marshaller.
     *
     * <p>Legacy test case: createMarshaller001
     */
    @Test
    public void createMarshaller001() throws Exception {
        ErrorCollector eh = new ErrorCollector();

        try {
            JAXBContext jc = getJAXBContext();

            Object docInstance = (new ObjectFactory()).createRoot("createMarshaller001");

            Marshaller m = jc.createMarshaller();
            if (m == null) {
                throw new AssertionFailedError("createMarshaller returns null");
            }

            m.setEventHandler(eh);
            m.marshal(docInstance, getOut());

            return;

        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        } finally {
            eh.printEvents(ref);
        }

    }

    /**
     * createUnmarshaller creates a unmarshaller object
     *
     * The test creates a unmarshaller object and unmarshals JAXBContext.xml.
     *
     * <p>Legacy test case: createUnmarshaller001
     */
    @Test
    public void createUnmarshaller001() throws Exception {
        ErrorCollector eh = new ErrorCollector();

        try {
            JAXBContext jc = getJAXBContext();
            Unmarshaller u = jc.createUnmarshaller();

            eh.setParent(u.getEventHandler());
            u.setSchema(schema);
            u.setEventHandler(eh);

            Object obj = u.unmarshal(getDocumentURL("JAXBContext.xml"));

            if (!eh.hasEvents()) {
                return;
            }

            throw new AssertionFailedError("No exception is thrown but some error events are handled");

        } catch (JAXBException jaxbe) {
            if (!eh.hasEvents()) {
                throw new AssertionFailedError("no error events are handled but " + jaxbe + " is thrown");
            }
            throw new AssertionFailedError(jaxbe.toString());
        } finally {
            eh.printEvents(ref);
        }

    }

    /**
     * createBinder creates a binder object
     *
     * The test creates a binder object, unmarshals JAXBContext.xml and then modifies result.
     *
     * <p>Legacy test case: createBinder001
     */
    @Test
    public void createBinder001() throws Exception {
        ErrorCollector eh = new ErrorCollector();
        try{
            JAXBContext jc = getJAXBContext();
            Binder<Node> binder = jc.createBinder();
            eh.setParent(binder.getEventHandler());
            binder.setEventHandler(eh);
            URL documentURL = getDocumentURL("JAXBContext.xml");
            DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
            docBuilderFactory.setNamespaceAware(true);
            DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
            Document doc = docBuilder.parse(documentURL.openStream());
            Object o = binder.unmarshal(doc);
            //perform updateXML and updateJAXB without changing
            //document and object
            binder.updateXML(o);
            binder.updateJAXB(doc);
            if(!eh.hasEvents()){
                return;
            }
            throw new AssertionFailedError("No exception is thrown but some error events are handled");
        }catch(JAXBException jaxbe){
            jaxbe.printStackTrace();
            if (!eh.hasEvents()) {
                throw new AssertionFailedError("no error events are handled but " + jaxbe + " is thrown");
            }
            throw new AssertionFailedError(jaxbe.toString());
        }catch(Exception x){
            throw new AssertionFailedError(x.toString(), x);
        }finally{
            eh.printEvents(ref);
        }

    }

    /**
     * public &lt;T&gt; Binder&lt;T&gt; createBinder(Class&lt;T&gt; domType) Returns always a new valid Binder object.
     *
     * <p>Legacy test case: createBinder002
     */
    @Test
    public void createBinder002() throws Exception {
        try{
            JAXBContext jc = getJAXBContext();
            Binder<Node> binder = jc.createBinder(Node.class);
            Binder<Node> binder1 = jc.createBinder(Node.class);
            if( binder == binder1 )
                throw new AssertionFailedError("public <T> Binder<T> createBinder(Class<T> domType) returns same object twice");
        } catch( Exception x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    /**
     * createJAXBIntrospector creates a JAXBIntrospector object
     *
     * The test creates a JAXBIntrospector object.
     *
     * <p>Assertion: createJAXBIntrospector() creates introspector that is not null.
     *
     * <p>Tested member: {@code public JAXBIntrospector createJAXBIntrospector()}
     *
     * <p>Legacy test case: createJAXBIntrospector001
     */
    @Test
    public void createJAXBIntrospector001() throws Exception {
        JAXBContext jaxbContext;
        try {
            jaxbContext = getJAXBContext();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context", e);
        }
        JAXBIntrospector introspector = jaxbContext.createJAXBIntrospector();
        if(introspector == null){
            throw new AssertionFailedError("JAXBIntrospector is not created");
        }
        Object o = unmarshal("JAXBContext.xml");
        if(!introspector.isElement(o)){
            throw new AssertionFailedError("Introspector is created successfully, but it does " +
                    "not recognize root of unmarshalled object tree as element.");
        }
        javax.xml.namespace.QName qName = introspector.getElementName(o);
        if(!"root".equals(qName.getLocalPart())||
           !"api/JAXBContext".equals(qName.getNamespaceURI())){
            throw new AssertionFailedError("Introspector returns invalid element name.");
        }

        if(!"createUnmarshaller001".equals(JAXBIntrospector.getValue(o))){
            throw new AssertionFailedError("Introspector returns invalid element value.");
        }
        return;

    }

    /**
     * Validation check for {@code JAXBContext.xml}: unmarshals the document with the
     * test's schema set on the {@code Unmarshaller} and marshals the result with the schema set on
     * the {@code Marshaller}.
     *
     * <p>Replaces the {@code JAXBValidationCheckerTest} runs that the JavaTest build generated for
     * this document. An implementation without this optional validation leaves it out by its tag.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_JAXBContext() throws Exception {
        validationCheck("JAXBContext.xml");
    }
}
