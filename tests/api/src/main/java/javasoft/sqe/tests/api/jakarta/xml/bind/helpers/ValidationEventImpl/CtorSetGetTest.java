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

package javasoft.sqe.tests.api.jakarta.xml.bind.helpers.ValidationEventImpl;

import java.util.Arrays;
import jakarta.xml.bind.helpers.ValidationEventImpl;
import jakarta.xml.bind.ValidationEventLocator;
import jakarta.xml.bind.ValidationEvent;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Constructor, setXXX, getXXX tests
 *
 * Constructor, getLinkedException, getLocator, getMessage, getSeverity,
 * setLinkedException, setLocator, setMessage, setSeverity tests.
 *
 * <p>Tested class: {@code jakarta.xml.bind.helpers.ValidationEventImpl}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/helpers/ValidationEventImpl/CtorSetGet.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class CtorSetGetTest {

    int[] valid_severity = {ValidationEvent.ERROR, ValidationEvent.FATAL_ERROR, ValidationEvent.WARNING};
    {
        Arrays.sort( valid_severity );
    }
    int[] invalid_severity = {3, -1, 65535};
    {
        for( int i = 0; i < invalid_severity.length; i++){
            while( Arrays.binarySearch( valid_severity, invalid_severity[i] ) >= 0 )
                invalid_severity[i]++;
        }
    }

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
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator): no exception is thrown if all arguments are non-null, valid.
     *
     * <p>Tested member: {@code public ValidationEventImpl(int _severity, java.lang.String _message, ValidationEventLocator _locator)}
     *
     * <p>Legacy test case: CtorSetGet001
     */
    @Test
    public void CtorSetGet001() throws Exception {
        for (int i_severity = 0; i_severity < valid_severity.length; ++i_severity){
            for (int i_message = 0; i_message < valid_message.length; ++i_message){
                for (int i_locator = 0; i_locator < valid_locator.length; ++i_locator){
                    ValidationEventImpl event = new ValidationEventImpl(valid_severity[i_severity], valid_message[i_message],
                         valid_locator[i_locator]);
                    if (event.getSeverity() != valid_severity[i_severity]){
                        throw new AssertionFailedError("ValidationEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] +
                        "\", non-null locator):  getSeverity() returns " + event.getSeverity());
                    }
                    if (!valid_message[i_message].equals(event.getMessage())){
                        throw new AssertionFailedError("ValidationEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] +
                        "\", non-null locator):  getMessage() returns " + event.getMessage());
                    }
                    ValidationEventLocator locator = event.getLocator();
                    if (locator.getOffset() != 10 || locator.getLineNumber() != 10 || locator.getColumnNumber() != 10){
                        throw new AssertionFailedError("ValidationEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] +
                        "\", non-null locator):  getLocator() returns wrong object");
                    }
                    if (event.getLinkedException() != null){
                        throw new AssertionFailedError("ValidationEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] +
                        "\", non-null locator):  getLinkedException() returns non-null value");
                    }
                }
            }
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator) with all arguments non-null, valid: setMessage(valid_value) does not
     * cause problems.
     *
     * <p>Tested member: {@code public void setSeverity(int _severity)}
     *
     * <p>Legacy test case: CtorSetGet002
     */
    @Test
    public void CtorSetGet002() throws Exception {
        for (int i_severity = 0; i_severity < valid_severity.length; ++i_severity){
            ValidationEventImpl event = new ValidationEventImpl(valid_severity[0], valid_message[0], valid_locator[0]);
            event.setSeverity(valid_severity[i_severity]);
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator) with all arguments non-null, valid: setMessage(valid_value)
     * does not cause problems.
     *
     * <p>Tested member: {@code public void setMessage(java.lang.String _message)}
     *
     * <p>Legacy test case: CtorSetGet003
     */
    @Test
    public void CtorSetGet003() throws Exception {
        for (int i_message = 0; i_message < valid_message.length; ++i_message){
            ValidationEventImpl event = new ValidationEventImpl(valid_severity[0], valid_message[0], valid_locator[0]);
            event.setMessage(valid_message[i_message]);
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator) with all arguments non-null, valid: setLinkedException(valid_value)
     * does not cause problems.
     *
     * <p>Tested member: {@code public void setLinkedException(java.lang.Throwable _linkedException)}
     *
     * <p>Legacy test case: CtorSetGet004
     */
    @Test
    public void CtorSetGet004() throws Exception {
        for (int i_exception = 0; i_exception < valid_exception.length; ++i_exception){
            ValidationEventImpl event = new ValidationEventImpl(valid_severity[0], valid_message[0], valid_locator[0]);
            event.setLinkedException(valid_exception[i_exception]);
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator) with all arguments non-null, valid: setLocator(valid_value)
     * does not cause problems.
     *
     * <p>Tested member: {@code public void setLocator(ValidationEventLocator _locator)}
     *
     * <p>Legacy test case: CtorSetGet005
     */
    @Test
    public void CtorSetGet005() throws Exception {
        for (int i_locator = 0; i_locator < valid_locator.length; ++i_locator){
            ValidationEventImpl event = new ValidationEventImpl(valid_severity[0], valid_message[0], valid_locator[0]);
            event.setLocator(valid_locator[i_locator]);
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator, Throwable): no exception is thrown if all arguments are non-null, valid.
     *
     * <p>Tested member: {@code public ValidationEventImpl(int _severity, java.lang.String _message, ValidationEventLocator _locator, java.lang.Throwable _linkedException)}
     *
     * <p>Legacy test case: CtorSetGet101
     */
    @Test
    public void CtorSetGet101() throws Exception {
        for (int i_severity = 0; i_severity < valid_severity.length; ++i_severity){
            for (int i_message = 0; i_message < valid_message.length; ++i_message){
                for (int i_locator = 0; i_locator < valid_locator.length; ++i_locator){
                    for (int i_exception = 0; i_exception < valid_exception.length; ++i_exception){
                        ValidationEventImpl event = new ValidationEventImpl(valid_severity[i_severity], valid_message[i_message],
                            valid_locator[i_locator], valid_exception[i_exception]);
                        if (event.getSeverity() != valid_severity[i_severity]){
                            throw new AssertionFailedError("ValidationEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] +
                            "\", non-null locator, non-null exception):  getSeverity() returns " + event.getSeverity());
                        }
                        if (!valid_message[i_message].equals(event.getMessage())){
                            throw new AssertionFailedError("ValidationEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] +
                            "\", non-null locator, non-null exception):  getMessage() returns " + event.getMessage());
                        }
                        ValidationEventLocator locator = event.getLocator();
                        if (locator.getOffset() != 10 || locator.getLineNumber() != 10 || locator.getColumnNumber() != 10){
                            throw new AssertionFailedError("ValidationEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] +
                            "\", non-null locator, non-null exception):  getLocator() returns wrong object");
                        }
                        Throwable e = event.getLinkedException();
                        if (!(valid_exception[i_exception].getClass().isInstance(e)) || !(e.getMessage().equals(valid_exception[i_exception].getMessage()))){
                            throw new AssertionFailedError("ValidationEventImpl(" + valid_severity[i_severity] + ", \"" + valid_message[i_message] +
                            "\", non-null locator, non-null exception):  getLinkedException() returns wrong value");
                        }
                    }
                }
            }
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator, Throwable) with all arguments non-null, valid: setMessage(valid_value) does not
     * cause problems.
     *
     * <p>Tested member: {@code public void setSeverity(int _severity)}
     *
     * <p>Legacy test case: CtorSetGet102
     */
    @Test
    public void CtorSetGet102() throws Exception {
        for (int i_severity = 0; i_severity < valid_severity.length; ++i_severity){
            ValidationEventImpl event = new ValidationEventImpl(valid_severity[0], valid_message[0], valid_locator[0], valid_exception[0]);
            event.setSeverity(valid_severity[i_severity]);
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator, Throwable) with all arguments non-null, valid: setMessage(valid_value)
     * does not cause problems.
     *
     * <p>Tested member: {@code public void setMessage(java.lang.String _message)}
     *
     * <p>Legacy test case: CtorSetGet103
     */
    @Test
    public void CtorSetGet103() throws Exception {
        for (int i_message = 0; i_message < valid_message.length; ++i_message){
            ValidationEventImpl event = new ValidationEventImpl(valid_severity[0], valid_message[0], valid_locator[0], valid_exception[0]);
            event.setMessage(valid_message[i_message]);
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator, Throwable) with all arguments non-null, valid: setLinkedException(valid_value)
     * does not cause problems.
     *
     * <p>Tested member: {@code public void setLinkedException(java.lang.Throwable _linkedException)}
     *
     * <p>Legacy test case: CtorSetGet104
     */
    @Test
    public void CtorSetGet104() throws Exception {
        for (int i_exception = 0; i_exception < valid_exception.length; ++i_exception){
            ValidationEventImpl event = new ValidationEventImpl(valid_severity[0], valid_message[0], valid_locator[0], valid_exception[0]);
            event.setLinkedException(valid_exception[i_exception]);
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int, String, ValidationEventLocator, Throwable) with all arguments non-null, valid: setLocator(valid_value)
     * does not cause problems.
     *
     * <p>Tested member: {@code public void setLocator(ValidationEventLocator _locator)}
     *
     * <p>Legacy test case: CtorSetGet105
     */
    @Test
    public void CtorSetGet105() throws Exception {
        for (int i_locator = 0; i_locator < valid_locator.length; ++i_locator){
            ValidationEventImpl event = new ValidationEventImpl(valid_severity[0], valid_message[0], valid_locator[0], valid_exception[0]);
            event.setLocator(valid_locator[i_locator]);
        }
        return;
    }

    /**
     * <p>Assertion: ValidationEventImpl(int _severity, String _message, ValidationEventLocator _locator) Throws: IllegalArgumentException - if an illegal severity field is supplied
     *
     * <p>Legacy test case: Ctor3_IAE
     */
    @Test
    public void Ctor3_IAE() throws Exception {
        for( int i = 0; i < invalid_severity.length; i++)
            try {
                new ValidationEventImpl( invalid_severity[i], null, null );
                throw new AssertionFailedError("expected IllegalArgumentException was not thrown");
            } catch(IllegalArgumentException e) {}
        return;

    }

    /**
     * <p>Assertion: ValidationEventImpl(int _severity, String _message, ValidationEventLocator _locator, Throwable _linkedException) Throws: IllegalArgumentException - if an illegal severity field is supplied
     *
     * <p>Legacy test case: Ctor4_IAE
     */
    @Test
    public void Ctor4_IAE() throws Exception {
        for( int i = 0; i < invalid_severity.length; i++)
            try {
                new ValidationEventImpl( invalid_severity[i], null, null, null );
                throw new AssertionFailedError("expected IllegalArgumentException was not thrown");
            } catch(IllegalArgumentException e) {}
        return;

    }

    /**
     * <p>Assertion: setSeverity(int _severity) Throws: IllegalArgumentException - if an illegal severity field is supplied
     *
     * <p>Legacy test case: SetSeverity_IAE
     */
    @Test
    public void SetSeverity_IAE() throws Exception {
        for( int i = 0; i < invalid_severity.length; i++)
            try {
                new ValidationEventImpl( valid_severity[0], null, null ).setSeverity( invalid_severity[i] );
                throw new AssertionFailedError("expected IllegalArgumentException was not thrown");
            } catch(IllegalArgumentException e) {}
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
