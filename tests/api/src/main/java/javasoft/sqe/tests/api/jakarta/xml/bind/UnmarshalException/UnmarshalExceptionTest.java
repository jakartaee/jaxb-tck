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

package javasoft.sqe.tests.api.jakarta.xml.bind.UnmarshalException;

import jakarta.xml.bind.UnmarshalException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * General tests of constructors and methods
 *
 * General tests of constructors and methods.
 *
 * <p>Tested class: {@code jakarta.xml.bind.UnmarshalException}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/UnmarshalException/UnmarshalException.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class UnmarshalExceptionTest {

    static final String msg = "test message";
    static final String err = "error code";
    static final Throwable linkedException = new Throwable();

    /**
     * <p>Assertion: Construct a UnmarshalException with the specified detail message.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message)}
     *
     * <p>Legacy test case: Ctor001
     */
    @Test
    public void Ctor001() throws Exception {
        UnmarshalException me = new UnmarshalException(msg);
        if (me.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + me.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message)}
     *
     * <p>Legacy test case: Ctor002
     */
    @Test
    public void Ctor002() throws Exception {
        UnmarshalException me = new UnmarshalException(msg);
        if (me.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + me.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The linkedException will default to null.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message)}
     *
     * <p>Legacy test case: Ctor003
     */
    @Test
    public void Ctor003() throws Exception {
        UnmarshalException me = new UnmarshalException(msg);
        if (me.getLinkedException() != null) {
            throw new AssertionFailedError("getLinkedException() != null: \"" 
                               + me.getLinkedException() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a UnmarshalException with the specified detail message.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message, java.lang.String errorCode)}
     *
     * <p>Legacy test case: Ctor004
     */
    @Test
    public void Ctor004() throws Exception {
        UnmarshalException me = new UnmarshalException(msg, err);
        if (me.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + me.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a UnmarshalException with the specified errorCode.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message, java.lang.String errorCode)}
     *
     * <p>Legacy test case: Ctor005
     */
    @Test
    public void Ctor005() throws Exception {
        UnmarshalException me = new UnmarshalException(msg, err);
        if (me.getErrorCode() != err) {
            throw new AssertionFailedError("getErrorCode() != err: \"" 
                               + me.getErrorCode() + "\", expected is \"" + err + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The linkedException will default to null.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message, java.lang.String errorCode)}
     *
     * <p>Legacy test case: Ctor006
     */
    @Test
    public void Ctor006() throws Exception {
        UnmarshalException me = new UnmarshalException(msg, err);
        if (me.getLinkedException() != null) {
            throw new AssertionFailedError("getLinkedException() != null: \"" 
                               + me.getLinkedException() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a UnmarshalException with the specified detail message.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message, java.lang.String errorCode, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor007
     */
    @Test
    public void Ctor007() throws Exception {
        UnmarshalException me = new UnmarshalException(msg, err, linkedException);
        if (me.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + me.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a UnmarshalException with the specified errorCode.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message, java.lang.String errorCode, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor008
     */
    @Test
    public void Ctor008() throws Exception {
        UnmarshalException me = new UnmarshalException(msg, err, linkedException);
        if (me.getErrorCode() != err) {
            throw new AssertionFailedError("getErrorCode() != err: \"" 
                               + me.getErrorCode() + "\", expected is \"" + err + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a UnmarshalException with the specified linkedException.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message, java.lang.String errorCode, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor009
     */
    @Test
    public void Ctor009() throws Exception {
        UnmarshalException me = new UnmarshalException(msg, err, linkedException);
        if (me.getLinkedException() != linkedException) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + me.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a UnmarshalException with the specified detail message.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor010
     */
    @Test
    public void Ctor010() throws Exception {
        UnmarshalException me = new UnmarshalException(msg, linkedException);
        if (me.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + me.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor011
     */
    @Test
    public void Ctor011() throws Exception {
        UnmarshalException me = new UnmarshalException(msg, linkedException);
        if (me.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + me.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a UnmarshalException with the specified linkedException.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.String message, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor012
     */
    @Test
    public void Ctor012() throws Exception {
        UnmarshalException me = new UnmarshalException(msg, linkedException);
        if (me.getLinkedException() != linkedException) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + me.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The detail message will default to null.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor013
     */
    @Test
    public void Ctor013() throws Exception {
        UnmarshalException me = new UnmarshalException(linkedException);
        if (me.getMessage() != null) {
            throw new AssertionFailedError("getMessage() != null: \"" 
                               + me.getMessage() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor014
     */
    @Test
    public void Ctor014() throws Exception {
        UnmarshalException me = new UnmarshalException(linkedException);
        if (me.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + me.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a UnmarshalException with the specified linkedException.
     *
     * <p>Tested member: {@code public UnmarshalException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor015
     */
    @Test
    public void Ctor015() throws Exception {
        UnmarshalException me = new UnmarshalException(linkedException);
        if (me.getLinkedException() != linkedException) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + me.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }
}
