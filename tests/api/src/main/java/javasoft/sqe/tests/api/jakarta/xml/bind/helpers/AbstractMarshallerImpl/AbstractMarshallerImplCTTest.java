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

package javasoft.sqe.tests.api.jakarta.xml.bind.helpers.AbstractMarshallerImpl;

import jakarta.xml.bind.helpers.AbstractMarshallerImpl;
import javax.xml.transform.Result;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.helpers.DefaultValidationEventHandler;
import jakarta.xml.bind.ValidationEventHandler;
import java.io.UnsupportedEncodingException;
import jakarta.xml.bind.PropertyException;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Node;
import java.io.OutputStream;
import java.io.IOException;
import java.io.StringWriter;
import javasoft.sqe.tests.api.jakarta.xml.bind.ErrorCollector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

import javasoft.sqe.tests.api.jakarta.xml.bind.helpers.AbstractMarshallerImpl.binding.*;

/**
 * Partial default Marshaller implementation tests. (content tree test)
 *
 * Compile a simple schema to create a java binding classes. Test the
 *         class jakarta.xml.bind.helpers.AbstractMarshallerImpl using this context.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/helpers/AbstractMarshallerImpl/AbstractMarshallerImpl_CTTests.test.xml}.
 */
public class AbstractMarshallerImplCTTest extends CTTestSupport {

    public AbstractMarshallerImplCTTest() {
        super("AbstractMarshallerImpl.xsd");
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
            ParasiteMarshaller pm = new ParasiteMarshaller(this);

            ValidationEventHandler veh = pm.getEventHandler();

            if (veh == null) {
                throw new AssertionFailedError("getEventHandler() returns null");
            }

            if (!(veh instanceof DefaultValidationEventHandler)) {
                throw new AssertionFailedError("what getEventHandler() returns is not an instance of DefaultValidationEventHandler"
                                   + ", returned is " + veh.getClass().getName());
            }

            return;

        } catch (JAXBException jaxbe) {
            throw new AssertionFailedError(jaxbe.toString(), jaxbe);
        }

    }

    /**
     * getJavaEncoding(name) throws UnsupportedEncodingException if the name is not recognized
     *
     * getJavaEncoding(name) throws UnsupportedEncodingException if
     * the implementation couldn't find the Java encoding name.
     *
     * <p>Legacy test case: Get002
     */
    @Test
    public void Get002() throws Exception {
        try {
            ParasiteMarshaller pm = new ParasiteMarshaller(this);

            String enc = pm.getJavaEncoding("unexistentEncoding");

            throw new AssertionFailedError("getJavaEncoding(\"unexistentEncoding\") returns " + enc 
                               + ", but should throw UnsupportedEncodingException");

        } catch (UnsupportedEncodingException uee) {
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
            ParasiteMarshaller pm = new ParasiteMarshaller(this);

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
            ParasiteMarshaller pm = new ParasiteMarshaller(this);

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
            ParasiteMarshaller pm = new ParasiteMarshaller(this);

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
            ParasiteMarshaller pm = new ParasiteMarshaller(this);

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
            ParasiteMarshaller pm = new ParasiteMarshaller(this);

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
            ParasiteMarshaller pm = new ParasiteMarshaller(this);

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
            ParasiteMarshaller pm = new ParasiteMarshaller(this);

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

class ParasiteMarshaller extends AbstractMarshallerImpl {
    Marshaller parent;
    public ParasiteMarshaller(CTTestSupport test) throws JAXBException { 
        JAXBContext jc = test.getJAXBContext();
        parent = jc.createMarshaller();
    }
    public void marshal(Object obj, Result result) throws JAXBException {
        parent.marshal(obj, result);
    }
    public String getJavaEncoding(String encoding) throws java.io.UnsupportedEncodingException {
        return super.getJavaEncoding(encoding);
    }
}
