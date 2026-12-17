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

package javasoft.sqe.tests.api.jakarta.xml.bind.PropertyException;

import jakarta.xml.bind.PropertyException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * General tests of constructors and methods
 *
 * General tests of constructors and methods.
 *
 * <p>Tested class: {@code jakarta.xml.bind.PropertyException}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/PropertyException/PropertyException.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class PropertyExceptionTest {

    static final String msg = "test message";
    static final String err = "error code";
    static final Throwable linkedException = new Throwable();

    class ToStringDetector {
        String str;
        public boolean detected;
        public ToStringDetector(String str) {
            this.str = str;
        }
        public String toString() {
            detected = true;
            return str;
        }

    }

    /**
     * <p>Assertion: Construct a PropertyException with the specified detail message.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message)}
     *
     * <p>Legacy test case: Ctor001
     */
    @Test
    public void Ctor001() throws Exception {
        PropertyException pe = new PropertyException(msg);
        if (pe.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + pe.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message)}
     *
     * <p>Legacy test case: Ctor002
     */
    @Test
    public void Ctor002() throws Exception {
        PropertyException pe = new PropertyException(msg);
        if (pe.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + pe.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The linkedException will default to null.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message)}
     *
     * <p>Legacy test case: Ctor003
     */
    @Test
    public void Ctor003() throws Exception {
        PropertyException pe = new PropertyException(msg);
        if (pe.getLinkedException() != null) {
            throw new AssertionFailedError("getLinkedException() != null: \"" 
                               + pe.getLinkedException() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a PropertyException with the specified detail message.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message, java.lang.String errorCode)}
     *
     * <p>Legacy test case: Ctor004
     */
    @Test
    public void Ctor004() throws Exception {
        PropertyException pe = new PropertyException(msg, err);
        if (pe.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + pe.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a PropertyException with the specified errorCode.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message, java.lang.String errorCode)}
     *
     * <p>Legacy test case: Ctor005
     */
    @Test
    public void Ctor005() throws Exception {
        PropertyException pe = new PropertyException(msg, err);
        if (pe.getErrorCode() != err) {
            throw new AssertionFailedError("getErrorCode() != err: \"" 
                               + pe.getErrorCode() + "\", expected is \"" + err + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The linkedException will default to null.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message, java.lang.String errorCode)}
     *
     * <p>Legacy test case: Ctor006
     */
    @Test
    public void Ctor006() throws Exception {
        PropertyException pe = new PropertyException(msg, err);
        if (pe.getLinkedException() != null) {
            throw new AssertionFailedError("getLinkedException() != null: \"" 
                               + pe.getLinkedException() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a PropertyException with the specified detail message.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message, java.lang.String errorCode, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor007
     */
    @Test
    public void Ctor007() throws Exception {
        PropertyException pe = new PropertyException(msg, err, linkedException);
        if (pe.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + pe.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a PropertyException with the specified errorCode.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message, java.lang.String errorCode, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor008
     */
    @Test
    public void Ctor008() throws Exception {
        PropertyException pe = new PropertyException(msg, err, linkedException);
        if (pe.getErrorCode() != err) {
            throw new AssertionFailedError("getErrorCode() != err: \"" 
                               + pe.getErrorCode() + "\", expected is \"" + err + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a PropertyException with the specified linkedException.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message, java.lang.String errorCode, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor009
     */
    @Test
    public void Ctor009() throws Exception {
        PropertyException pe = new PropertyException(msg, err, linkedException);
        if (pe.getLinkedException() != linkedException) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + pe.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a PropertyException with the specified detail message.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor010
     */
    @Test
    public void Ctor010() throws Exception {
        PropertyException pe = new PropertyException(msg, linkedException);
        if (pe.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + pe.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor011
     */
    @Test
    public void Ctor011() throws Exception {
        PropertyException pe = new PropertyException(msg, linkedException);
        if (pe.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + pe.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a PropertyException with the specified linkedException.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String message, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor012
     */
    @Test
    public void Ctor012() throws Exception {
        PropertyException pe = new PropertyException(msg, linkedException);
        if (pe.getLinkedException() != linkedException) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + pe.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The detail message will default to null.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor013
     */
    @Test
    public void Ctor013() throws Exception {
        PropertyException pe = new PropertyException(linkedException);
        if (pe.getMessage() != null) {
            throw new AssertionFailedError("getMessage() != null: \"" 
                               + pe.getMessage() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor014
     */
    @Test
    public void Ctor014() throws Exception {
        PropertyException pe = new PropertyException(linkedException);
        if (pe.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + pe.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a PropertyException with the specified linkedException.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor015
     */
    @Test
    public void Ctor015() throws Exception {
        PropertyException pe = new PropertyException(linkedException);
        if (pe.getLinkedException() != linkedException) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + pe.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a PropertyException with the message field set based on the name of the
     * property and value.toString().
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String name, java.lang.Object value)}
     *
     * <p>Legacy test case: Ctor016
     */
    @Test
    public void Ctor016() throws Exception {
        ToStringDetector tsd = new ToStringDetector("Ctor016");
        PropertyException pe = new PropertyException(msg, tsd);
        if (!tsd.detected) {
            throw new AssertionFailedError("constructor PropertyException(msg, tsd) does not call"
                               + "tsd.toString() method");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String name, java.lang.Object value)}
     *
     * <p>Legacy test case: Ctor017
     */
    @Test
    public void Ctor017() throws Exception {
        PropertyException pe = new PropertyException(msg, new Object());
        if (pe.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + pe.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The linkedException will default to null.
     *
     * <p>Tested member: {@code public PropertyException(java.lang.String name, java.lang.Object value)}
     *
     * <p>Legacy test case: Ctor018
     */
    @Test
    public void Ctor018() throws Exception {
        PropertyException pe = new PropertyException(msg, new Object());
        if (pe.getLinkedException() != null) {
            throw new AssertionFailedError("getLinkedException() != null: \"" 
                               + pe.getLinkedException() + "\"");
        }

        return;
    }
}
