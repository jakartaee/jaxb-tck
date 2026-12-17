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

package javasoft.sqe.tests.api.jakarta.xml.bind.Marshaller;

import jakarta.xml.bind.Marshaller;
import javax.xml.transform.Result;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.helpers.DefaultValidationEventHandler;
import jakarta.xml.bind.ValidationEventHandler;
import java.io.UnsupportedEncodingException;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import jakarta.xml.bind.PropertyException;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Node;
import java.io.OutputStream;
import java.io.IOException;
import java.io.StringWriter;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.stream.StreamResult;
import javasoft.sqe.tests.api.jakarta.xml.bind.ErrorCollector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

import javasoft.sqe.tests.api.jakarta.xml.bind.Marshaller.binding.*;

/**
 * Providers Marshaller implementation tests. (content tree test)
 *
 * Compile a simple schema to create a java binding classes. Test an
 *         available implementation of the jakarta.xml.bind.Marshaller interface using this
 *         context.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/Marshaller/Marshaller_CTTests.test.xml}.
 */
public class MarshallerCTTest extends CTTestSupport {

    public MarshallerCTTest() {
        super("Marshaller.xsd");
    }

    Marshaller getMarshaller() throws JAXBException {
        JAXBContext jc = getJAXBContext();
        return jc.createMarshaller();
    }

    static class CustomHandler extends DefaultHandler {
        public StringBuffer log = new StringBuffer();
        public void startDocument() throws SAXException {
            log.append("startDocument();\n");
            super.startDocument();
        }
        public void endDocument() throws SAXException {
            log.append("endDocument();\n");
            super.endDocument();
        }
    }

    static class StringBufferOutputStream extends OutputStream {
        public StringBuffer buffer = new StringBuffer();
        public void write(int b) throws IOException {
            buffer.append((char)b);
        }
    }

    /**
     * getEventHandler() returns default event handler if one hasn't been set.
     *
     * The default event handler is returned by getEventHandler() if no handler has been set.
     *
     * <p>Legacy test case: Get001
     */
    @Test
    public void Get001() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            ValidationEventHandler veh = pm.getEventHandler();

            if (veh == null) {
                throw new AssertionFailedError("getEventHandler() returns null");
            }

            return;

        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * getProperty(name) throws PropertyException if there is no such property
     *
     * getProperty(name) throws PropertyException when there is an error
     * retrieving the given property or value property name.
     *
     * <p>Legacy test case: Get003
     */
    @Test
    public void Get003() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            Object prop = pm.getProperty("unexistentProperty");

            throw new AssertionFailedError("getProperty(\"unexistentProperty\") returns " + prop
                               + ", but should throw PropertyException");

        } catch (PropertyException pe) {
            return;
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * getProperty("jaxb.encoding") returns what has been set
     *
     * setProperty("jaxb.encoding", "UTF-8"), then expect
     * getProperty("jaxb.encoding") to return what has been set.
     *
     * <p>Legacy test case: Get004
     */
    @Test
    public void Get004() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            pm.setProperty("jaxb.encoding", "UTF-8");
            Object prop = pm.getProperty("jaxb.encoding");

            if (prop == null || ! (prop.equals("UTF-8"))) {
                throw new AssertionFailedError("what getProperty(\"jaxb.encoding\") returns " + prop
                                   + " instead of \"UTF-8\"");
            }

            return;
        } catch (PropertyException pe) {
            throw new AssertionFailedError(pe.toString(), pe);
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * marshal(Object obj, ContentHandler handler)
     *
     * marshal(Object obj, ContentHandler handler) marshals the content
     * tree rooted at obj into SAX2 events.
     *
     * <p>Legacy test case: Marshal001
     */
    @Test
    public void Marshal001() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            CustomHandler ch = new CustomHandler();

            pm.marshal((new ObjectFactory()).createRoot("test"), ch);

            if (ch.log.toString().indexOf("startDocument();") == -1) {
                ref.println("Marshal001: " + ch.log);
                throw new AssertionFailedError("no startDocument() event is logged.");
            }

            if (ch.log.toString().indexOf("endDocument();") == -1) {
                ref.println("Marshal001: " + ch.log);
                throw new AssertionFailedError("no endDocument() event is logged.");
            }

            return;
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * marshal(Object obj, Node node)
     *
     * marshal(Object obj, Node node) marshals the content
     * tree rooted at obj into a DOM tree.
     *
     * <p>Legacy test case: Marshal002
     */
    @Test
    public void Marshal002() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            Node node = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();

            pm.marshal((new ObjectFactory()).createRoot("test"), node);

            if (! (node.hasChildNodes())) {
                throw new AssertionFailedError("the node gets no child nodes.");
            }

            return;
        } catch (FactoryConfigurationError fce) {
            throw new AssertionFailedError(fce.toString());
        } catch (ParserConfigurationException pce) {
            throw new AssertionFailedError(pce.toString());
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * marshal(Object obj, OutputStream os)
     *
     * marshal(Object obj, OutputStream os) marshals the content
     * tree rooted at obj into an output stream.
     *
     * <p>Legacy test case: Marshal003
     */
    @Test
    public void Marshal003() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            StringBufferOutputStream sbos = new StringBufferOutputStream();

            pm.marshal((new ObjectFactory()).createRoot("test.Marshal003"), sbos);

            if (sbos.buffer.toString().indexOf("test.Marshal003") == -1) {
                throw new AssertionFailedError("cannot find string \"test.Marshal003\" in " 
                               + "the marshalled document: " + sbos.buffer);
            }

            return;
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * marshal(Object obj, Writer w)
     *
     * marshal(Object obj, Writer w) marshals the content
     * tree rooted at obj into a Writer.
     *
     * <p>Legacy test case: Marshal004
     */
    @Test
    public void Marshal004() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            StringWriter sw = new StringWriter();

            pm.marshal((new ObjectFactory()).createRoot("test.Marshal004"), sw);

            if (sw.getBuffer().toString().indexOf("test.Marshal004") == -1) {
                throw new AssertionFailedError("cannot find string \"test.Marshal004\" in " 
                               + "the marshalled document: " + sw.toString());
            }

            return;
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * marshal(Object obj, Result result)
     *
     * marshal(Object obj, Result result) marshals the content
     * tree rooted at obj into a DOMResult.
     *
     * <p>Legacy test case: Marshal005
     */
    @Test
    public void Marshal005() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            Node node = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
            DOMResult domResult = new DOMResult(node);

            pm.marshal((new ObjectFactory()).createRoot("test"), (Result)domResult);

            if (! (domResult.getNode().hasChildNodes())) {
                throw new AssertionFailedError("the node gets no child nodes.");
            }

            return;
        } catch (FactoryConfigurationError fce) {
            throw new AssertionFailedError(fce.toString());
        } catch (ParserConfigurationException pce) {
            throw new AssertionFailedError(pce.toString());
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * marshal(Object obj, Result result)
     *
     * marshal(Object obj, Result result) marshals the content
     * tree rooted at obj into a SAXResult.
     *
     * <p>Legacy test case: Marshal006
     */
    @Test
    public void Marshal006() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            CustomHandler ch = new CustomHandler();
            SAXResult saxResult = new SAXResult(ch);

            pm.marshal((new ObjectFactory()).createRoot("test"), (Result)saxResult);

            if (ch.log.toString().indexOf("startDocument();") == -1) {
                ref.println("Marshal006: " + ch.log);
                throw new AssertionFailedError("no startDocument() event is logged.");
            }

            if (ch.log.toString().indexOf("endDocument();") == -1) {
                ref.println("Marshal006: " + ch.log);
                throw new AssertionFailedError("no endDocument() event is logged.");
            }

            return;
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * marshal(Object obj, Result result)
     *
     * marshal(Object obj, Result result) marshals the content
     * tree rooted at obj into a StreamResult.
     *
     * <p>Legacy test case: Marshal007
     */
    @Test
    public void Marshal007() throws Exception {
        try {
            Marshaller pm = getMarshaller();

            StringWriter sw = new StringWriter();
            StreamResult streamResult = new StreamResult(sw);

            pm.marshal((new ObjectFactory()).createRoot("test.Marshal007"), (Result)streamResult);

            if (sw.getBuffer().toString().indexOf("test.Marshal007") == -1) {
                throw new AssertionFailedError("cannot find string \"test.Marshal007\" in " 
                               + "the marshalled document: " + sw.toString());
            }

            return;
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * setEventHandler(ValidationEventHandler handler)
     *
     * setEventHandler(ValidationEventHandler handler) allows
     * an application to register a validation event handler.
     *
     * <p>Legacy test case: Set001
     */
    @Test
    public void Set001() throws Exception {
        ErrorCollector eh = new ErrorCollector();

        try {
            Marshaller pm = getMarshaller();

            pm.setEventHandler(eh);
            if (pm.getEventHandler() != eh) {
                return;
            }

            return;
        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }    

    }
}
