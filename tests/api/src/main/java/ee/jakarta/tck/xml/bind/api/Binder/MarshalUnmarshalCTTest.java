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
import jakarta.xml.bind.annotation.*;
import jakarta.xml.bind.Binder;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.UnmarshalException;
import jakarta.xml.bind.MarshalException;
import jakarta.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.xml.sax.SAXException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;
import javasoft.sqe.tests.api.jakarta.xml.bind.CTTestSupport;

import static org.junit.jupiter.api.Assertions.*;

import javasoft.sqe.tests.api.jakarta.xml.bind.Binder.binding.*;

/**
 * Binder.unmarshal - Binder.marshal
 *
 * Compile a simple schema to create a java binding classes.
 * Test an available implementation of the
 * jakarta.xml.bind.Binder marshal/unmarshal methods.
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/Binder/MarshalUnmarshal.test.xml}.
 */
public class MarshalUnmarshalCTTest extends CTTestSupport {

    public MarshalUnmarshalCTTest() {
        super("Binder.xsd");
    }


    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "MyClass", propOrder = { "name", "street", "city", "country" })
    static public class MyClass {
        public String name = "name", street = "street", city = null, country;
    }

    public Binder<Node> getBinder() throws JAXBException{
        JAXBContext jaxbContext = getJAXBContext();
        return jaxbContext.createBinder();
    }

    public Binder<Node> getBinderObject(JAXBContext jaxbContext) {
        try {
            if(jaxbContext == null)
                 jaxbContext = getJAXBContext();
            return jaxbContext.createBinder();
        } catch( JAXBException x ){
            x.printStackTrace();
            throw new RuntimeException(x);
        }
    }

    public Document getDocument(String doc) throws ParserConfigurationException, SAXException, IOException{
        URL documentURL = getDocumentURL(doc);
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setNamespaceAware(true);
        DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
        return documentBuilder.parse(documentURL.openStream());
    }

    public Document getDocumentObject(String doc) {
        try {
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            documentBuilderFactory.setNamespaceAware(true);
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();
            URL documentURL = getDocumentURL(doc);
            return documentBuilder.parse(documentURL.openStream());
        } catch( Exception x ){
            x.printStackTrace();
            throw new RuntimeException(x);
        }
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
     * Binder{org.w3c.dom.Node}.unmarshal(org.w3c.dom.Node)
     *
     * The test checks that
     * Binder{org.w3c.dom.Node}.unmarshal(org.w3c.dom.Node)
     * unmarshals XML data from the DOM tree and return the
     * resulting content tree. unmarshal(org.w3c.dom.Node)
     * returns a non null object. The validation is switched
     * off by default.
     *
     * <p>Legacy test case: unmarshal001
     */
    @Test
    public void unmarshal001() throws Exception {

        ErrorCollector eh = new ErrorCollector();
        Binder<Node> binder;
        try{
            binder = getBinder();
        }catch(JAXBException e){
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }
        try{
            eh.setParent(binder.getEventHandler());
            binder.setEventHandler(eh);
        }catch(JAXBException e){
            throw new AssertionFailedError("Error on setting event handler", e);
        }
        try{
            Object o = binder.unmarshal(getDocument("Binder.xml"));
            if(o == null){
                throw new AssertionFailedError("unmarshal(\"Binder.xml\") returns null");
            }
            if(!eh.hasEvents()){
                return;
            }
            throw new AssertionFailedError("No exception is thrown but some error events are handled");
        }catch(JAXBException jaxbe){
            jaxbe.printStackTrace();
            if (!eh.hasEvents()) {
                throw new AssertionFailedError("no error events are handled but " + jaxbe + " is thrown");
            }
            throw new AssertionFailedError(jaxbe.toString());
        }catch(Exception e){
            throw new AssertionFailedError("Exception is thrown: "+e, e);
        }finally{
            eh.printEvents(ref);
        }

    }

    /**
     * Binder{org.w3c.dom.Node}.unmarshal(org.w3c.dom.Node) - with validation
     *
     * The test checks that
     * Binder{org.w3c.dom.Node}.unmarshal(org.w3c.dom.Node)
     * unmarshals XML data from the DOM tree and return the
     * resulting content tree. unmarshal(org.w3c.dom.Node)
     * returns a non null object. The validation is switched
     * on.
     *
     * <p>Legacy test case: unmarshal002
     */
    @Test
    public void unmarshal002() throws Exception {
        ErrorCollector eh = new ErrorCollector();
        Binder<Node> binder;
        try{
            binder = getBinder();
        }catch(JAXBException e){
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }

        binder.setSchema(schema);

        try{
            eh.setParent(binder.getEventHandler());
            binder.setEventHandler(eh);
        }catch(JAXBException e){
            throw new AssertionFailedError("Error on setting event handler", e);
        }
        try{
            Object o = binder.unmarshal(getDocument("Binder.xml"));
            if(o == null){
                throw new AssertionFailedError("unmarshal(\"Binder.xml\") returns null");
            }
            if(!eh.hasEvents()){
                return;
            }
            throw new AssertionFailedError("No exception is thrown but some error events are handled");
        }catch(JAXBException jaxbe){
            jaxbe.printStackTrace();
            if (!eh.hasEvents()) {
                throw new AssertionFailedError("no error events are handled but " + jaxbe + " is thrown");
            }
            throw new AssertionFailedError(jaxbe.toString());
        }catch(Exception e){
            throw new AssertionFailedError("Exception is thrown: "+e, e);
        }finally{
            eh.printEvents(ref);
        }
    }

    /**
     * Binder{org.w3c.dom.Node}.unmarshal(org.w3c.dom.Node) - invalid data
     *
     * The test checks that
     * Binder{org.w3c.dom.Node}.unmarshal(org.w3c.dom.Node)
     * unmarshals XML data from the DOM tree. The DOM tree is invalid.
     * The vaildation is switched on. Registered validation event handler
     * always returns true.
     * unmarshal(org.w3c.dom.Node) does not throw exception,
     * returns a non-null object.
     *
     * <p>Legacy test case: unmarshal003
     */
    @Test
    public void unmarshal003() throws Exception {
        MyValidationEventHandler validationEventHandler = new MyValidationEventHandler();
        Binder<Node> binder;
        try{
            binder = getBinder();
        }catch(JAXBException e){
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }

        binder.setSchema(schema);

        try{
            binder.setEventHandler(validationEventHandler);
        }catch(JAXBException e){
            throw new AssertionFailedError("Error on setting event handler", e);
        }
        try{
            Object o = binder.unmarshal(getDocument("Binder_invalid.xml"));
            if(o == null){
                throw new AssertionFailedError("unmarshal(\"Binder_invalid.xml\") returns null");
            }
            if(!validationEventHandler.hasEvents()){
                throw new AssertionFailedError("No validation events are handled");
            }
            if(o instanceof JAXBElement){
                JAXBElement jaxbElement = (JAXBElement) o;
                if(jaxbElement.getValue() instanceof PurchaseOrder){
                    return;
                }
            }
            throw new AssertionFailedError("Result unrecognized.");
        }catch(JAXBException jaxbe){
            jaxbe.printStackTrace();
            if (!validationEventHandler.hasEvents()) {
                throw new AssertionFailedError("no error events are handled but " + jaxbe + " is thrown");
            }
            throw new AssertionFailedError(jaxbe.toString());
        }catch(Exception e){
            throw new AssertionFailedError("Exception is thrown: "+e, e);
        }finally{
            validationEventHandler.printEvents(ref);
        }
    }

    /**
     * This method throws UnmarshalException when the Binder's JAXBContext does not have a mapping for the XML element name or the type, specifiable via @xsi:type, of xmlNode  to a Jakarta XML Binding mapped class.
     *
     * <p>Legacy test case: unmarshal004
     */
    @Test
    public void unmarshal004() throws Exception {

        try {
            getBinderObject(null).unmarshal(getDocumentObject("unmarshal004.xml"));
            throw new AssertionFailedError("expected exception UnmarshalException was not thrown");
        } catch(UnmarshalException e){
            return;
        } catch(JAXBException x){
            x.printStackTrace();
            throw new RuntimeException(x);
        }


    }

    /**
     * Throws: IllegalArgumentException - If the node parameter is null
     *
     * <p>Legacy test case: unmarshal005
     */
    @Test
    public void unmarshal005() throws Exception {

        try {
            getBinderObject(null).unmarshal(null);
            throw new AssertionFailedError("expected exception IllegalArgumentException was not thrown");
        } catch(IllegalArgumentException e){
            return;
        } catch(JAXBException x){
            x.printStackTrace();
            throw new RuntimeException(x);
        }


    }

    /**
     * When getSchema() is non-null, xmlNode  and its descendants is validated during this operation.
     *
     * <p>Legacy test case: unmarshal006
     */
    @Test
    public void unmarshal006() throws Exception {

        try {
            Binder<Node> binder = getBinderObject(null);
            Document document = getDocumentObject("Binder_invalid.xml");
            binder.setSchema( null ); // disable validation (for sure)
            binder.unmarshal( document );

            binder.setSchema(schema);
            try {
                binder.unmarshal( document );
            } catch( UnmarshalException x ){
                return;
            }
            throw new AssertionFailedError("expected exception UnmarshalException was not thrown");
        } catch(JAXBException x){
            x.printStackTrace();
            throw new RuntimeException(x);
        }


    }

    /**
     * Unmarshal XML root element by provided declaredType to a Jakarta XML Binding object tree.
     *
     * <p>Legacy test case: unmarshal007
     */
    @Test
    public void unmarshal007() throws Exception {

        try {
            // JAXBElement<PurchaseOrder> elem =
            getBinderObject(null).unmarshal( getDocumentObject("unmarshal004.xml"),
                                            PurchaseOrder.class );
            return;
        } catch(JAXBException x){
            x.printStackTrace();
            throw new RuntimeException(x);
        }


    }

    /**
     * Throws: IllegalArgumentException - If any of the input parameters are null
     *
     * <p>Legacy test case: unmarshal008
     */
    @Test
    public void unmarshal008() throws Exception {

        try {
            Binder<Node> binder = getBinderObject(null);
            try {
                binder.unmarshal( null, PurchaseOrder.class );
                throw new AssertionFailedError("expected exception IllegalArgumentException was not thrown. (null, class)");
            } catch(IllegalArgumentException e){}
            try {
                binder.unmarshal( getDocumentObject("Binder.xml"), null );
                throw new AssertionFailedError("expected exception IllegalArgumentException was not thrown. (doc, null)");
            } catch(IllegalArgumentException e){}
            try {
                binder.unmarshal( null, null );
                throw new AssertionFailedError("expected exception IllegalArgumentException was not thrown. (null, null)");
            } catch(IllegalArgumentException e){}
            return;
        } catch(JAXBException x){
            x.printStackTrace();
            throw new RuntimeException(x);
        }


    }

    /**
     * When getSchema() is non-null, xmlNode and its descendants is validated during this operation.
     *
     * <p>Legacy test case: unmarshal009
     */
    @Test
    public void unmarshal009() throws Exception {

        try {
            Binder<Node> binder = getBinderObject(null);
            Document document = getDocumentObject("unmarshal004.xml");
            binder.setSchema( null ); // disable validation (for sure)
            binder.unmarshal( document, PurchaseOrder.class );

            binder.setSchema(schema);
            try {
                binder.unmarshal( document, PurchaseOrder.class );
            } catch( UnmarshalException x ){
                return;
            }
            throw new AssertionFailedError("expected exception UnmarshalException was not thrown");
        } catch(JAXBException x){
            x.printStackTrace();
            throw new RuntimeException(x);
        }


    }

    /**
     * Binder{org.w3c.dom.Node}.marshal(java.lang.Object,org.w3c.dom.Node)
     *
     * The test checks that
     * Binder{org.w3c.dom.Node}.marshal(java.lang.Object,org.w3c.dom.Node)
     * marshals an Object data to a DOM tree.
     * marshal(java.lang.Object,org.w3c.dom.Node) does not throw exception,
     * resulting DOM is checked.
     *
     * <p>Legacy test case: marshal001
     */
    @Test
    public void marshal001() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }
        //Create PurchaseOrder object
        Address shipTo = new Address();

        shipTo.setName("Alice Smith");
        shipTo.setStreet("123 Maple Street");
        shipTo.setCity("Mill Valley,CA");
        shipTo.setCountry("US");

        Items items = new Items();
        items.getItem().add("Item 1");
        items.getItem().add("Item 2");

        PurchaseOrder po = new PurchaseOrder();
        po.setShipTo(shipTo);
        po.setItems(items);

        //Create document
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setNamespaceAware(true);
        Document doc;
        try {
            doc = documentBuilderFactory.newDocumentBuilder().newDocument();
        } catch (ParserConfigurationException e) {
            throw new AssertionFailedError("Cannot create Document due to exception: "+e, e);
        }
        try {
            binder.marshal((new ObjectFactory()).createPurchaseOrder(po),doc);
        } catch (JAXBException e) {
            throw new AssertionFailedError("Exception on marshal: "+e, e);
        }

        Element purchaseOrderElement = doc.getDocumentElement();
        //check PurchaseOrder
        if(purchaseOrderElement == null || !"purchaseOrder".equals(purchaseOrderElement.getLocalName())){
            throw new AssertionFailedError("Result unrecognized");
        }
        Node n = purchaseOrderElement.getFirstChild();
        while(n != null && n.getNodeType() != Node.ELEMENT_NODE){
            n = n.getNextSibling();
        }
        Element elem = (Element)n;
        if(elem == null || !"shipTo".equals(elem.getLocalName())){
            throw new AssertionFailedError("Result unrecognized");
        }
        n = n.getNextSibling();
        while(n != null && n.getNodeType() != Node.ELEMENT_NODE){
            n = n.getNextSibling();
        }
        elem = (Element)n;
        if(elem == null || !"items".equals(elem.getLocalName())){
            throw new AssertionFailedError("Result unrecognized");
        }
        return;

    }

    /**
     * Binder{org.w3c.dom.Node}.marshal(java.lang.Object,org.w3c.dom.Node) - jaxb object is null
     *
     * The test checks that
     * Binder{org.w3c.dom.Node}.marshal(java.lang.Object jaxbObject,org.w3c.dom.Node node)
     * throws an IllegalArgumentException if jaxbObject parameter is null.
     *
     * <p>Legacy test case: marshal002
     */
    @Test
    public void marshal002() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }

        //Create document
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
        documentBuilderFactory.setNamespaceAware(true);
        Document doc;
        try {
            doc = documentBuilderFactory.newDocumentBuilder().newDocument();
        } catch (ParserConfigurationException e) {
            throw new AssertionFailedError("Cannot create Document due to exception: "+e, e);
        }
        try {
            binder.marshal(null,doc);
            throw new AssertionFailedError("Binder.marshal(null,somenode) must throw an IllegalArgumentException");
        } catch (JAXBException e) {
            throw new AssertionFailedError("Binder.marshal(null,somenode) has thrown an JAXBException instead of IllegalArgumentException: "+e, e);
        } catch (IllegalArgumentException x){
            return;
        } catch (NullPointerException npe){
            throw new AssertionFailedError("Binder.marshal(null,somenode) has thrown a NullPointerException instead of IllegalArgumentException: "+npe, npe);
        }

    }

    /**
     * Binder{org.w3c.dom.Node}.marshal(java.lang.Object,org.w3c.dom.Node) - node is null
     *
     * The test checks that
     * Binder{org.w3c.dom.Node}.marshal(java.lang.Object jaxbObject,org.w3c.dom.Node node)
     * throws an IllegalArgumentException if node parameter is null.
     *
     * <p>Legacy test case: marshal003
     */
    @Test
    public void marshal003() throws Exception {
        Binder<Node> binder;
        try {
            binder = getBinder();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unable to create valid context or binder", e);
        }
        //Create PurchaseOrder object
        Address shipTo = new Address();

        shipTo.setName("Alice Smith");
        shipTo.setStreet("123 Maple Street");
        shipTo.setCity("Mill Valley,CA");
        shipTo.setCountry("US");

        Items items = new Items();
        items.getItem().add("Item 1");
        items.getItem().add("Item 2");

        PurchaseOrder po = new PurchaseOrder();
        po.setShipTo(shipTo);
        po.setItems(items);

        try {
            binder.marshal((new ObjectFactory()).createPurchaseOrder(po),null);
            throw new AssertionFailedError("Binder.marshal(jaxbObject,null) must throw an IllegalArgumentException");
        } catch (JAXBException e) {
            throw new AssertionFailedError("Binder.marshal(jaxbObject,null) has thrown an JAXBException instead of IllegalArgumentException: "+e, e);
        } catch (IllegalArgumentException x){
            return;
        }  catch (NullPointerException npe){
            throw new AssertionFailedError("Binder.marshal(jaxbObject,null) has thrown a NullPointerException instead of IllegalArgumentException: "+npe, npe);
        }

    }

    /**
     * When getSchema() is non-null, the marshalled xml content is validated during this operation.
     *
     * <p>Legacy test case: marshal004
     */
    @Test
    public void marshal004() throws Exception {
        MyClass my = new MyClass();

        try {
            Binder<Node> binder = getBinderObject( JAXBContext.newInstance(MyClass.class) );
            binder.marshal(new JAXBElement<MyClass>( new QName("jck-jaxb-test/Binder", "MyClass"), MyClass.class, my ),
                                            createNewDocument());
            binder.setSchema(schema);
            try {
                binder.marshal(new JAXBElement<MyClass>( new QName("jck-jaxb-test/Binder", "MyClass"), MyClass.class, my ),
                                                createNewDocument());
                throw new AssertionFailedError("expected exception MarshalException was not thrown.");
            } catch( MarshalException x ){
                return;
            }
        } catch (JAXBException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }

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
