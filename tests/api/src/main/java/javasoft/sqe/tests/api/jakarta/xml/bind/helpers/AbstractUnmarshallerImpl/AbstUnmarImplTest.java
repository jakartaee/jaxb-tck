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

package javasoft.sqe.tests.api.jakarta.xml.bind.helpers.AbstractUnmarshallerImpl;

import jakarta.xml.bind.helpers.AbstractUnmarshallerImpl;
import org.xml.sax.XMLReader;
import org.xml.sax.SAXException;
import org.xml.sax.InputSource;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.UnmarshallerHandler;
import jakarta.xml.bind.UnmarshalException;
import jakarta.xml.bind.helpers.DefaultValidationEventHandler;
import org.w3c.dom.Node;
import java.io.File;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for AbstractUnmarshallerImpl class methods
 *
 * Tests for AbstractUnmarshallerImpl class methods.
 *
 * <p>Tested class: {@code jakarta.xml.bind.helpers.AbstractUnmarshallerImpl}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/helpers/AbstractUnmarshallerImpl/AbstUnmarImpl.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class AbstUnmarImplTest {

    class Stub extends AbstractUnmarshallerImpl{
        public Stub() {
            super();
        }

        protected Object unmarshal(XMLReader reader, InputSource source) throws JAXBException {
            return null;
        }

        public UnmarshallerHandler getUnmarshallerHandler() {
            return null;
        }

        public Object unmarshal(Node node) throws JAXBException {
            return null;
        }

        public void test() {
            return;
        }
    }



    /**
     * <p>Assertion: AbstractUnmarshallerImpl(): no exception is thrown if it is invoked by the child class
     *
     * <p>Tested member: {@code public AbstractUnmarshallerImpl()}
     *
     * <p>Legacy test case: AbstUnmarImpl001
     */
    @Test
    public void AbstUnmarImpl001() throws Exception {
        Stub s = new Stub();
        return;
    }

    /**
     * <p>Assertion: createUnmarshalException(org.xml.sax.SAXException e): creates an UnmarshalException from a SAXException
     *
     * <p>Tested member: {@code protected UnmarshalException createUnmarshalException(org.xml.sax.SAXException e)}
     *
     * <p>Legacy test case: AbstUnmarImpl002
     */
    @Test
    public void AbstUnmarImpl002() throws Exception {
        final SAXException saxException = new SAXException("Test");
        Stub s = new Stub() {
            public void test() {
                UnmarshalException unmException = super.createUnmarshalException(saxException);
                if (unmException == null) {
                    throw new AssertionFailedError("null was returned.");
                }

                if (!saxException.equals(unmException.getLinkedException())) {
                    throw new AssertionFailedError("Unexpected linked exception.");
                }

                return;
            }
        };
        s.test();
    }

    /**
     * <p>Assertion: getEventHandler(): returns the current ValidationEventHandler
     *
     * <p>Tested member: {@code public ValidationEventHandler getEventHandler() throws JAXBException}
     *
     * <p>Legacy test case: AbstUnmarImpl003
     */
    @Test
    public void AbstUnmarImpl003() throws Exception {
        DefaultValidationEventHandler handler = new DefaultValidationEventHandler();
        Stub s = new Stub();
        try {
            s.setEventHandler(handler);
            if (!handler.equals(s.getEventHandler())) {
                throw new AssertionFailedError("Wrong event handler returned.");
            }

            return;
        } catch (JAXBException e) {
            throw new AssertionFailedError(e.toString());
        }
    }

    /**
     * <p>Assertion: getXMLReader(): obtains a configured XMLReader
     *
     * <p>Tested member: {@code protected org.xml.sax.XMLReader getXMLReader() throws JAXBException}
     *
     * <p>Legacy test case: AbstUnmarImpl005
     */
    @Test
    public void AbstUnmarImpl005() throws Exception {
        Stub s = new Stub() {
            public void test() {
                try {
                    XMLReader reader = super.getXMLReader();
                    if (reader == null) {
                        throw new AssertionFailedError("null was returned.");
                    }

                    return;
                } catch (JAXBException e) {
                    throw new AssertionFailedError(e.toString());
                }
            }
        };
        s.test();
    }
}
