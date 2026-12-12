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

package javasoft.sqe.tests.api.jakarta.xml.bind.JAXBException;

import jakarta.xml.bind.JAXBException;
import java.io.PrintStream;
import java.io.ByteArrayOutputStream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * General tests of constructors and methods
 *
 * General tests of constructors and methods.
 *
 * <p>Tested class: {@code jakarta.xml.bind.JAXBException}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/JAXBException/JAXBException.test.xml}.
 *
 * <p>Test cases marked as deleted in the JavaTest test XML are kept as commented-out
 * code: Ctor019, Ctor020.
 */
@Tag("runtime")
@Tag("positive")
public class JAXBExceptionTest {

    static final String msg = "test message";
    static final String err = "error code";
    static final Throwable linkedException = new Throwable();

    // XXX - used only by test cases marked as deleted in the JavaTest test XML
    // public static class PrintStackTraceDetector extends Throwable {
    //     public boolean printStackTraceCalled;
    //     public void printStackTrace(java.io.PrintStream s) {
    //         printStackTraceCalled = true;
    //         super.printStackTrace(s);
    //     }
    //     public void printStackTrace() {
    //         printStackTraceCalled = true;
    //         super.printStackTrace();
    //     }
    // };

    /**
     * <p>Assertion: Construct a JAXBException with the specified detail message.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message)}
     *
     * <p>Legacy test case: Ctor001
     */
    @Test
    public void Ctor001() throws Exception {
        JAXBException je = new JAXBException(msg);
        if (je.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + je.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message)}
     *
     * <p>Legacy test case: Ctor002
     */
    @Test
    public void Ctor002() throws Exception {
        JAXBException je = new JAXBException(msg);
        if (je.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + je.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The linkedException will default to null.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message)}
     *
     * <p>Legacy test case: Ctor003
     */
    @Test
    public void Ctor003() throws Exception {
        JAXBException je = new JAXBException(msg);
        if (je.getLinkedException() != null) {
            throw new AssertionFailedError("getLinkedException() != null: \"" 
                               + je.getLinkedException() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a JAXBException with the specified detail message.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message, java.lang.String errorCode)}
     *
     * <p>Legacy test case: Ctor004
     */
    @Test
    public void Ctor004() throws Exception {
        JAXBException je = new JAXBException(msg, err);
        if (je.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + je.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a JAXBException with the specified errorCode.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message, java.lang.String errorCode)}
     *
     * <p>Legacy test case: Ctor005
     */
    @Test
    public void Ctor005() throws Exception {
        JAXBException je = new JAXBException(msg, err);
        if (je.getErrorCode() != err) {
            throw new AssertionFailedError("getErrorCode() != err: \"" 
                               + je.getErrorCode() + "\", expected is \"" + err + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The linkedException will default to null.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message, java.lang.String errorCode)}
     *
     * <p>Legacy test case: Ctor006
     */
    @Test
    public void Ctor006() throws Exception {
        JAXBException je = new JAXBException(msg, err);
        if (je.getLinkedException() != null) {
            throw new AssertionFailedError("getLinkedException() != null: \"" 
                               + je.getLinkedException() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a JAXBException with the specified detail message.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message, java.lang.String errorCode, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor007
     */
    @Test
    public void Ctor007() throws Exception {
        JAXBException je = new JAXBException(msg, err, linkedException);
        if (je.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + je.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a JAXBException with the specified errorCode.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message, java.lang.String errorCode, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor008
     */
    @Test
    public void Ctor008() throws Exception {
        JAXBException je = new JAXBException(msg, err, linkedException);
        if (je.getErrorCode() != err) {
            throw new AssertionFailedError("getErrorCode() != err: \"" 
                               + je.getErrorCode() + "\", expected is \"" + err + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a JAXBException with the specified linkedException.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message, java.lang.String errorCode, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor009
     */
    @Test
    public void Ctor009() throws Exception {
        JAXBException je = new JAXBException(msg, err, linkedException);
        if (je.getLinkedException() != linkedException) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + je.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a JAXBException with the specified detail message.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor010
     */
    @Test
    public void Ctor010() throws Exception {
        JAXBException je = new JAXBException(msg, linkedException);
        if (je.getMessage() != msg) {
            throw new AssertionFailedError("getMessage() != msg: \"" 
                               + je.getMessage() + "\", expected is \"" + msg + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor011
     */
    @Test
    public void Ctor011() throws Exception {
        JAXBException je = new JAXBException(msg, linkedException);
        if (je.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + je.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a JAXBException with the specified linkedException.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.String message, java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor012
     */
    @Test
    public void Ctor012() throws Exception {
        JAXBException je = new JAXBException(msg, linkedException);
        if (je.getLinkedException() != linkedException) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + je.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The detail message will default to null.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor013
     */
    @Test
    public void Ctor013() throws Exception {
        JAXBException je = new JAXBException(linkedException);
        if (je.getMessage() != null) {
            throw new AssertionFailedError("getMessage() != null: \"" 
                               + je.getMessage() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: The errorCode will default to null.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor014
     */
    @Test
    public void Ctor014() throws Exception {
        JAXBException je = new JAXBException(linkedException);
        if (je.getErrorCode() != null) {
            throw new AssertionFailedError("getErrorCode() != null: \"" 
                               + je.getErrorCode() + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Construct a JAXBException with the specified linkedException.
     *
     * <p>Tested member: {@code public JAXBException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor015
     */
    @Test
    public void Ctor015() throws Exception {
        JAXBException je = new JAXBException(linkedException);
        if (je.getLinkedException() != linkedException) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + je.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }

    /**
     * <p>Assertion: Returns a short description of this JAXBException.
     *
     * <p>Tested member: {@code public java.lang.String toString()}
     *
     * <p>Legacy test case: Ctor016
     */
    @Test
    public void Ctor016() throws Exception {
        JAXBException je = new JAXBException(msg, err, linkedException);
        String str = je.toString();

        if (str == null) {
            throw new AssertionFailedError("je.toString() returns null");
        }

        if (str.length() <= 0) {
            throw new AssertionFailedError("je.toString().length() returns " + str.length());
        }

        return;
    }

    /**
     * <p>Assertion: Add the linked exception.
     *
     * <p>Tested member: {@code public void setLinkedException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor017
     */
    @Test
    public void Ctor017() throws Exception {
        JAXBException je = new JAXBException(msg);

        je.setLinkedException(linkedException);
        if (je.getLinkedException() == null) {
            throw new AssertionFailedError("getLinkedException() == null");
        }

        return;
    }

    /**
     * <p>Assertion: A null value is permitted and indicates that the linked exception does
     * not exist or is unknown.
     *
     * <p>Tested member: {@code public void setLinkedException(java.lang.Throwable exception)}
     *
     * <p>Legacy test case: Ctor018
     */
    @Test
    public void Ctor018() throws Exception {
        JAXBException je = new JAXBException(linkedException);

        je.setLinkedException(null);
        if (je.getLinkedException() != null) {
            throw new AssertionFailedError("getLinkedException() != linkedException: \"" 
                               + je.getLinkedException() + "\", expected is \"" + linkedException + "\"");
        }

        return;
    }

    // XXX - marked as deleted (Deleted="true") in the JavaTest test XML; kept for reference
    // reason given in the test XML: The straightforward way to implement the functionality being tested is to use "Nested Exception" mechanism. But in this case printStackTrace() of nested exception is never called - so test is invalid
    // /**
    //  * <p>Assertion: Prints this JAXBException and its stack trace (including the stack trace of the linkedException if it is
    //  * non-null) to the PrintStream.
    //  *
    //  * <p>Tested member: {@code public void printStackTrace()}
    //  *
    //  * <p>Legacy test case: Ctor019
    //  */
    // @Test
    // public void Ctor019() throws Exception {
    //     PrintStackTraceDetector linkedException = new PrintStackTraceDetector();
    //     JAXBException je = new JAXBException(linkedException);
    //
    //     je.printStackTrace();
    //     if (!linkedException.printStackTraceCalled) {
    //         throw new AssertionFailedError("printStackTrace() of the linked exception has not been called");
    //     }
    //
    //     return;
    // }

    // XXX - marked as deleted (Deleted="true") in the JavaTest test XML; kept for reference
    // reason given in the test XML: The straightforward way to implement the functionality being tested is to use "Nested Exception" mechanism. But in this case printStackTrace() of nested exception is never called - so test is invalid
    // /**
    //  * <p>Assertion: Prints this JAXBException and its stack trace (including the stack trace of the linkedException if it is
    //  * non-null) to the PrintStream.
    //  *
    //  * <p>Tested member: {@code public void printStackTrace(java.io.PrintStream s)}
    //  *
    //  * <p>Legacy test case: Ctor020
    //  */
    // @Test
    // public void Ctor020() throws Exception {
    //     PrintStackTraceDetector linkedException = new PrintStackTraceDetector();
    //     JAXBException je = new JAXBException(linkedException);
    //     ByteArrayOutputStream baos = new ByteArrayOutputStream();
    //     PrintStream ps = new PrintStream(baos);
    //
    //     je.printStackTrace(ps);
    //     ps.close();
    //     if (!linkedException.printStackTraceCalled) {
    //         throw new AssertionFailedError("printStackTrace(PrintStream) of the linked exception has not been called");
    //     }
    //
    //     return;
    // }

    /**
     * <p>Assertion: Prints this JAXBException and its stack trace to the PrintStream.
     *
     * <p>Tested member: {@code public void printStackTrace(java.io.PrintStream s)}
     *
     * <p>Legacy test case: Ctor021
     */
    @Test
    public void Ctor021() throws Exception {
        JAXBException je = new JAXBException(msg);
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);

        je.printStackTrace(ps);
        ps.close();
        if (baos.size() <= 0) {
            throw new AssertionFailedError("no bytes were written to the stream");
        }

        return;
    }
}
