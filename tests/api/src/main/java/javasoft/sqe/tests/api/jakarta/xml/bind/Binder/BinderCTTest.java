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

package javasoft.sqe.tests.api.jakarta.xml.bind.Binder;

import java.io.IOException;
import java.net.URL;
import javasoft.sqe.tests.api.jakarta.xml.bind.ErrorCollector;
import jakarta.xml.bind.Binder;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.JAXBElement;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;
import org.xml.sax.SAXException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

import javasoft.sqe.tests.api.jakarta.xml.bind.Binder.binding.*;

/**
 * Provides Binder implementation tests
 *
 * Compile a simple schema to create a java binding classes.
 * Test an available implementation of the
 * jakarta.xml.bind.Binder interface using this context.
 *
 * <p>Tested class: {@code jakarta.xml.bind.JAXBContext}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/Binder/Binder.test.xml}.
 */
public class BinderCTTest extends CTTestSupport {

    public BinderCTTest() {
        super("Binder.xsd");
    }


    public Binder<Node> getBinder() throws JAXBException{
      JAXBContext jaxbContext = getJAXBContext();
      return jaxbContext.createBinder();
    }

    public Document getDocument(String doc) throws ParserConfigurationException, SAXException, IOException{
      URL documentURL = getDocumentURL(doc);
      DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
      documentBuilderFactory.setNamespaceAware(true);
      DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
      return documentBuilder.parse(documentURL.openStream());
    }

      Document createNewDocument() {
          DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
          documentBuilderFactory.setNamespaceAware(true);
          try {
              return documentBuilderFactory.newDocumentBuilder().newDocument();
          } catch ( ParserConfigurationException x ){
              x.printStackTrace();
              throw new RuntimeException(x);
          }
      }



    /**
     * Navigation from DOM node to Jakarta XML Binding object : getJAXBNode()
     *
     * The test unmarshals DOM tree into Jakarta XML Binding object.
     * Test checks that getJAXBNode(org.w3c.dom.Node)
     * navigates to correct element of complex Jakarta XML Binding object
     *
     * <p>Legacy test case: navigation001
     */
    @Test
    public void navigation001() throws Exception {
        Binder<Node> binder;
            try {
                binder = getBinder();
            } catch (JAXBException e) {
                throw new AssertionFailedError("Unable to create valid context or binder", e);
            }
            Document doc;
            try {
               doc = getDocument("Binder.xml");
            } catch (Exception e) {
               throw new AssertionFailedError("Exception is thrown on parsing XML to DOM tree: "+e, e);
            }
            Object jaxbObject;
            try {
                jaxbObject = binder.unmarshal(doc.getDocumentElement());
            } catch (JAXBException e) {
                throw new AssertionFailedError("Error on unmarshal document", e);
            }
            PurchaseOrder po = null;
            if (jaxbObject instanceof JAXBElement) {
                JAXBElement jaxbElement = (JAXBElement) jaxbObject;
                if(jaxbElement.getValue() instanceof PurchaseOrder){
                    po = (PurchaseOrder)jaxbElement.getValue();
                }
            }
            if(po == null){
                throw new AssertionFailedError("Unrecognized unmarshal result");
            }


            Address shipTo = po.getShipTo();

            Element poElem = doc.getDocumentElement();
            Element shipToElem = null;
            for(Node n = poElem.getFirstChild();n != null; n = n.getNextSibling()){
                if(n.getNodeType() == Node.ELEMENT_NODE && "shipTo".equals(n.getLocalName())){
                    shipToElem = (Element) n;
                    break;
                }
            }
            if(shipToElem == null){
                throw new AssertionFailedError("shipTo element not found in DOM tree");
            }

            if(binder.getJAXBNode(shipToElem) == shipTo){
                return;
            }

            throw new AssertionFailedError("getJAXBNode failed");

    }

    /**
     * Throws: IllegalArgumentException - If the node parameter is null
     *
     * <p>Legacy test case: getJAXBNode002
     */
    @Test
    public void getJAXBNode002() throws Exception {
        try {
            getBinder().getJAXBNode(null);
            throw new AssertionFailedError("expected IllegalArgumentException wasn't thrown");
        } catch( IllegalArgumentException x ){
            return;
        } catch (JAXBException e) {
            throw new AssertionFailedError(e.toString(), e);
        }

    }

    /**
     * returns null if the specified XML node is not known to this Binder, or if it is not associated with a Jakarta XML Binding object.
     *
     * <p>Legacy test case: getJAXBNode003
     */
    @Test
    public void getJAXBNode003() throws Exception {
        try {
            Document doc = getDocument("Binder.xml");
            Binder<Node> binder = getBinder();
            if( binder.getJAXBNode( doc ) != null )
                throw new AssertionFailedError("binder.getJAXBNode( 'unknown Node' ) returns not null");
            return;
        } catch( Exception e ) {
            throw new AssertionFailedError(e.toString(), e);
        }

    }

    /**
     * returns null if the specified XML node is not known to this Binder, or if it is not associated with a Jakarta XML Binding object.
     *
     * <p>Legacy test case: getJAXBNode004
     */
    @Test
    public void getJAXBNode004() throws Exception {
        try {
            Document doc = getDocument("Binder.xml");
            Binder<Node> binder = getBinder();
            Object jaxbObject = binder.unmarshal(doc.getDocumentElement());
            if( binder.getJAXBNode( doc.getDocumentElement().appendChild( doc.createElement( "newElement" ) ) ) != null )
                throw new AssertionFailedError("binder.getJAXBNode( 'Node without corresponding Jakarta XML Binding object' ) returns not null");
            return;
        } catch( Exception e ) {
            throw new AssertionFailedError(e.toString(), e);
        }

    }

    /**
     * Navigation from Jakarta XML Binding object to  DOM node: getXMLNode()
     *
     * The test unmarshals DOM tree into Jakarta XML Binding object.
     * Test checks that getXMLNode(java.lang.Object)
     * navigates to correct element of DOM tree.
     *
     * <p>Legacy test case: navigation002
     */
    @Test
    public void navigation002() throws Exception {
        Binder<Node> binder;
            try {
                binder = getBinder();
            } catch (JAXBException e) {
                throw new AssertionFailedError("Unable to create valid context or binder", e);
            }
            Document doc;
            try {
               doc = getDocument("Binder.xml");
            } catch (Exception e) {
               throw new AssertionFailedError("Exception is thrown on parsing XML to DOM tree: "+e, e);
            }
            Object jaxbObject;
            try {
                jaxbObject = binder.unmarshal(doc.getDocumentElement());
            } catch (JAXBException e) {
                throw new AssertionFailedError("Error on unmarshal document", e);
            }
            PurchaseOrder po = null;
            if (jaxbObject instanceof JAXBElement) {
                JAXBElement jaxbElement = (JAXBElement) jaxbObject;
                if(jaxbElement.getValue() instanceof PurchaseOrder){
                    po = (PurchaseOrder)jaxbElement.getValue();
                }
            }
            if(po == null){
                throw new AssertionFailedError("Unrecognized unmarshal result");
            }

            Address shipTo = po.getShipTo();

            Element poElem = doc.getDocumentElement();
            Element shipToElem = null;
            for(Node n = poElem.getFirstChild();n != null; n = n.getNextSibling()){
                if(n.getNodeType() == Node.ELEMENT_NODE && "shipTo".equals(n.getLocalName())){
                    shipToElem = (Element) n;
                    break;
                }
            }
            if(shipToElem == null){
                throw new AssertionFailedError("shipTo element not found in DOM tree");
            }

            if(binder.getXMLNode(shipTo) == shipToElem){
                return;
            }

            throw new AssertionFailedError("getXMLNode failed");

    }

    /**
     * Throws: IllegalArgumentException - If the jaxbObject parameter is null
     *
     * <p>Legacy test case: getXMLNode002
     */
    @Test
    public void getXMLNode002() throws Exception {
        try {
            getBinder().getXMLNode(null);
            throw new AssertionFailedError("expected IllegalArgumentException wasn't thrown");
        } catch( IllegalArgumentException x ){
            return;
        } catch (JAXBException e) {
            throw new AssertionFailedError(e.toString(), e);
        }

    }

    /**
     * Returns: null if the specified Jakarta XML Binding object is not known to this Binder, or if it is not associated with an XML element.
     *
     * <p>Legacy test case: getXMLNode003
     */
    @Test
    public void getXMLNode003() throws Exception {
        try {
            if( getBinder().getXMLNode(new PurchaseOrder()) != null )
                throw new AssertionFailedError("getXMLNode( 'unknown Jakarta XML Binding object' ) isn't null");
            return;
        } catch (JAXBException e) {
            throw new AssertionFailedError(e.toString(), e);
        }

    }

    /**
     * Returns: null if the specified Jakarta XML Binding object is not known to this Binder, or if it is not associated with an XML element.
     *
     * <p>Legacy test case: getXMLNode004
     */
    @Test
    public void getXMLNode004() throws Exception {
        try {
            Document doc = getDocument("Binder.xml");
            Binder<Node> binder = getBinder();
            PurchaseOrder po =
                (PurchaseOrder)((JAXBElement)binder.unmarshal(doc.getDocumentElement())).getValue();
            if( binder.getXMLNode( po.getShipTo() ) == null )
                throw new AssertionFailedError("binder.getXMLNode( 'Jakarta XML Binding object with corresponding Node' ) returns null");
            po.setShipTo( new Address() );
            if( binder.getXMLNode( po.getShipTo() ) != null )
                throw new AssertionFailedError("binder.getXMLNode( 'Jakarta XML Binding object without corresponding Node' ) returns not null");
            return;
        } catch( Exception e ) {
            throw new AssertionFailedError(e.toString(), e);
        }

    }

    /**
     * Binder.updateXML
     *
     * The test creates bound XML and Jakarta XML Binding object infosets by
     * unmarshalling XML data. Then test updates Jakarta XML Binding object
     * and calls Binder.updateXML method. No exception should
     * be thrown. Test verifies that XML infoset is updated properly.
     *
     * <p>Legacy test case: update001
     */
    @Test
    public void update001() throws Exception {
        Binder<Node> binder;
            try {
                binder = getBinder();
            } catch (JAXBException e) {
                throw new AssertionFailedError("Unable to create valid context or binder", e);
            }
            Document doc;
            try {
               doc = getDocument("Binder.xml");
            } catch (Exception e) {
               throw new AssertionFailedError("Exception is thrown on parsing XML to DOM tree: "+e, e);
            }
            Object jaxbObject;
            try {
                jaxbObject = binder.unmarshal(doc.getDocumentElement());
            } catch (JAXBException e) {
                throw new AssertionFailedError("Error on unmarshal document", e);
            }
            PurchaseOrder po = null;
            if (jaxbObject instanceof JAXBElement) {
                JAXBElement jaxbElement = (JAXBElement) jaxbObject;
                if(jaxbElement.getValue() instanceof PurchaseOrder){
                    po = (PurchaseOrder)jaxbElement.getValue();
                }
            }
            if(po == null){
                throw new AssertionFailedError("Unrecognized unmarshal result");
            }

            po.getShipTo().setName("John Smith");
            Element poElement = doc.getDocumentElement();
            try {
                poElement = (Element) binder.updateXML(jaxbObject,poElement);
            } catch (JAXBException e) {
                throw new AssertionFailedError("Binder.updateXML(jaxbObject,node) has thrown JAXBException: "+e, e);
            }

            NodeList list = poElement.getElementsByTagNameNS("*","name");
            if(list.getLength() != 1){
                throw new AssertionFailedError("Document structure changed");
            }
            Element nameElement = (Element) list.item(0);
            StringBuffer text = new StringBuffer();
            for(Node n = nameElement.getFirstChild(); n != null; n = n.getNextSibling()){
                switch(n.getNodeType()){
                case Node.TEXT_NODE:
                case Node.CDATA_SECTION_NODE:
                    text.append(n.getNodeValue());
                    break;
                }
            }
            if(!text.toString().contains("John Smith")){
                throw new AssertionFailedError("Binder.updateXML(jaxbObject,node) did not updated xml node");
            }
            return;

    }

    /**
     * updateXML(Object) throws IllegalArgumentException - If the jaxbObject parameter is null
     *
     * <p>Legacy test case: updateXML002
     */
    @Test
    public void updateXML002() throws Exception {
        try {
            getBinder().updateXML(null);
            throw new AssertionFailedError("expected IllegalArgumentException was not thrown");
        } catch( IllegalArgumentException x ){
            // OK
        } catch( JAXBException x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    // On the exclude list (tests/TCK_Excludes.md): bug 6484841 (ri_bug)
    /**
     * updateXML(Object) throws JAXBException - If any unexpected problem occurs updating corresponding XML content.
     *
     * <p>Legacy test case: updateXML003
     */
    @Test
    public void updateXML003() throws Exception {
        try {
            Document doc = getDocument("Binder.xml");
            Binder<Node> binder = getBinder();
            PurchaseOrder po = (PurchaseOrder)((JAXBElement)binder.unmarshal(doc.getDocumentElement())).getValue();
            try {
                binder.updateXML( new Address() );
                throw new AssertionFailedError("expected JAXBException was not thrown");
            } catch( JAXBException x ){
                // OK
            }
        } catch( Exception x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    /**
     * updateXML(Object, Node) throws IllegalArgumentException - If any of the input parameters are null
     *
     * <p>Legacy test case: updateXML004
     */
    @Test
    public void updateXML004() throws Exception {
        try {
            Document doc = getDocument("Binder.xml");
            Binder<Node> binder = getBinder();
            PurchaseOrder po = (PurchaseOrder)((JAXBElement)binder.unmarshal(doc.getDocumentElement())).getValue();
            try {
                binder.updateXML(null, doc.getDocumentElement());
                throw new AssertionFailedError("expected IllegalArgumentException was not thrown. updateXML(null, Node)");
            } catch(IllegalArgumentException x) {}
            try {
                binder.updateXML(po, null);
                throw new AssertionFailedError("expected IllegalArgumentException was not thrown. updateXML(Object, null)");
            } catch(IllegalArgumentException x) {}
            try {
                binder.updateXML(null, null);
                throw new AssertionFailedError("expected IllegalArgumentException was not thrown. updateXML(null, null)");
            } catch(IllegalArgumentException x) {}
        } catch( Exception x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    /**
     * updateXML(Object, Node) Changes in Jakarta XML Binding object tree are updated in its associated XML parse tree.
     *
     * <p>Legacy test case: updateXML005
     */
    @Test
    public void updateXML005() throws Exception {
        try {
            Binder<Node> binder = getBinder();
            List list = new List( 1, new List( 2, new List( 3 ) ) );
            Document doc;
            binder.marshal( list, doc = createNewDocument() );
            binder.updateXML( list, binder.getXMLNode( list.next ) );
        } catch( JAXBException x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    /**
     * Binder.updateJAXB
     *
     * The test creates bound XML and Jakarta XML Binding object infosets by
     * unmarshalling XML data. Then test updates XML data
     * and calls Binder.updateJAXB method. No exception should
     * be thrown. Test verifies that Jakarta XML Binding object is updated properly.
     *
     * <p>Legacy test case: update002
     */
    @Test
    public void update002() throws Exception {
        Binder<Node> binder;
            try {
                binder = getBinder();
            } catch (JAXBException e) {
                throw new AssertionFailedError("Unable to create valid context or binder", e);
            }
            Document doc;
            try {
               doc = getDocument("Binder.xml");
            } catch (Exception e) {
               throw new AssertionFailedError("Exception is thrown on parsing XML to DOM tree: "+e, e);
            }
            Object jaxbObject;
            try {
                jaxbObject = binder.unmarshal(doc.getDocumentElement());
            } catch (JAXBException e) {
                throw new AssertionFailedError("Error on unmarshal document", e);
            }

            PurchaseOrder po = null;
            if (jaxbObject instanceof JAXBElement) {
                JAXBElement jaxbElement = (JAXBElement) jaxbObject;
                if(jaxbElement.getValue() instanceof PurchaseOrder){
                    po = (PurchaseOrder)jaxbElement.getValue();
                }
            }
            if(po == null){
                throw new AssertionFailedError("Unrecognized unmarshal result");
            }

            NodeList nodeList = doc.getDocumentElement().getElementsByTagNameNS("*","name");
            Element nameElement = (Element) nodeList.item(0);
            for(Node n = nameElement.getFirstChild();n != null; n = n.getNextSibling()){
                if(n.getNodeType() == Node.TEXT_NODE){
                    n.setNodeValue("John Smith");
                }
            }

            try {
                jaxbObject = binder.updateJAXB(doc.getDocumentElement());
            } catch (JAXBException e) {
                throw new AssertionFailedError("Binder.updateJAXB(Node) has thrown JAXBException: "+e, e);
            }

            po = null;
            if (jaxbObject instanceof JAXBElement) {
                JAXBElement jaxbElement = (JAXBElement) jaxbObject;
                if(jaxbElement.getValue() instanceof PurchaseOrder){
                    po = (PurchaseOrder)jaxbElement.getValue();
                }
            }
            if(po == null){
                throw new AssertionFailedError("Unrecognized updateJAXB result");
            }

            if(!po.getShipTo().getName().contains("John Smith")){
                throw new AssertionFailedError("Binder.updateJAXB(Node) failed");
            }
            return;

    }

    /**
     * updateJAXB() Throws: IllegalArgumentException - If node parameter is null
     *
     * <p>Legacy test case: updateJAXB002
     */
    @Test
    public void updateJAXB002() throws Exception {
        try {
            getBinder().updateJAXB(null);
            throw new AssertionFailedError("expected IllegalArgumentException was not thrown");
        } catch( IllegalArgumentException x ){
            // OK
        } catch( JAXBException x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    /**
     * updateJAXB() Throws: JAXBException - If any unexpected problem occurs updating corresponding Jakarta XML Binding mapped content.
     *
     * <p>Legacy test case: updateJAXB003
     */
    @Test
    public void updateJAXB003() throws Exception {
        try {
            Document doc = getDocument("Binder.xml");
            Binder<Node> binder = getBinder();
            PurchaseOrder po = (PurchaseOrder)((JAXBElement)binder.unmarshal(doc.getDocumentElement())).getValue();
            try {
                binder.updateJAXB( doc.createElement("newElement") );
                throw new AssertionFailedError("expected JAXBException was not thrown");
            } catch( JAXBException x ){
                // OK
            }
        } catch( Exception x ){
            throw new AssertionFailedError(x.toString(), x);
        }
        return;

    }

    /**
     * Validation check for {@code Binder.xml}: unmarshals the document with the
     * test's schema set on the {@code Unmarshaller} and marshals the result with the schema set on
     * the {@code Marshaller}.
     *
     * <p>Replaces the {@code JAXBValidationCheckerTest} runs that the JavaTest build generated for
     * this document. An implementation without this optional validation leaves it out by its tag.
     */
    @Test
    @Tag("optional-validation")
    public void validationCheck_Binder() throws Exception {
        validationCheck("Binder.xml");
    }
}
