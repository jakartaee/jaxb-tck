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

package javasoft.sqe.tests.api.jakarta.xml.bind.annotation.W3CDomHandler;

import jakarta.xml.bind.ValidationEventHandler;
import jakarta.xml.bind.util.ValidationEventCollector;
import jakarta.xml.bind.annotation.W3CDomHandler;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import org.w3c.dom.Document;
import java.io.PrintWriter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Provides W3CDomHandler implementation tests
 *
 * <p>Tested class: {@code jakarta.xml.bind.annotation.W3CDomHandler}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/annotation/W3CDomHandler/W3CDomHandler.test.xml}.
 */
@Tag("runtime")
public class W3CDomHandlerTest {

    /** Output of the test (was the JavaTest "ref" writer). */
    private final PrintWriter ref = new PrintWriter(System.out, true);

    void assertT( boolean val, String msg ){
        if( !val )
            throw new RuntimeException(msg);
    }



    /**
     * <p>Assertion: the test creates instance of W3CDomHandler object. no exceptions expected
     *
     * <p>Legacy test case: Ctor001
     */
    @Test
    public void Ctor001() throws Exception {
        W3CDomHandler instance = new W3CDomHandler();
        return;

    }

    /**
     * <p>Assertion: the test creates instance of W3CDomHandler object. no exceptions expected
     *
     * <p>Legacy test case: Ctor002
     */
    @Test
    public void Ctor002() throws Exception {
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            W3CDomHandler instance = new W3CDomHandler( builder );
            assertT( instance.getBuilder() == builder, "W3CDomHandler.getBuilder() returns unexpected builder." );
        } catch(ParserConfigurationException x){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    /**
     * <p>Assertion: the test creates instance of W3CDomHandler object. no exceptions expected
     *
     * <p>Legacy test case: Ctor003
     */
    @Test
    public void Ctor003() throws Exception {
        W3CDomHandler instance = new W3CDomHandler();
        try {
            DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            instance.setBuilder( builder );
            assertT( instance.getBuilder() == builder, "W3CDomHandler.getBuilder() returns unexpected builder." );
        } catch(ParserConfigurationException x){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }
}
