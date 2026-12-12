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

package javasoft.sqe.tests.api.jakarta.xml.bind.util.ValidationEventCollector;

import jakarta.xml.bind.util.ValidationEventCollector;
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
 * <p>Tested class: {@code jakarta.xml.bind.helpers.ValidationEventCollector}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/util/ValidationEventCollector/CtorHandle.test.xml}.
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
     * <p>Assertion: ValidationEventCollector(): no exceptions are thrown.
     *
     * <p>Tested member: {@code public ValidationEventCollector()}
     *
     * <p>Legacy test case: CtorHandle001
     */
    @Test
    public void CtorHandle001() throws Exception {
        ValidationEventCollector handler = new ValidationEventCollector();

        for (int i_message = 0; i_message < valid_message.length; ++i_message){
            for (int i_exception = 0; i_exception < valid_exception.length; ++i_exception){
                for (int i_locator = 0; i_locator < valid_locator.size(); ++i_locator){
                    ValidationEvent event = new MyValidationEvent(valid_exception[i_exception], 
                                           (ValidationEventLocator)valid_locator.get(i_locator),
                                            valid_message[i_message], ValidationEvent.ERROR);
                    try {
                        handler.handleEvent(event);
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
        ValidationEventCollector handler = new ValidationEventCollector();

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
     * <p>Assertion: handleEvent(ValidationEvent event): event severity is WARNING, handleEvent(event) is invoked to cover handling WARNINGs.
     *
     * <p>Tested member: {@code public boolean handleEvent(ValidationEvent event)}
     *
     * <p>Legacy test case: CtorHandle003
     */
    @Test
    public void CtorHandle003() throws Exception {
        ValidationEventCollector handler = new ValidationEventCollector();

        for (int i_message = 0; i_message < valid_message.length; ++i_message){
            for (int i_exception = 0; i_exception < valid_exception.length; ++i_exception){
                for (int i_locator = 0; i_locator < valid_locator.size(); ++i_locator){
                    ValidationEvent event = new MyValidationEvent(valid_exception[i_exception], 
                                           (ValidationEventLocator)valid_locator.get(i_locator),
                                            valid_message[i_message], ValidationEvent.WARNING);
                    try {
                        handler.handleEvent(event);
                    } catch (RuntimeException re){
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
        ValidationEventCollector handler = new ValidationEventCollector();
        try {
            boolean b = handler.handleEvent(null);
            log.println("handleEvent(null) returns " + b);
        } catch (RuntimeException e){
            log.println("handleEvent(null) throws " + e);
        }
        boolean he = handler.hasEvents();
        ValidationEvent event = new MyValidationEvent(valid_exception[0], 
                                (ValidationEventLocator)valid_locator.get(0),
                                 valid_message[0], ValidationEvent.FATAL_ERROR);
        try {
            if (handler.handleEvent(event) == true){
                throw new AssertionFailedError("handleEvent(event) with FATAL_ERROR event returns true after handleEvent(null)");
            }
        } catch (RuntimeException e){
        }
        ValidationEvent[] ve = handler.getEvents();
        if (ve.length == 0 || ve.length > 2){
            throw new AssertionFailedError("handleEvent(null), handleEvent(event), getEvents() returns array of length " + ve.length);
        }
        return;
    }

    /**
     * <p>Assertion: handleEvent(ValidationEvent event), event severity is: WARNING, ERROR, FATAL_ERROR, totally 6 events, getEvents() returns a copy
     * of all the collected errors and warnings.
     *
     * <p>Tested member: {@code public ValidationEvent[] getEvents()}
     *
     * <p>Legacy test case: CtorHandle005
     */
    @Test
    public void CtorHandle005() throws Exception {
        ValidationEvent[] handledEvents = null;
        ValidationEventCollector handler = new ValidationEventCollector();
        int[] severities = {ValidationEvent.FATAL_ERROR, ValidationEvent.WARNING, ValidationEvent.ERROR, ValidationEvent.FATAL_ERROR, ValidationEvent.WARNING, ValidationEvent.ERROR};
        for (int i = 0; i < severities.length; ++i){
            ValidationEvent event = new MyValidationEvent(valid_exception[0], 
                                    (ValidationEventLocator)valid_locator.get(0),
                                     valid_message[0], severities[i]);
            try {
                handler.handleEvent(event);
            } catch (RuntimeException e){
            }
            handledEvents = handler.getEvents();
            if (handledEvents.length != (i + 1)){
                throw new AssertionFailedError((i + 1) + " events were handled, getEvents() returns array of length " + handledEvents.length);
            }
        }
        handledEvents = handler.getEvents();
        int[] ss = {0, 0, 0};
        for (int i = 0; i < handledEvents.length; ++i){
            if (!valid_message[0].equals(handledEvents[i].getMessage())){
                throw new AssertionFailedError("handledEvents[i].getMessage() returns " + handledEvents[i].getMessage() + " instead of " + valid_message[0]);
            }
            int s = handledEvents[i].getSeverity();
            int j = (s == ValidationEvent.FATAL_ERROR ? 0 : (s == ValidationEvent.ERROR ? 1 : 2));
            ++ss[j];
        }
        if (ss[0] != 2 || ss[1] != 2 || ss[2] != 2){
            throw new AssertionFailedError("2 ERROR, 2 FATAL_ERROR, 2 WARNING events were registered, returned array contains events with wrong severities");
        }
        return;
    }

    /**
     * <p>Assertion: no events were handled, getEvents() returns an empty array if there weren't any.
     *
     * <p>Tested member: {@code public ValidationEvent[] getEvents()}
     *
     * <p>Legacy test case: CtorHandle006
     */
    @Test
    public void CtorHandle006() throws Exception {
        ValidationEventCollector handler = new ValidationEventCollector();
        if (handler.hasEvents()){
            throw new AssertionFailedError("no events are handled, hasEvents() returns true");
        }
        ValidationEvent[] handledEvents = handler.getEvents();
        if (handledEvents == null){
            throw new AssertionFailedError("no events were handled, getEvents() returns null instead of an empty array");
        }
        if (handledEvents.length > 0){
            throw new AssertionFailedError("no events are handled, getEvents() returns array of length " + handledEvents.length);
        }
        handler.reset();
        if (handler.hasEvents()){
            throw new AssertionFailedError("no events are handled, reset() is invoked, hasEvents() returns true");
        }
        handledEvents = handler.getEvents();
        if (handledEvents == null){
            throw new AssertionFailedError("no events were handled, reset() is invoked, getEvents() returns null instead of an empty array");
        }
        if (handledEvents.length > 0){
            throw new AssertionFailedError("no events are handled, reset() is invoked, getEvents() returns array of length " + handledEvents.length);
        }
        return;
    }

    /**
     * <p>Assertion: collector was cleared by reset(), getEvents() returns an empty array if there are not events collected.
     *
     * <p>Tested member: {@code public ValidationEvent[] getEvents()}
     *
     * <p>Legacy test case: CtorHandle007
     */
    @Test
    public void CtorHandle007() throws Exception {
        ValidationEventCollector handler = new ValidationEventCollector();
        ValidationEventCollector handler2 = new ValidationEventCollector();
        ValidationEvent[] handledEvents = null;
        int[] severities = {ValidationEvent.FATAL_ERROR, ValidationEvent.WARNING, ValidationEvent.ERROR};
        for (int i = 0; i < severities.length; ++i){
            ValidationEvent event = new MyValidationEvent(valid_exception[0], 
                                    (ValidationEventLocator)valid_locator.get(0),
                                     valid_message[0], severities[i]);
            ValidationEvent event2 = new MyValidationEvent(valid_exception[0], 
                                    (ValidationEventLocator)valid_locator.get(0),
                                     valid_message[0], severities[i]);
            try {
                handler.handleEvent(event);
                handler2.handleEvent(event2);
            } catch (RuntimeException e){
            }
            if (!handler.hasEvents()){
                throw new AssertionFailedError("event was handled, hasEvents() returns false");
            }
            handler.reset();
            if (handler.hasEvents()){
                throw new AssertionFailedError("collector was cleared by reset(), hasEvents() returns true");
            }
            handledEvents = handler.getEvents();
            if (handledEvents == null){
                throw new AssertionFailedError("collector was cleared by reset(), getEvents() returns null instead of an empty array");
            }
            if (handledEvents.length > 0){
                throw new AssertionFailedError("collector was cleared by reset(), getEvents() returns array of length " + handledEvents.length);
            }
        }
        if (!handler2.hasEvents()){
            throw new AssertionFailedError("several events were handled, hasEvents() returns false");
        }
        handler2.reset();
        if (handler2.hasEvents()){
            throw new AssertionFailedError("collector with several events was cleared by reset(), hasEvents() returns true");
        }
        handledEvents = handler2.getEvents();
        if (handledEvents == null){
            throw new AssertionFailedError("collector with several events was cleared by reset(), getEvents() returns null instead of an empty array");
        }
        if (handledEvents.length > 0){
            throw new AssertionFailedError("collector with several events was cleared by reset(), getEvents() returns array of length " + handledEvents.length);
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
