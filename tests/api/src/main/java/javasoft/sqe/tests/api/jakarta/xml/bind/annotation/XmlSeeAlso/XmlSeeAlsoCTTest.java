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

package javasoft.sqe.tests.api.jakarta.xml.bind.annotation.XmlSeeAlso;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import jakarta.xml.bind.Binder;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.UnmarshalException;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;
import javasoft.sqe.tests.api.jakarta.xml.bind.ErrorCollector;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @XmlSeeAlso implementation tests
 *
 * @XmlSeeAlso implementation tests
 *
 * <p>Tested class: {@code jakarta.xml.bind.annotation.XmlSeeAlso}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/annotation/XmlSeeAlso/XmlSeeAlso.test.xml}.
 */
public class XmlSeeAlsoCTTest extends CTTestSupport {

    public XmlSeeAlsoCTTest() {
        super("XmlSeeAlso001.xsd");
    }


    public Document getDocument(String doc)
            throws ParserConfigurationException, SAXException, IOException {
        URL documentURL = getDocumentURL(doc);
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        dbf.setNamespaceAware(true);
        DocumentBuilder documentBuilder = dbf.newDocumentBuilder();
        return documentBuilder.parse(documentURL.openStream());
    }

    public Schema getSchema(String schemaName) {
        Schema schema;
        ErrorCollector errorHandler;
        try {
            URL schemaURL = getDocumentURL(schemaName);
            StreamSource ss = new StreamSource(schemaURL.toExternalForm());
            SchemaFactory factory = SchemaFactory.newInstance(
                              javax.xml.XMLConstants.W3C_XML_SCHEMA_NS_URI);
            errorHandler = new ErrorCollector();
            factory.setErrorHandler(errorHandler);
            schema = factory.newSchema(ss);
        } catch (Exception e) {
              throw new RuntimeException( e );          
        }
        if ( errorHandler.hasEvents() ) {
            ref.println("Schema Compilation: ");
            errorHandler.printEvents( ref );
            return null;
        }
        return schema;
    }


    /**
     * <p>Assertion: @XmlSeeAlso anotation instructs Jakarta XML Binding to also bind other classes when binding this class.
     *
     * <p>Legacy test case: TestCase001
     */
    @Test
    public void TestCase001() throws Exception {
        ErrorCollector eh = new ErrorCollector();
        try {
          JAXBContext jc = JAXBContext.newInstance( javasoft.sqe.tests.api.jakarta.xml.bind.annotation.XmlSeeAlso.data001.XmlSeeAlso001a.class );
          if (jc == null)
            throw new AssertionFailedError("JAXBContext is null for XmlSeeAlso001a.class");

          Schema schema = getSchema("XmlSeeAlso001.xsd");

          Binder<Node> binder = jc.createBinder();
          Document document = getDocument("XmlSeeAlso001c.xml");

          if ( schema == null ) 
              throw new AssertionFailedError("Schema compilation of XmlSeeAlso001.xsd failed.");

          binder.setSchema(schema);
          try {
            binder.unmarshal(document);
          } catch (UnmarshalException x) {
            throw new AssertionFailedError("Unexpected UnmarshalException was thrown", x);
          }
        } catch (Exception x) {
          throw new AssertionFailedError("Unexpected exception " + x, x);
        }
        return;

    }
}
