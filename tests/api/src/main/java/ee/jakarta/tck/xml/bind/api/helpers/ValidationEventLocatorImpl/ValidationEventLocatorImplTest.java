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

package javasoft.sqe.tests.api.jakarta.xml.bind.helpers.ValidationEventLocatorImpl;

import java.net.URL;
import java.net.MalformedURLException;
import jakarta.xml.bind.helpers.ValidationEventLocatorImpl;
import jakarta.xml.bind.ValidationEventLocator;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.FactoryConfigurationError;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Node;
import org.xml.sax.Locator;
import org.xml.sax.helpers.LocatorImpl;
import org.xml.sax.SAXParseException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * General tests of constructors and methods
 *
 * General tests of constructors and methods.
 *
 * <p>Tested class: {@code jakarta.xml.bind.helpers.ValidationEventLocatorImpl}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/helpers/ValidationEventLocatorImpl/ValidationEventLocatorImpl.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class ValidationEventLocatorImplTest {

    void assertT( boolean val, String msg ){
        if( !val )
            throw new RuntimeException(msg);
    }



    /**
     * <p>Assertion: Construct a ValidationEventLocatorImpl without any specified parameters.
     * So all parameters are unavailable.
     *
     * <p>Tested member: {@code public ValidationEventLocatorImpl()}
     *
     * <p>Legacy test case: Ctor001
     */
    @Test
    public void Ctor001() throws Exception {
        ValidationEventLocator vel = new ValidationEventLocatorImpl();

        String result = "";

        if (vel.getColumnNumber() != -1) {
            result += "; getColumnNumber() != -1: " + vel.getColumnNumber();
        }

        if (vel.getLineNumber() != -1) {
            result += "; getLineNumber() != -1: " + vel.getLineNumber();
        }

        if (vel.getNode() != null) {
            result += "; getNode() != null: " + vel.getNode();
        }

        if (vel.getObject() != null) {
            result += "; getObject() != null: " + vel.getObject();
        }

        if (vel.getOffset() != -1) {
            result += "; getOffset() != -1: " + vel.getOffset();
        }

        if (vel.getURL() != null) {
            result += "; getURL() != null: " + vel.getURL();
        }

        if (result.length() > 0) {
            throw new AssertionFailedError(result.substring(2));
        }

        return;
    }

    /**
     * <p>Assertion: Constructs an object from an org.xml.sax.Locator.
     * ColumnNumber and LineNumber are available from the locator.
     *
     * <p>Tested member: {@code public ValidationEventLocatorImpl(org.xml.sax.Locator loc)}
     *
     * <p>Legacy test case: Ctor002
     */
    @Test
    public void Ctor002() throws Exception {
        LocatorImpl locator = new LocatorImpl();
        locator.setColumnNumber(1);
        locator.setLineNumber(2);
        ValidationEventLocator vel = new ValidationEventLocatorImpl(locator);

        String result = "";

        if (vel.getColumnNumber() != 1) {
            result += "; getColumnNumber() != 1: " + vel.getColumnNumber();
        }

        if (vel.getLineNumber() != 2) {
            result += "; getLineNumber() != 2: " + vel.getLineNumber();
        }

        if (result.length() > 0) {
            throw new AssertionFailedError(result.substring(2));
        }

        return;
    }

    /**
     * <p>Assertion: Constructs an object that points to a DOM Node.
     * Node is available.
     *
     * <p>Tested member: {@code public ValidationEventLocatorImpl(org.w3c.dom.Node _node)}
     *
     * <p>Legacy test case: Ctor003
     */
    @Test
    public void Ctor003() throws Exception {
        Node node;

        try {
            node = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        } catch (FactoryConfigurationError fce) {
            throw new AssertionFailedError(fce.toString());
        } catch (ParserConfigurationException pce) {
            throw new AssertionFailedError(pce.toString());
        }

        ValidationEventLocator vel = new ValidationEventLocatorImpl(node);

        if (vel.getNode() != node) {
            throw new AssertionFailedError("getNode() returns " + vel.getNode() + ", expected is " + node);
        }

        return;
    }

    /**
     * <p>Assertion: Constructs an object that points to a Jakarta XML Binding content object.
     * Object parameter is available.
     *
     * <p>Tested member: {@code public ValidationEventLocatorImpl(java.lang.Object _object)}
     *
     * <p>Legacy test case: Ctor004
     */
    @Test
    public void Ctor004() throws Exception {
        Object obj = new Object();

        ValidationEventLocator vel = new ValidationEventLocatorImpl(obj);

        if (vel.getObject() != obj) {
            throw new AssertionFailedError("getObject() returns " + vel.getObject() + ", expected is " + obj);
        }

        return;
    }

    /**
     * <p>Assertion: Constructs an object from the location information of a SAXParseException.
     * ColumnNumber and LineNumber are available from the SAXParseException.
     *
     * <p>Tested member: {@code public ValidationEventLocatorImpl(org.xml.sax.SAXParseException e)}
     *
     * <p>Legacy test case: Ctor005
     */
    @Test
    public void Ctor005() throws Exception {
        SAXParseException spe = new SAXParseException("message", "publicId", "systemId", 3, 2);
        ValidationEventLocator vel = new ValidationEventLocatorImpl(spe);

        String result = "";

        if (vel.getColumnNumber() != 2) {
            result += "; getColumnNumber() != 2: " + vel.getColumnNumber();
        }

        if (vel.getLineNumber() != 3) {
            result += "; getLineNumber() != 3: " + vel.getLineNumber();
        }

        if (result.length() > 0) {
            throw new AssertionFailedError(result.substring(2));
        }

        return;
    }

    /**
     * <p>Assertion: Sets the column number.
     *
     * <p>Tested member: {@code public void setColumnNumber(int _columnNumber)}
     *
     * <p>Legacy test case: Set001
     */
    @Test
    public void Set001() throws Exception {
        ValidationEventLocatorImpl vel = new ValidationEventLocatorImpl();

        vel.setColumnNumber(3);

        if (vel.getColumnNumber() != 3) {
            throw new AssertionFailedError("getColumnNumber() != 3: " + vel.getColumnNumber());
        }

        return;
    }

    /**
     * <p>Assertion: Sets the line number.
     *
     * <p>Tested member: {@code public void setLineNumber(int _lineNumber)}
     *
     * <p>Legacy test case: Set002
     */
    @Test
    public void Set002() throws Exception {
        ValidationEventLocatorImpl vel = new ValidationEventLocatorImpl();

        vel.setLineNumber(2);

        if (vel.getLineNumber() != 2) {
            throw new AssertionFailedError("getLineNumber() != 2: " + vel.getLineNumber());
        }

        return;
    }

    /**
     * <p>Assertion: Sets the node.
     *
     * <p>Tested member: {@code public void setNode(org.w3c.dom.Node _node)}
     *
     * <p>Legacy test case: Set003
     */
    @Test
    public void Set003() throws Exception {
        Node node;

        try {
            node = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        } catch (FactoryConfigurationError fce) {
            throw new AssertionFailedError(fce.toString());
        } catch (ParserConfigurationException pce) {
            throw new AssertionFailedError(pce.toString());
        }

        ValidationEventLocatorImpl vel = new ValidationEventLocatorImpl();

        vel.setNode(node);

        if (vel.getNode() != node) {
            throw new AssertionFailedError("getNode() != " + node + ": " + vel.getNode());
        }

        return;
    }

    /**
     * <p>Assertion: Sets the Jakarta XML Binding content object.
     *
     * <p>Tested member: {@code public void setObject(java.lang.Object _object)}
     *
     * <p>Legacy test case: Set004
     */
    @Test
    public void Set004() throws Exception {
        Object object = new Object();

        ValidationEventLocatorImpl vel = new ValidationEventLocatorImpl();

        vel.setObject(object);

        if (vel.getObject() != object) {
            throw new AssertionFailedError("getObject() != " + object + ": " + vel.getObject());
        }

        return;
    }

    /**
     * <p>Assertion: Sets the offset.
     *
     * <p>Tested member: {@code public void setOffset(int _offset)}
     *
     * <p>Legacy test case: Set005
     */
    @Test
    public void Set005() throws Exception {
        ValidationEventLocatorImpl vel = new ValidationEventLocatorImpl();

        vel.setOffset(12);

        if (vel.getOffset() != 12) {
            throw new AssertionFailedError("getOffset() != 12: " + vel.getOffset());
        }

        return;
    }

    /**
     * <p>Assertion: Sets the name of the XML source.
     *
     * <p>Tested member: {@code public void setURL(java.net.URL _url)}
     *
     * <p>Legacy test case: Set006
     */
    @Test
    public void Set006() throws Exception {
        URL url;

        try {
            url = new URL("http://java.sun.com");
        } catch(MalformedURLException e) {
            throw new AssertionFailedError(e.toString());
        }

        ValidationEventLocatorImpl vel = new ValidationEventLocatorImpl();

        vel.setURL(url);

        if (vel.getURL() != url) {
            throw new AssertionFailedError("getURL() != " + url + ": " + vel.getURL());
        }

        return;
    }

    /**
     * <p>Assertion: ValidationEventLocatorImpl(Locator loc) Throws: IllegalArgumentException - if the Locator is null
     *
     * <p>Legacy test case: Ctor002a
     */
    @Test
    public void Ctor002a() throws Exception {
        try {
            new ValidationEventLocatorImpl( (Locator)null );
            throw new AssertionFailedError("expected IllegalArgumentException was not thrown");
        } catch(IllegalArgumentException e) {
            return;
        }

    }

    /**
     * <p>Assertion: ValidationEventLocatorImpl(SAXParseException e) Throws: IllegalArgumentException - if the SAXParseException is null
     *
     * <p>Legacy test case: Ctor003a
     */
    @Test
    public void Ctor003a() throws Exception {
        try {
            new ValidationEventLocatorImpl( (SAXParseException)null );
            throw new AssertionFailedError("expected IllegalArgumentException was not thrown");
        } catch(IllegalArgumentException e) {
            return;
        }

    }

    /**
     * <p>Assertion: ValidationEventLocatorImpl(Node _node) Throws: IllegalArgumentException - if the Node is null
     *
     * <p>Legacy test case: Ctor004a
     */
    @Test
    public void Ctor004a() throws Exception {
        try {
            new ValidationEventLocatorImpl( (Node)null );
            throw new AssertionFailedError("expected IllegalArgumentException was not thrown");
        } catch(IllegalArgumentException e) {
            return;
        }

    }

    /**
     * <p>Assertion: ValidationEventLocatorImpl(Object _object) Throws: IllegalArgumentException - if the Object is null
     *
     * <p>Legacy test case: Ctor005a
     */
    @Test
    public void Ctor005a() throws Exception {
        try {
            new ValidationEventLocatorImpl( (Object)null );
            throw new AssertionFailedError("expected IllegalArgumentException was not thrown");
        } catch(IllegalArgumentException e) {
            return;
        }

    }

    /**
     * <p>Assertion: Null values are allowed.
     *
     * <p>Legacy test case: SetURL_null
     */
    @Test
    public void SetURL_null() throws Exception {
        ValidationEventLocatorImpl l = new ValidationEventLocatorImpl();
        l.setURL(null);
        assertT( l.getURL() == null, "getURL() returns unexpectedly non-null value" );
        return;

    }

    /**
     * <p>Assertion: Null values are allowed.
     *
     * <p>Legacy test case: SetObject_null
     */
    @Test
    public void SetObject_null() throws Exception {
        ValidationEventLocatorImpl l = new ValidationEventLocatorImpl();
        l.setObject(null);
        assertT( l.getObject() == null, "getObject() returns unexpectedly non-null value" );
        return;

    }

    /**
     * <p>Assertion: Null values are allowed.
     *
     * <p>Legacy test case: SetNode_null
     */
    @Test
    public void SetNode_null() throws Exception {
        ValidationEventLocatorImpl l = new ValidationEventLocatorImpl();
        l.setNode(null);
        assertT( l.getNode() == null, "getNode() returns unexpectedly non-null value" );
        return;

    }
}
