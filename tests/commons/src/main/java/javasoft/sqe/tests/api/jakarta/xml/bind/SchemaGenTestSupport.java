/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 2008, 2021 Oracle and/or its affiliates. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * https://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

package javasoft.sqe.tests.api.jakarta.xml.bind;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.SchemaOutputResolver;

import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.xml.XMLConstants;
import javax.xml.namespace.NamespaceContext;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Result;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.sax.SAXSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import javax.xml.validation.Validator;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;

import org.opentest4j.AssertionFailedError;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

/**
 * Base class of the tests that check individual parts of a single generated schema.
 *
 * <p>Based on the JavaTest class {@code SchemaGenTestExt}. The schema is generated once per
 * {@link Mode} and shared by all test methods of the class. It must be a single schema document.
 */
public abstract class SchemaGenTestSupport extends J2XTestSupport {

    /** How the schema is generated. */
    public enum Mode {
        /** With {@link JAXBContext#generateSchema}. */
        RUNTIME,
        /** With the schema generator tool of the implementation. */
        SCHEMAGEN
    }

    private static final class Generated {
        private final Document document;
        private final Schema schema;

        private Generated(Document document, Schema schema) {
            this.document = document;
            this.schema = schema;
        }
    }

    private static final DocumentBuilderFactory docBldFactory = DocumentBuilderFactory.newInstance();
    static {
        docBldFactory.setNamespaceAware(true);
    }

    // Every test class runs in its own JVM; the key is needed for IDEs, which share one.
    private static final Map<Class<?>, Map<Mode, Generated>> GENERATED =
            Collections.synchronizedMap(new java.util.HashMap<>());

    protected SchemaGenTestSupport(String[] classNames, String[] sourceNames) {
        super(classNames, sourceNames);
    }

    private Generated generated(Mode mode) {
        Map<Mode, Generated> byMode = GENERATED.computeIfAbsent(getClass(), c -> new EnumMap<>(Mode.class));
        Generated result = byMode.get(mode);
        if (result == null) {
            List<Document> documents;
            try {
                documents = mode == Mode.RUNTIME ? generateAtRuntime() : generateWithTool();
            } catch (Exception e) {
                e.printStackTrace(ref);
                throw new AssertionFailedError("Schema generation failed: " + e, e);
            }
            if (documents.size() != 1) {
                throw new AssertionFailedError("Wrong number of generated schemas: " + documents.size());
            }
            result = new Generated(documents.get(0), loadSchema(documents.get(0)));
            byMode.put(mode, result);
        }
        return result;
    }

    private List<Document> generateAtRuntime() throws Exception {
        List<Document> documents = new ArrayList<>();
        JAXBContext.newInstance(loadClasses()).generateSchema(new SchemaOutputResolver() {
            @Override
            public Result createOutput(String namespaceUri, String suggestedFileName) throws IOException {
                try {
                    Document doc = docBldFactory.newDocumentBuilder().newDocument();
                    documents.add(doc);
                    return new DOMResult(doc, suggestedFileName);
                } catch (ParserConfigurationException e) {
                    throw new IOException(e);
                }
            }
        });
        return documents;
    }

    private List<Document> generateWithTool() throws Exception {
        runSchemagen();
        List<Document> documents = new ArrayList<>();
        for (java.io.File file : schemas) {
            documents.add(docBldFactory.newDocumentBuilder().parse(file));
        }
        return documents;
    }

    private static Schema loadSchema(Document document) {
        SchemaFactory sf = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
        try {
            try {
                return sf.newSchema(new DOMSource(document));
            } catch (SAXParseException spe) {
                // same fallback as the JavaTest SchemaLoader: retry without secure processing
                sf.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, false);
                return sf.newSchema(new DOMSource(document));
            }
        } catch (SAXException e) {
            throw new AssertionFailedError("Cannot load schema: " + e.getMessage(), e);
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionFailedError(message);
        }
    }

    private static void assertEquals(Object actual, Object expected, String message) {
        if (!java.util.Objects.equals(actual, expected)) {
            throw new AssertionFailedError(message, expected, actual);
        }
    }

    static String toXmlName( String javaName ) {
        char[] name = javaName.toCharArray();
        int i;
        for( i = 0; i < name.length && Character.isUpperCase( name[ i ] ); i++){
            name[ i ] = Character.toLowerCase( name[ i ] );
        }
        if( i < name.length && i > 1 )
            name[ i - 1 ] = Character.toUpperCase( name[ i - 1 ] );
        return new String( name );
    }

    static XPath xpath;
    static {
        xpath = XPathFactory.newInstance().newXPath();
        xpath.setNamespaceContext( new NamespaceContext() {
            final String xs = XMLConstants.W3C_XML_SCHEMA_NS_URI;
            public String getNamespaceURI(String prefix) {
                if( "xs".equals( prefix ) )
                    return xs;
                return "";
            }
            public String getPrefix(String namespaceURI) {
                if( xs.equals( namespaceURI ) )
                    return "xs";
                return "";
            }
            public Iterator<String> getPrefixes(String namespaceURI) {
                return Collections.singleton( getPrefix(namespaceURI) ).iterator();
            }
        } );
    }
    public void checkElementType( Mode mode, String testCaseID, String objTypeDescription, String namespace, String element ) {
        ref.print( testCaseID + " ..." );
        String xpathStr = String.format( "xs:schema/xs:complexType[@name='%s']/xs:sequence/xs:element/@type",
                                            toXmlName( testCaseID ) );
        try {
            XPathExpression xpathExpr = xpath.compile( xpathStr );
            NodeList l = (NodeList) xpathExpr.evaluate( generated( mode ).document, XPathConstants.NODESET );
            assertTrue( l.getLength() == 1,
                String.format( "schema should contain only one '%s' node. %d nodes are found", xpathStr, l.getLength() ) );
            String type = l.item( 0 ).getNodeValue();
            int idx = type.indexOf(':');
            if( idx == -1 ){
                String errMsg =
                    String.format( "Object of type '%s' should be converted into xml type '%s:%s'.\n\tConverted into '%s'",
                            objTypeDescription, namespace, element, type );
                assertTrue( namespace == null || "".equals( namespace ), errMsg );
                assertEquals( type, element, errMsg );
            } else {
                String elemType = type.substring( idx + 1 );
                String ns = generated( mode ).document.lookupNamespaceURI( type.substring( 0, idx ) );
                String errMsg =
                    String.format( "Object of type '%s' should be converted into xml type '%s:%s'.\n\tConverted into '%s:%s'",
                            objTypeDescription, namespace, element, ns, elemType );
                assertEquals( elemType, element, errMsg );
                assertEquals( ns, namespace, errMsg );
            }
            ref.print( " OK" );
        } catch (XPathExpressionException ex) {
            ex.printStackTrace( ref );
            throw new AssertionFailedError( ex.toString(), ex );
        } finally {
            ref.println();
        }
    }
    public void checkContainer( Mode mode, String testCaseID, String testClassName, String fieldName ) {
        ref.print( testCaseID + " ..." );
        String xpathStr = String.format( "xs:schema/xs:complexType[@name='%s']/xs:sequence/xs:element[@name='%s']",
                                            toXmlName( testClassName ), fieldName );
        try {
            XPathExpression xpathExpr = xpath.compile( xpathStr );
            NodeList l = (NodeList) xpathExpr.evaluate( generated( mode ).document, XPathConstants.NODESET );
            assertTrue( l.getLength() == 1,
                String.format( "schema should contain only one '%s' node. %d nodes are found", xpathStr, l.getLength() ) );
            Element elem = (Element) l.item( 0 );
            // assertEquals( elem.getAttribute( "nillable" ), "true", "the attribute 'nillable' must have value 'true'" );
            assertEquals( elem.getAttribute( "minOccurs" ), "0", "the attribute 'minOccurs' must have value '0'" );
            assertEquals( elem.getAttribute( "maxOccurs" ), "unbounded", "the attribute 'maxOccurs' must have value 'unbounded'" );
            ref.println( " OK" );
        } catch (XPathExpressionException ex) {
            ex.printStackTrace( ref );
            throw new AssertionFailedError( ex.toString(), ex );
        }
    }

    static protected Node createValue( Document doc, String elementName, Object value ){
        Element elem = (Element)doc.createElement( elementName );
        String type;
        if( value instanceof Integer ){
            type = "xs:int";
        } else if( value instanceof Double ){
            type = "xs:double";
        } else if( value instanceof String ){
            type = "xs:string";
        } else {
            throw new IllegalArgumentException( String.format( "object '%s' has unsupported type", value ) );
        }
        elem.setAttributeNS( XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI, "xsi:type", type );
        elem.appendChild( doc.createTextNode( value.toString() ) );
        return elem;
    }

    static protected Node createMapEntry( Document doc, Object key, Object value ) {
        Node entry = doc.createElement( "entry" );
        entry.appendChild( createValue( doc, "key", key ) );
        entry.appendChild( createValue( doc, "value", value ) );
        return entry;
    }

    public void checkMap( Mode mode, String testCaseID, String schemaName, String fieldName ) {
        ref.printf( "TC %s (schemaName = %s) ... ", testCaseID, schemaName );
        try {
            // create XML document to validate
            Document doc = docBldFactory.newDocumentBuilder().newDocument();
            Element root = (Element)doc.appendChild( doc.createElement("root" )  );
            root.setAttributeNS( XMLConstants.XMLNS_ATTRIBUTE_NS_URI, "xmlns:xsi", XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI );
            root.setAttributeNS( XMLConstants.W3C_XML_SCHEMA_INSTANCE_NS_URI, "xsi:type", toXmlName( schemaName ) );
            Element mapElem = (Element)root.appendChild( doc.createElement( fieldName ) );
            mapElem.setAttributeNS( XMLConstants.XMLNS_ATTRIBUTE_NS_URI, "xmlns:xs", XMLConstants.W3C_XML_SCHEMA_NS_URI );
            mapElem.appendChild( createMapEntry( doc, 0, 1 ) );
            mapElem.appendChild( createMapEntry( doc, "key", "value" ) );
            mapElem.appendChild( createMapEntry( doc, 2.5, "value" ) );

            // create validator
            Validator validator = generated( mode ).schema.newValidator();
            try {
                // validator.validate( new DOMSource( doc ) ); // this check fails because of bug in RI
                StringWriter intermediate = new StringWriter();
                TransformerFactory.newInstance().newTransformer().transform(
                                        new DOMSource( doc ), new StreamResult( intermediate ) );
                validator.validate( new SAXSource( new InputSource( new StringReader( intermediate.toString() ) ) ) );
                ref.print( "OK" );
            } catch( Exception x ){
                x.printStackTrace( ref );
                throw new AssertionFailedError( String.format( "%s: validation is failed (schema name = '%s')\n", testCaseID, schemaName ), x );
            }
        } catch (ParserConfigurationException ex) {
            ex.printStackTrace( ref );
            throw new AssertionFailedError( ex.toString(), ex );
        } finally {
            ref.println();
        }
    }
}
