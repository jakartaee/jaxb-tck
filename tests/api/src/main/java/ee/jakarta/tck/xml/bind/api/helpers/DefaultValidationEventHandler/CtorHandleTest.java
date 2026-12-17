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

package javasoft.sqe.tests.api.jakarta.xml.bind.helpers.DefaultValidationEventHandler;

import jakarta.xml.bind.helpers.DefaultValidationEventHandler;
import jakarta.xml.bind.ValidationEventLocator;
import jakarta.xml.bind.ValidationEvent;
import java.util.Vector;
import java.io.PrintWriter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Constructor tests
 *
 * Constructor tests.
 *
 * <p>Tested class: {@code jakarta.xml.bind.helpers.DefaultValidationEventHandler}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/helpers/DefaultValidationEventHandler/CtorHandle.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class CtorHandleTest {

    /** Output of the test (was the JavaTest "log" writer). */
    private final PrintWriter log = new PrintWriter(System.out, true);

     Throwable[] valid_exception = {new Error("error"), new Exception("exception"), 
         new RuntimeException("runtime exception"), new Throwable("throwable")};

     String[] valid_message = {"error"};

     Vector valid_locator = getLocators();

     Vector getLocators(){
         Vector locators = new Vector();
         int[] valid_offset = {0, -1, 100};
         int[] valid_lineNumber = {0, -1, 100};
         int[] valid_columnNumber = {0, -1, 100};
         Object[] valid_object = {null, new Object()};
         org.w3c.dom.Node[] valid_node = {null};
         java.net.URL[] valid_url = null;
         try {
             valid_url = new java.net.URL[] {null, new java.net.URL("http://www.sun.com/dir/index.html?query#fragment")};
         } catch (java.net.MalformedURLException me){
             throw new RuntimeException(me.toString());
         }
         for (int i_offset = 0; i_offset < valid_offset.length; ++i_offset){
             for (int i_lineNumber = 0; i_lineNumber < valid_lineNumber.length; ++i_lineNumber){
                 for (int i_columnNumber = 0; i_columnNumber < valid_columnNumber.length; ++i_columnNumber){
                     for (int i_object = 0; i_object < valid_object.length; ++i_object){
                         for (int i_url = 0; i_url < valid_url.length; ++i_url){
                             for (int i_node = 0; i_node < valid_node.length; ++i_node){

                                 ValidationEventLocator eventLocator = new MyValidationEventLocator(valid_url[i_url], 
                                      valid_offset[i_offset], valid_lineNumber[i_lineNumber], 
                                      valid_columnNumber[i_columnNumber], valid_object[i_object], 
                                      valid_node[i_node]);

                                 locators.add(eventLocator);

                             }
                         }
                     }
                 }
             }
         }
         return locators;
    }

    /**
     * <p>Assertion: DefaultValidationEventHandler(): no exceptions are thrown.
     *
     * <p>Tested member: {@code public DefaultValidationEventHandler()}
     *
     * <p>Legacy test case: CtorHandle001
     */
    @Test
    public void CtorHandle001() throws Exception {
        DefaultValidationEventHandler handler = new DefaultValidationEventHandler();

        for (int i_message = 0; i_message < valid_message.length; ++i_message){
            for (int i_exception = 0; i_exception < valid_exception.length; ++i_exception){
                for (int i_locator = 0; i_locator < valid_locator.size(); ++i_locator){
                    ValidationEvent event = new MyValidationEvent(valid_exception[i_exception], 
                                           (ValidationEventLocator)valid_locator.get(i_locator),
                                            valid_message[i_message], ValidationEvent.ERROR);
                    try {
                        if (handler.handleEvent(event) != false){
                            throw new AssertionFailedError("handleEvent(event) returns true for ERROR event");
                        }
                    } catch (RuntimeException re){
                    }
                }
            }
        }    
        return;
    }

    /**
     * <p>Assertion: handleEvent(ValidationEvent event): event severity is FATAL_ERROR, handleEvent(event) returns false.
     *
     * <p>Tested member: {@code public boolean handleEvent(ValidationEvent event)}
     *
     * <p>Legacy test case: CtorHandle002
     */
    @Test
    public void CtorHandle002() throws Exception {
        DefaultValidationEventHandler handler = new DefaultValidationEventHandler();

        for (int i_message = 0; i_message < valid_message.length; ++i_message){
            for (int i_exception = 0; i_exception < valid_exception.length; ++i_exception){
                for (int i_locator = 0; i_locator < valid_locator.size(); ++i_locator){
                    ValidationEvent event = new MyValidationEvent(valid_exception[i_exception], 
                                           (ValidationEventLocator)valid_locator.get(i_locator),
                                            valid_message[i_message], ValidationEvent.FATAL_ERROR);
                    try {
                        if (handler.handleEvent(event) != false){
                            throw new AssertionFailedError("handleEvent(event) returns true for FATAL_ERROR event");
                        }
                    } catch (RuntimeException re){
                    }
                }
            }
        }    
        return;
    }

    /**
     * <p>Assertion: handleEvent(ValidationEvent event): event severity is WARNING, handleEvent(event) returns true.
     *
     * <p>Tested member: {@code public boolean handleEvent(ValidationEvent event)}
     *
     * <p>Legacy test case: CtorHandle003
     */
    @Test
    public void CtorHandle003() throws Exception {
        DefaultValidationEventHandler handler = new DefaultValidationEventHandler();

        for (int i_message = 0; i_message < valid_message.length; ++i_message){
            for (int i_exception = 0; i_exception < valid_exception.length; ++i_exception){
                for (int i_locator = 0; i_locator < valid_locator.size(); ++i_locator){
                    ValidationEvent event = new MyValidationEvent(valid_exception[i_exception], 
                                           (ValidationEventLocator)valid_locator.get(i_locator),
                                            valid_message[i_message], ValidationEvent.WARNING);
                    try {
                        if (handler.handleEvent(event) != true){
                            throw new AssertionFailedError("handleEvent(event) with WARNING event returns false");
                        }
                    } catch (RuntimeException re){
                        throw new AssertionFailedError("handleEvent(event) with WARNING event throws RuntimeException");
                    }
                }
            }
        }    
        return;
    }

    /**
     * <p>Assertion: handleEvent(null) is invoked, subsequent handleEvent(event) with FATAL_ERROR returns false.
     *
     * <p>Tested member: {@code public boolean handleEvent(ValidationEvent event)}
     *
     * <p>Legacy test case: CtorHandle004
     */
    @Test
    public void CtorHandle004() throws Exception {
        DefaultValidationEventHandler handler = new DefaultValidationEventHandler();
        try {
            boolean b = handler.handleEvent(null);
            log.println("handleEvent(null) returns " + b);
        } catch (Exception e){
            log.println("handleEvent(null) throws " + e);
        }
        ValidationEvent event = new MyValidationEvent(valid_exception[0], 
                                (ValidationEventLocator)valid_locator.get(0),
                                 valid_message[0], ValidationEvent.FATAL_ERROR);
        try {
            if (handler.handleEvent(event) == true){
                throw new AssertionFailedError("handleEvent(event) with FATAL_ERROR event returns true after handleEvent(null)");
            }
        } catch (Exception e){
        }
        return;
    }
}

class MyValidationEventLocator implements ValidationEventLocator {
    java.net.URL url = null;
    int offset = -1;
    int lineNumber = -1;
    int columnNumber = -1;
    Object object = null;
    org.w3c.dom.Node node = null;

    public MyValidationEventLocator (java.net.URL url, int offset, int lineNumber, 
            int columnNumber, Object object, org.w3c.dom.Node node){
        this.url = url;
        this.offset = offset;
        this.lineNumber = lineNumber;
        this.columnNumber = columnNumber;
        this.object = object;
        this.node = node;
    }
    public java.net.URL getURL(){
        return url;
    }
    public int getOffset(){
        return offset;
    }
    public int getLineNumber(){
        return lineNumber;
    }
    public int getColumnNumber(){
        return columnNumber;
    }
    public java.lang.Object getObject(){
        return object;
    }
    public org.w3c.dom.Node getNode(){
        return node;
    }
}

class MyValidationEvent implements ValidationEvent {
    java.lang.Throwable throwable = null;
    ValidationEventLocator locator = null;
    String message = "";
    int severity = ValidationEvent.WARNING;

    public MyValidationEvent(java.lang.Throwable t, ValidationEventLocator l, String m, int s){
         throwable = t;
         locator = l;
         message = m;
         severity = s;
    }

    public java.lang.Throwable getLinkedException(){
        return throwable;
    }
    public ValidationEventLocator getLocator(){
        return locator;
    }
    public java.lang.String getMessage(){
        return message;
    }
    public int getSeverity(){
        return severity;
    }
}
