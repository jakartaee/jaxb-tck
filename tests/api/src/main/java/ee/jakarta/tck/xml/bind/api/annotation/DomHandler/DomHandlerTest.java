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

package javasoft.sqe.tests.api.jakarta.xml.bind.annotation.DomHandler;

import jakarta.xml.bind.ValidationEventHandler;
import jakarta.xml.bind.util.ValidationEventCollector;
import jakarta.xml.bind.annotation.W3CDomHandler;
import jakarta.xml.bind.annotation.DomHandler;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import org.w3c.dom.Document;
import java.io.PrintWriter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Provides DomHandler implementation tests
 *
 * <p>Tested class: {@code jakarta.xml.bind.annotation.DomHandler}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/annotation/DomHandler/DomHandler.test.xml}.
 */
@Tag("runtime")
public class DomHandlerTest {

    /** Output of the test (was the JavaTest "ref" writer). */
    private final PrintWriter ref = new PrintWriter(System.out, true);

    void assertT( boolean val, String msg ){
        if( !val )
            throw new RuntimeException(msg);
    }



    /**
     * <p>Assertion: the test calls createUnmarshaller method
     *
     * <p>Legacy test case: createUnmarshaller001
     */
    @Test
    public void createUnmarshaller001() throws Exception {
        DomHandler/*<Element,DOMResult>*/ instance = new W3CDomHandler();
        ValidationEventCollector eh = new ValidationEventCollector();
        Result result = instance.createUnmarshaller( eh );
        assertT( result != null || eh.hasEvents(), "createUnmarshaller() returns null but doesn't report error into EventHandler" );
        return;

    }

    /**
     * <p>Assertion: the test calls marshal method with wrong parameters
     *
     * <p>Legacy test case: marshal001
     */
    @Test
    public void marshal001() throws Exception {
        DomHandler/*<Element,DOMResult>*/ instance = new W3CDomHandler();
        ValidationEventCollector eh = new ValidationEventCollector();
        Source src = null;
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
            Object element = doc;
            src = instance.marshal( element, eh );
        } catch(Exception x) {}
        assertT( src == null, "DomHandler.marshal() returns non-null value for a wrong argument" );
        return;

    }

    /**
     * <p>Assertion: the test calls marshal method with valid parameters
     *
     * <p>Legacy test case: marshal002
     */
    @Test
    public void marshal002() throws Exception {
        DomHandler/*<Element,DOMResult>*/ instance = new W3CDomHandler();
        try {
            Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
            ValidationEventCollector eh = new ValidationEventCollector();
            Object element = doc.getDocumentElement();
            Source src = instance.marshal( element, eh );
            assertT( src != null, "DomHandler.marshal() returns null on valid parameters");
        } catch(ParserConfigurationException x){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }
}
