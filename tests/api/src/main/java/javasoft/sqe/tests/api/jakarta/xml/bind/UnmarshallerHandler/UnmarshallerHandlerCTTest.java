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

package javasoft.sqe.tests.api.jakarta.xml.bind.UnmarshallerHandler;

import jakarta.xml.bind.UnmarshallerHandler;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.SAXException;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;
import javasoft.sqe.tests.api.jakarta.xml.bind.ErrorCollector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

/**
 * getResult tests. (content tree test)
 *
 * Compile a simple schema to create a java binding classes. Test
 *         UnmarshallerHandler's method getResult() using this JAXBContext's unmarshaller.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/UnmarshallerHandler/UnmarshallerHandler_CTTests.test.xml}.
 */
public class UnmarshallerHandlerCTTest extends CTTestSupport {

    public UnmarshallerHandlerCTTest() {
        super("UnmarshallerHandler.xsd");
    }

    /**
     * getResult obtains the unmarshalled result.
     *
     * The test creates an unmarshaller object and parse a simple xml document
     * by calling directly methods of the class UnmarshallerHandler.
     * Then call the method getResult() to obtain the unmarshalled object.
     * The object is expected to be an instance of the class JAXBElement{String} and contain
     * some string.
     *
     * <p>Legacy test case: getResult001
     */
    @Test
    public void getResult001() throws Exception {
        ErrorCollector eh = new ErrorCollector();

        try {
            JAXBContext jc = getJAXBContext();
            Unmarshaller u = jc.createUnmarshaller();

            eh.setParent(u.getEventHandler());
            u.setSchema(schema);
            u.setEventHandler(eh);

            UnmarshallerHandler uh = u.getUnmarshallerHandler();

            // emulate SAX parsing of the document:
            // <test:root 
            //      xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
            //      xmlns:test="api/UnmarshallerHandler"
            //      xsi:schemaLocation="api/UnmarshallerHandler UnmarshallerHandler.xsd"
            // >a</test:root>
            uh.startDocument();
             uh.startPrefixMapping("xsi", "http://www.w3.org/2001/XMLSchema-instance");
              uh.startPrefixMapping("test", "api/UnmarshallerHandler");
               uh.startElement("api/UnmarshallerHandler", "root", "test:root", new AttributesImpl());
                uh.characters(new char[] {'a'}, 0, 1);
               uh.endElement("api/UnmarshallerHandler", "root", "test:root");
              uh.endPrefixMapping("test");
             uh.endPrefixMapping("xsi");
            uh.endDocument();

            Object obj = uh.getResult();

            if (obj == null) {
                throw new AssertionFailedError("uh.getResult() returns null");
            }

            if (! (obj instanceof JAXBElement)) {
                throw new AssertionFailedError("uh.getResult() doesn't return an instance of JAXBElement: " + obj);
            }

            JAXBElement<String> root = (JAXBElement<String>)obj;

            if (!root.getValue().equals("a")) {
                throw new AssertionFailedError("uh.getResult() returns unexpected root object: "
                                   + root.getValue() + ", expected is 'a'");
            }

            return;

        } catch (SAXException se) {
            throw new AssertionFailedError(se.toString());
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
     * getResult is called before startDocument event.
     *
     * The test creates an unmarshaller object then call the method getResult().
     * The method is expected to throw IllegalStateException.
     *
     * <p>Legacy test case: getResult002
     */
    @Test
    public void getResult002() throws Exception {
        ErrorCollector eh = new ErrorCollector();

        try {
            JAXBContext jc = getJAXBContext();
            Unmarshaller u = jc.createUnmarshaller();

            eh.setParent(u.getEventHandler());
            u.setSchema(schema);
            u.setEventHandler(eh);

            UnmarshallerHandler uh = u.getUnmarshallerHandler();

            Object obj = uh.getResult();

            throw new AssertionFailedError("getResult() called before endDocument event does not " 
                               + "throw IllegalStateException, it returns " + obj);

        } catch (IllegalStateException ise) {
            return;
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
     * getResult is called before startDocument event.
     *
     * The test creates an unmarshaller object and parse a simple xml document
     * by calling directly methods of the class UnmarshallerHandler. Before the
     * method endDocument the method getResult() is called. The method is expected
     * to throw IllegalStateException.
     *
     * <p>Legacy test case: getResult003
     */
    @Test
    public void getResult003() throws Exception {
        ErrorCollector eh = new ErrorCollector();

        try {
            JAXBContext jc = getJAXBContext();
            Unmarshaller u = jc.createUnmarshaller();

            eh.setParent(u.getEventHandler());
            u.setSchema(schema);
            u.setEventHandler(eh);

            UnmarshallerHandler uh = u.getUnmarshallerHandler();

            // emulate SAX parsing of the document:
            // <test:root 
            //      xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
            //      xmlns:test="api/UnmarshallerHandler"
            //      xsi:schemaLocation="api/UnmarshallerHandler UnmarshallerHandler.xsd"
            // >a</test:root>
            uh.startDocument();
             uh.startPrefixMapping("xsi", "http://www.w3.org/2001/XMLSchema-instance");
              uh.startPrefixMapping("test", "api/UnmarshallerHandler");
               uh.startElement("api/UnmarshallerHandler", "root", "test:root", new AttributesImpl());
                uh.characters(new char[] {'a'}, 0, 1);
               uh.endElement("api/UnmarshallerHandler", "root", "test:root");
              uh.endPrefixMapping("test");
             uh.endPrefixMapping("xsi");
            // uh.endDocument();

            Object obj = uh.getResult();

            throw new AssertionFailedError("getResult() called before endDocument event does not " 
                               + "throw IllegalStateException, it returns " + obj);

        } catch (IllegalStateException ise) {
            return;
        } catch (SAXException se) {
            throw new AssertionFailedError(se.toString());
        } catch (JAXBException jaxbe) {
            if (!eh.hasEvents()) {
                throw new AssertionFailedError("no error events are handled but " + jaxbe + " is thrown");
            }
            throw new AssertionFailedError(jaxbe.toString());
        } finally {
            eh.printEvents(ref);
        }

    }
}
