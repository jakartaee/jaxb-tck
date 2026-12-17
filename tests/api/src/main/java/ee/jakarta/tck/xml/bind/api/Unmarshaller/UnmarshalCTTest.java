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

package javasoft.sqe.tests.api.jakarta.xml.bind.Unmarshaller;

import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.JAXBElement;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.transform.sax.SAXSource;
import javax.xml.transform.stream.StreamSource;
import javax.xml.transform.dom.DOMSource;
import org.xml.sax.InputSource;
import org.w3c.dom.Document;
import java.io.File;
import java.io.FileInputStream;
import java.net.URL;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unmarshaller unmarshal(XXX) tests
 *
 * Test descriptions and specifications for Unmarshaller unmarshal(XXX) tests.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/Unmarshaller/Unmarshal.test.xml}.
 */
public class UnmarshalCTTest extends CTTestSupport {

    public UnmarshalCTTest() {
        super("Unmarshaller-1.xsd");
    }

    /**
     * unmarshal(java.io.File) test
     *
     * The test checks that unmarshal(java.io.File) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched off by default.
     *
     * <p>Legacy test case: Unmarshal001
     */
    @Test
    public void Unmarshal001() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            obj = um.unmarshal(new File(doc_path));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(java.io.File) test
     *
     * The test checks that unmarshal(java.io.File) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched on.
     *
     * <p>Legacy test case: Unmarshal002
     */
    @Test
    public void Unmarshal002() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            obj = um.unmarshal(new File(doc_path));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(java.io.File) test
     *
     * The test checks that unmarshal(java.io.File) unmarshals XML data from the specified file.
     * The file is invalid. The vaildation is switched on. Registered validation event handler
     * always returns true. unmarshal(File) does not throw exceptions, returns non-null object.
     *
     * <p>Legacy test case: Unmarshal003
     */
    @Test
    public void Unmarshal003() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            um.setEventHandler(new MyValidationEventHandler(true));
        } catch (JAXBException je){
            throw new AssertionFailedError("setEventHandler() throws JAXBException");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-bad.xml"));
        try {
            obj = um.unmarshal(new File(doc_path));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") unexpectedly throws JAXBException");
        }
        ((JAXBElement<Long>)obj).setValue(new Long(1));
        return;

    }

    /**
     * unmarshal(java.io.InputStream) test
     *
     * The test checks that unmarshal(java.io.InputStream) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched off by default.
     *
     * <p>Legacy test case: Unmarshal004
     */
    @Test
    public void Unmarshal004() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            obj = um.unmarshal(new FileInputStream(doc_path));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (java.io.FileNotFoundException fne){
            throw new AssertionFailedError("FileNotFoundException: unmarshal-1.xml");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(java.io.InputStream) test
     *
     * The test checks that unmarshal(java.io.InputStream) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched on.
     *
     * <p>Legacy test case: Unmarshal005
     */
    @Test
    public void Unmarshal005() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            obj = um.unmarshal(new FileInputStream(doc_path));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (java.io.FileNotFoundException fne){
            throw new AssertionFailedError("FileNotFoundException: unmarshal-1.xml");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(java.io.InputStream) test
     *
     * The test checks that unmarshal(java.io.InputStream) unmarshals XML data from the specified file.
     * The file is invalid. The vaildation is switched on. Registered validation event handler
     * always returns true. unmarshal(java.io.InputStream) does not throw exceptions, returns non-null object.
     *
     * <p>Legacy test case: Unmarshal006
     */
    @Test
    public void Unmarshal006() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            um.setEventHandler(new MyValidationEventHandler(true));
        } catch (JAXBException je){
            throw new AssertionFailedError("setEventHandler() throws JAXBException");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-bad.xml"));
        try {
            obj = um.unmarshal(new FileInputStream(doc_path));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") unexpectedly throws JAXBException");
        } catch (java.io.FileNotFoundException fne){
            throw new AssertionFailedError("FileNotFoundException: unmarshal-bad.xml");
        }
        ((JAXBElement<Long>)obj).setValue(new Long(1));
        return;

    }

    /**
     * unmarshal(java.net.URL) test
     *
     * The test checks that unmarshal(java.net.URL) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched off by default.
     *
     * <p>Legacy test case: Unmarshal007
     */
    @Test
    public void Unmarshal007() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            obj = um.unmarshal(getDocumentURL("unmarshal-1.xml"));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(java.net.URL) test
     *
     * The test checks that unmarshal(java.net.URL) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched on.
     *
     * <p>Legacy test case: Unmarshal008
     */
    @Test
    public void Unmarshal008() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        um.setSchema(schema);
        try {
            obj = um.unmarshal(getDocumentURL("unmarshal-1.xml"));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(java.net.URL) test
     *
     * The test checks that unmarshal(java.net.URL) unmarshals XML data from the specified file.
     * The file is invalid. The vaildation is switched on. Registered validation event handler
     * always returns true. unmarshal(java.net.URL) does not throw exceptions, returns non-null object.
     *
     * <p>Legacy test case: Unmarshal009
     */
    @Test
    public void Unmarshal009() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            um.setEventHandler(new MyValidationEventHandler(true));
        } catch (JAXBException je){
            throw new AssertionFailedError("setEventHandler() throws JAXBException");
        }
        um.setSchema(schema);
        try {
            obj = um.unmarshal(getDocumentURL("unmarshal-bad.xml"));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") unexpectedly throws JAXBException");
        }
        ((JAXBElement<Long>)obj).setValue(new Long(1));
        return;

    }

    /**
     * unmarshal(org.xml.sax.InputSource) test
     *
     * The test checks that unmarshal(org.xml.sax.InputSource) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched off by default.
     *
     * <p>Legacy test case: Unmarshal010
     */
    @Test
    public void Unmarshal010() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            obj = um.unmarshal(new org.xml.sax.InputSource(new java.io.FileInputStream(doc_path)));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (java.io.FileNotFoundException fne){
            throw new AssertionFailedError("FileNotFoundException: unmarshal-1.xml");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(org.xml.sax.InputSource) test
     *
     * The test checks that unmarshal(org.xml.sax.InputSource) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched on.
     *
     * <p>Legacy test case: Unmarshal011
     */
    @Test
    public void Unmarshal011() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            obj = um.unmarshal(new org.xml.sax.InputSource(new java.io.FileInputStream(doc_path)));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (java.io.FileNotFoundException fne){
            throw new AssertionFailedError("FileNotFoundException: unmarshal-1.xml");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(org.xml.sax.InputSource) test
     *
     * The test checks that unmarshal(org.xml.sax.InputSource) unmarshals XML data from the specified file.
     * The file is invalid. The vaildation is switched on. Registered validation event handler
     * always returns true. unmarshal(org.xml.sax.InputSource) does not throw exceptions, returns non-null object.
     *
     * <p>Legacy test case: Unmarshal012
     */
    @Test
    public void Unmarshal012() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            um.setEventHandler(new MyValidationEventHandler(true));
        } catch (JAXBException je){
            throw new AssertionFailedError("setEventHandler() throws JAXBException");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-bad.xml"));
        try {
            obj = um.unmarshal(new org.xml.sax.InputSource(new java.io.FileInputStream(doc_path)));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") unexpectedly throws JAXBException");
        } catch (java.io.FileNotFoundException fne){
            throw new AssertionFailedError("FileNotFoundException: unmarshal-1.xml");
        }
        ((JAXBElement<Long>)obj).setValue(new Long(1));
        return;

    }

    /**
     * unmarshal(org.w3c.dom.Node) test
     *
     * The test checks that unmarshal(org.w3c.dom.Node) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched off by default.
     *
     * <p>Legacy test case: Unmarshal013
     */
    @Test
    public void Unmarshal013() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new File(doc_path));
            obj = um.unmarshal(doc);
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (javax.xml.parsers.ParserConfigurationException pe){
            throw new AssertionFailedError("unexpected ParserConfigurationException");
        } catch (org.xml.sax.SAXException se){
            throw new AssertionFailedError("unexpected SAXException");
        } catch (java.io.IOException ioe){
            throw new AssertionFailedError("unexpected IOException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(org.w3c.dom.Node) test
     *
     * The test checks that unmarshal(org.w3c.dom.Node) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched on.
     *
     * <p>Legacy test case: Unmarshal014
     */
    @Test
    public void Unmarshal014() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new File(doc_path));
            obj = um.unmarshal(doc);
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (javax.xml.parsers.ParserConfigurationException pe){
            throw new AssertionFailedError("unexpected ParserConfigurationException");
        } catch (org.xml.sax.SAXException se){
            throw new AssertionFailedError("unexpected SAXException");
        } catch (java.io.IOException ioe){
            throw new AssertionFailedError("unexpected IOException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(org.w3c.dom.Node) test
     *
     * The test checks that unmarshal(org.w3c.dom.Node) unmarshals XML data from the specified file.
     * The file is invalid. The vaildation is switched on. Registered validation event handler
     * always returns true. unmarshal(org.w3c.dom.Node) does not throw exceptions, returns non-null object.
     *
     * <p>Legacy test case: Unmarshal015
     */
    @Test
    public void Unmarshal015() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            um.setEventHandler(new MyValidationEventHandler(true));
        } catch (JAXBException je){
            throw new AssertionFailedError("setEventHandler() throws JAXBException");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-bad.xml"));
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new File(doc_path));
            obj = um.unmarshal(doc);
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") unexpectedly throws JAXBException");
        } catch (javax.xml.parsers.ParserConfigurationException pe){
            throw new AssertionFailedError("unexpected ParserConfigurationException");
        } catch (org.xml.sax.SAXException se){
            throw new AssertionFailedError("unexpected SAXException");
        } catch (java.io.IOException ioe){
            throw new AssertionFailedError("unexpected IOException");
        }
        ((JAXBElement<Long>)obj).setValue(new Long(1));
        return;

    }

    /**
     * unmarshal(javax.xml.transform.Source) test
     *
     * The test checks that unmarshal(SAXSource) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched off by default.
     *
     * <p>Legacy test case: Unmarshal016
     */
    @Test
    public void Unmarshal016() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            SAXSource src = new SAXSource(new org.xml.sax.InputSource(new java.io.FileInputStream(doc_path)));
            obj = um.unmarshal(src);
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (java.io.IOException ioe){
            throw new AssertionFailedError("unexpected IOException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(javax.xml.transform.Source) test
     *
     * The test checks that unmarshal(SAXSource) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched on.
     *
     * <p>Legacy test case: Unmarshal017
     */
    @Test
    public void Unmarshal017() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            SAXSource src = new SAXSource(new org.xml.sax.InputSource(new java.io.FileInputStream(doc_path)));
            obj = um.unmarshal(src);
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (java.io.IOException ioe){
            throw new AssertionFailedError("unexpected IOException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(javax.xml.transform.Source) test
     *
     * The test checks that unmarshal(SAXSource) unmarshals XML data from the specified file.
     * The file is invalid. The vaildation is switched on. Registered validation event handler
     * always returns true. unmarshal(SAXSource) does not throw exceptions, returns non-null object.
     *
     * <p>Legacy test case: Unmarshal018
     */
    @Test
    public void Unmarshal018() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            um.setEventHandler(new MyValidationEventHandler(true));
        } catch (JAXBException je){
            throw new AssertionFailedError("setEventHandler() throws JAXBException");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-bad.xml"));
        try {
            SAXSource src = new SAXSource(new org.xml.sax.InputSource(new java.io.FileInputStream(doc_path)));
            obj = um.unmarshal(src);
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") unexpectedly throws JAXBException");
        } catch (java.io.IOException ioe){
            throw new AssertionFailedError("unexpected IOException");
        }
        ((JAXBElement<Long>)obj).setValue(new Long(1));
        return;

    }

    /**
     * unmarshal(javax.xml.transform.Source) test
     *
     * The test checks that unmarshal(StreamSource) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched off by default.
     *
     * <p>Legacy test case: Unmarshal019
     */
    @Test
    public void Unmarshal019() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            StreamSource src = new StreamSource(new File(doc_path));
            obj = um.unmarshal(src);
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(javax.xml.transform.Source) test
     *
     * The test checks that unmarshal(StreamSource) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched on.
     *
     * <p>Legacy test case: Unmarshal020
     */
    @Test
    public void Unmarshal020() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            StreamSource src = new StreamSource(new File(doc_path));
            obj = um.unmarshal(src);
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(javax.xml.transform.Source) test
     *
     * The test checks that unmarshal(StreamSource) unmarshals XML data from the specified file.
     * The file is invalid. The vaildation is switched on. Registered validation event handler
     * always returns true. unmarshal(StreamSource) does not throw exceptions, returns non-null object.
     *
     * <p>Legacy test case: Unmarshal021
     */
    @Test
    public void Unmarshal021() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            um.setEventHandler(new MyValidationEventHandler(true));
        } catch (JAXBException je){
            throw new AssertionFailedError("setEventHandler() throws JAXBException");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-bad.xml"));
        try {
            StreamSource src = new StreamSource(new File(doc_path));
            obj = um.unmarshal(src);
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") unexpectedly throws JAXBException");
        }
        ((JAXBElement<Long>)obj).setValue(new Long(1));
        return;

    }

    /**
     * unmarshal(javax.xml.transform.Source) test
     *
     * The test checks that unmarshal(DOMSource) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched off by default.
     *
     * <p>Legacy test case: Unmarshal022
     */
    @Test
    public void Unmarshal022() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new File(doc_path));
            obj = um.unmarshal(new DOMSource(doc));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (javax.xml.parsers.ParserConfigurationException pe){
            throw new AssertionFailedError("unexpected ParserConfigurationException");
        } catch (org.xml.sax.SAXException se){
            throw new AssertionFailedError("unexpected SAXException");
        } catch (java.io.IOException ioe){
            throw new AssertionFailedError("unexpected IOException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(javax.xml.transform.Source) test
     *
     * The test checks that unmarshal(DOMSource) unmarshals XML data from the specified file
     * and return the resulting content tree. The content tree corresponds to the xml data.
     * The vaildation is switched on.
     *
     * <p>Legacy test case: Unmarshal023
     */
    @Test
    public void Unmarshal023() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-1.xml"));
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new File(doc_path));
            obj = um.unmarshal(new DOMSource(doc));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-1.xml\") unexpectedly throws JAXBException");
        } catch (javax.xml.parsers.ParserConfigurationException pe){
            throw new AssertionFailedError("unexpected ParserConfigurationException");
        } catch (org.xml.sax.SAXException se){
            throw new AssertionFailedError("unexpected SAXException");
        } catch (java.io.IOException ioe){
            throw new AssertionFailedError("unexpected IOException");
        }
        if (((JAXBElement<Long>)obj).getValue().longValue() != 717){
            throw new AssertionFailedError("unmarshalled object: getValue() returns " + ((JAXBElement<Long>)obj).getValue() + " instead of 717");
        }
        return;

    }

    /**
     * unmarshal(javax.xml.transform.Source) test
     *
     * The test checks that unmarshal(DOMSource) unmarshals XML data from the specified file.
     * The file is invalid. The vaildation is switched on. Registered validation event handler
     * always returns true. unmarshal(DOMSource) does not throw exceptions, returns non-null object.
     *
     * <p>Legacy test case: Unmarshal024
     */
    @Test
    public void Unmarshal024() throws Exception {
        JAXBContext jc = null;
        Object obj = null;
        Unmarshaller um = null;
        try {
            jc = getJAXBContext();
            um = jc.createUnmarshaller();
        } catch (JAXBException je){
            throw new AssertionFailedError("Unable to create valid context or unmarshaller");
        }
        try {
            um.setEventHandler(new MyValidationEventHandler(true));
        } catch (JAXBException je){
            throw new AssertionFailedError("setEventHandler() throws JAXBException");
        }
        um.setSchema(schema);
        String doc_path = getDocumentPath(getDocumentURL("unmarshal-bad.xml"));
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new File(doc_path));
            obj = um.unmarshal(new DOMSource(doc));
            if (obj == null){
                throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") returns null");
            }
        } catch (JAXBException je){
            throw new AssertionFailedError("unmarshal(\"unmarshal-bad.xml\") unexpectedly throws JAXBException");
        } catch (javax.xml.parsers.ParserConfigurationException pe){
            throw new AssertionFailedError("unexpected ParserConfigurationException");
        } catch (org.xml.sax.SAXException se){
            throw new AssertionFailedError("unexpected SAXException");
        } catch (java.io.IOException ioe){
            throw new AssertionFailedError("unexpected IOException");
        }
        ((JAXBElement<Long>)obj).setValue(new Long(1));
        return;

    }

    /**
     * Validation check for {@code unmarshal-1.xml}: unmarshals the document with the
     * test's schema set on the {@code Unmarshaller} and marshals the result with the schema set on
     * the {@code Marshaller}.
     *
     * <p>Replaces the {@code JAXBValidationCheckerTest} runs that the JavaTest build generated for
     * this document. An implementation without this optional validation leaves it out by its tag.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_unmarshal_1() throws Exception {
        validationCheck("unmarshal-1.xml");
    }
}
