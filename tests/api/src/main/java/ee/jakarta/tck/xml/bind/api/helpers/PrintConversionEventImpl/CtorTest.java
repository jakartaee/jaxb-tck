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

package javasoft.sqe.tests.api.jakarta.xml.bind.helpers.PrintConversionEventImpl;

import jakarta.xml.bind.helpers.PrintConversionEventImpl;
import jakarta.xml.bind.ValidationEventLocator;
import jakarta.xml.bind.ValidationEvent;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Constructor tests
 *
 * Constructor tests.
 *
 * <p>Tested class: {@code jakarta.xml.bind.helpers.PrintConversionEventImpl}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/helpers/PrintConversionEventImpl/Ctor.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class CtorTest {

    int[] valid_severity = {ValidationEvent.ERROR, ValidationEvent.FATAL_ERROR, ValidationEvent.WARNING};
    int[] invalid_severity = {3, -1, 65535};

    ValidationEventLocator[] valid_locator = null;
    {
        try {
            valid_locator = new ValidationEventLocator[] {new MyValidationEventLocator(new java.net.URL("http://www.sun.com"), 10, 10, 10, null, null)};
        } catch (java.net.MalformedURLException me) {
            throw new RuntimeException(me.toString());
        }
    }
    ValidationEventLocator[] invalid_locator = {null};

    Throwable[] valid_exception = {new Error("error"), new Exception("exception"), 
        new RuntimeException("runtime exception"), new Throwable("throwable")};
    Throwable[] invalid_exception = {null};

    String[] valid_message = {"error"};
    String[] invalid_message = {"", null};

    /**
     * <p>Assertion: PrintConversionEventImpl(int, String, ValidationEventLocator): no exception is thrown if all arguments are non-null, valid.
     *
     * <p>Tested member: {@code public PrintConversionEventImpl(int _severity, java.lang.String _message, ValidationEventLocator _locator)}
     *
     * <p>Legacy test case: Ctor001
     */
    @Test
    public void Ctor001() throws Exception {
        for (int i_severity = 0; i_severity < valid_severity.length; ++i_severity){
            for (int i_message = 0; i_message < valid_message.length; ++i_message){
                for (int i_locator = 0; i_locator < valid_locator.length; ++i_locator){
                    PrintConversionEventImpl event = new PrintConversionEventImpl(valid_severity[i_severity], valid_message[i_message], 
                         valid_locator[i_locator]);
                    if (event.getSeverity() != valid_severity[i_severity]){
                        throw new AssertionFailedError("PrintConversionEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] + 
                        "\", non-null locator):  getSeverity() returns " + event.getSeverity());
                    }
                    if (!valid_message[i_message].equals(event.getMessage())){
                        throw new AssertionFailedError("PrintConversionEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] + 
                        "\", non-null locator):  getMessage() returns " + event.getMessage());
                    }
                    ValidationEventLocator locator = event.getLocator();
                    if (locator.getOffset() != 10 || locator.getLineNumber() != 10 || locator.getColumnNumber() != 10){
                        throw new AssertionFailedError("PrintConversionEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] + 
                        "\", non-null locator):  getLocator() returns wrong object");
                    }
                    if (event.getLinkedException() != null){
                        throw new AssertionFailedError("PrintConversionEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] + 
                        "\", non-null locator):  getLinkedException() returns non-null value");
                    }
                }
            }
        }    
        return;
    }

    /**
     * <p>Assertion: PrintConversionEventImpl(int, String, ValidationEventLocator, Throwable): no exception is thrown if all arguments are non-null, valid.
     *
     * <p>Tested member: {@code public PrintConversionEventImpl(int _severity, java.lang.String _message, ValidationEventLocator _locator, java.lang.Throwable _linkedException)}
     *
     * <p>Legacy test case: Ctor101
     */
    @Test
    public void Ctor101() throws Exception {
        for (int i_severity = 0; i_severity < valid_severity.length; ++i_severity){
            for (int i_message = 0; i_message < valid_message.length; ++i_message){
                for (int i_locator = 0; i_locator < valid_locator.length; ++i_locator){
                    for (int i_exception = 0; i_exception < valid_exception.length; ++i_exception){
                        PrintConversionEventImpl event = new PrintConversionEventImpl(valid_severity[i_severity], valid_message[i_message], 
                            valid_locator[i_locator], valid_exception[i_exception]);
                        if (event.getSeverity() != valid_severity[i_severity]){
                            throw new AssertionFailedError("PrintConversionEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] + 
                            "\", non-null locator, non-null exception):  getSeverity() returns " + event.getSeverity());
                        }
                        if (!valid_message[i_message].equals(event.getMessage())){
                            throw new AssertionFailedError("PrintConversionEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] + 
                            "\", non-null locator, non-null exception):  getMessage() returns " + event.getMessage());
                        }
                        ValidationEventLocator locator = event.getLocator();
                        if (locator.getOffset() != 10 || locator.getLineNumber() != 10 || locator.getColumnNumber() != 10){
                            throw new AssertionFailedError("PrintConversionEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] + 
                            "\", non-null locator, non-null exception):  getLocator() returns wrong object");
                        }
                        Throwable e = event.getLinkedException();
                        if (!(valid_exception[i_exception].getClass().isInstance(e)) || !(e.getMessage().equals(valid_exception[i_exception].getMessage()))){
                            throw new AssertionFailedError("PrintConversionEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] + 
                            "\", non-null locator, non-null exception):  getLinkedException() returns wrong value");
                        }
                    }
                }
            }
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
