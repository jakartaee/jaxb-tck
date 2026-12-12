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

package javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext;

import java.util.Collections;
import java.io.StringReader;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.util.GregorianCalendar;
import java.net.URL;
import java.io.InputStream;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;
import javax.xml.XMLConstants;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.SchemaOutputResolver;
import jakarta.xml.bind.PropertyException;
import jakarta.xml.bind.Unmarshaller;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.namespace.QName;
import javax.xml.transform.stream.StreamSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.Result;
import java.io.PrintWriter;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.opentest4j.AssertionFailedError;

import static org.junit.jupiter.api.Assertions.*;

/**
 * General tests of constructors and newInstance methods
 *
 * General tests of constructors and newInstance methods.
 *
 * <p>Tested class: {@code jakarta.xml.bind.JAXBContext}
 *
 * <p>Migrated from {@code jaxb-tck/tests/api/jakarta_xml/bind/JAXBContext/JAXBContext.test.xml}.
 */
@Tag("runtime")
@Tag("positive")
public class JAXBContextTest {

    /** Output of the test (was the JavaTest "ref" writer). */
    private final PrintWriter ref = new PrintWriter(System.out, true);

    public static final String testPackage = "javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext";

    /**
     * class loader that logs loading
     * and delegates to the current context class loader
     **/
    class CustomClassLoader extends ClassLoader {
        public StringBuffer log = new StringBuffer();
        public CustomClassLoader(ClassLoader parent) {
            super(parent);
        }
        public URL getResource(String name) {
            log.append("getResource(")
               .append(name)
               .append(");\n");
            return getParent().getResource(name);
        }
        public InputStream getResourceAsStream(String name) {
            log.append("getResourceAsStream(")
               .append(name)
               .append(");\n");
            return getParent().getResourceAsStream(name);
        }
        public Class loadClass(String name) throws ClassNotFoundException {
            log.append("loadClass(")
               .append(name)
               .append(");\n");
            return getParent().loadClass(name);
        }
    }

    javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.PurchaseOrderType
        createPurchaseOrder_packageWithJAXBIndex(){

        DatatypeFactory datatypeFactory;
        try {
            datatypeFactory = DatatypeFactory.newInstance();
        } catch (DatatypeConfigurationException e) {
            throw new Error("Invalid datatype factory configuration",e);
        }

        javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.Address address =
            new javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.Address();
        address.setName("Alice Smith");
        address.setStreet("123 Maple Street");
        address.setCity("Mill Valley");
        address.setState("CA");
        address.setCountry("USA");
        address.setZip(new BigDecimal(123456));

        javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.Items.Item item = new javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.Items.Item();
        item.setProductName("Lawnmower");
        item.setQuantity(1);
        item.setComment("Confirm this is electric");
        item.setPartNum("872-AA");
        item.setUSPrice(148.95f);

        javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.Items items =
            new javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.Items();
        items.getItem().add(item);

        javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.PurchaseOrderType po =
            new javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.PurchaseOrderType();

        po.setComment("Hurry, my lawn is going wild");
        po.setOrderDate(datatypeFactory.newXMLGregorianCalendar(new GregorianCalendar()));
        po.setShipTo(address);
        po.setBillTo(address);
        po.setItems(items);
        return po;
    }

    class JAXBContextChild extends JAXBContext {
        public final boolean flag;
        public JAXBContextChild() {
            super();
            flag = true;
        }
        public Marshaller createMarshaller() throws JAXBException {
            throw new JAXBException("unexpected call createMarshaller()");
        }
        public Unmarshaller createUnmarshaller() throws JAXBException {
            throw new JAXBException("unexpected call createUnmarshaller()");
        }
    }

    /**
     * <p>Assertion: Default constructor throws no exceptions.
     *
     * <p>Tested member: {@code protected JAXBContext()}
     *
     * <p>Legacy test case: Ctor001
     */
    @Test
    public void Ctor001() throws Exception {
        if ((new JAXBContextChild()).flag) {
                return;
        }
        throw new AssertionFailedError("Failed.");

    }

    /**
     * <p>Assertion: Throws JAXBException if unable to locate a value for the context factory property.
     *
     * <p>Tested member: {@code public static JAXBContext newInstance(java.lang.String contextPath, java.lang.ClassLoader classLoader) throws JAXBException}
     *
     * <p>Legacy test case: newInstance005
     */
    @Test
    public void newInstance005() throws Exception {
        try {
            JAXBContext jc = JAXBContext.newInstance(testPackage + ".unexistent"
                                                    , this.getClass().getClassLoader());

            throw new AssertionFailedError("no exception is thrown");
        } catch (JAXBException e) {
            return;
        }

    }

    /**
     * <p>Assertion: Throws JAXBException if unable to locate a value for the context factory property.
     *
     * <p>Tested member: {@code public static JAXBContext newInstance(java.lang.String contextPath) throws JAXBException}
     *
     * <p>Legacy test case: newInstance006
     */
    @Test
    public void newInstance006() throws Exception {
        ClassLoader oldCCL = Thread.currentThread().getContextClassLoader();

        try {
            Thread.currentThread().setContextClassLoader(this.getClass().getClassLoader());

            JAXBContext jc = JAXBContext.newInstance(testPackage + ".unexistent");

            Thread.currentThread().setContextClassLoader(oldCCL);

            throw new AssertionFailedError("no exception is thrown");
        } catch (JAXBException e) {
            return;
        } finally {
            Thread.currentThread().setContextClassLoader(oldCCL);
        }

    }

    /**
     * JAXBContext.newInstance(Class...)
     *
     * Tests that newInstance(Class..) creates a new instance of jaxbContext if correct classes are passed as parameters.
     *
     * <p>Assertion: newInstance(Class ...) creates a jaxbContext with no exception if valid classes are passed as a parameter
     *
     * <p>Tested member: {@code public static JAXBContext newInstance( Class... classesToBeBound ) throws JAXBException}
     *
     * <p>Legacy test case: newInstance007
     */
    @Test
    public void newInstance007() throws Exception {
        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(
                    javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.PurchaseOrderType.class
                );
        } catch (JAXBException e) {
            throw new AssertionFailedError("Failed to create jaxb context using PurchaseOrderType.class"+e, e);
        }
        if(jaxbContext == null){
            throw new AssertionFailedError("JAXBContext.newInstance(Class ...) returned null");
        }
        return;

    }

    /**
     * <p>Assertion: IllegalArgumentException - if the parameter contains null (i.e., newInstance(null);)
     *
     * <p>Tested member: {@code public static JAXBContext newInstance( Class... classesToBeBound ) throws JAXBException}
     *
     * <p>Legacy test case: newInstance007a
     */
    @Test
    public void newInstance007a() throws Exception {
        try {
            try {
                JAXBContext jaxbContext = JAXBContext.newInstance(
                        javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.PurchaseOrderType.class, null );
                throw new AssertionFailedError("Expected IllegalArgumentException wasn't thrown");
            } catch( IllegalArgumentException x ){ /* expected */ }
        } catch (JAXBException e) {
            throw new AssertionFailedError("Failed to create jaxb context using PurchaseOrderType.class"+e, e);
        }
        return;

    }

    /**
     * JAXBContext.newInstance(Class[],Map)
     *
     * Tests that newInstance(Class[],Map) creates a new instance of jaxbContext if correct classes are passed as parameters.
     *
     * <p>Assertion: newInstance(Class,Map) creates a jaxbContext with no exception if valid classes are passed as a parameter
     *
     * <p>Tested member: {@code public static JAXBContext newInstance( Class[] classesToBeBound, Map properties ) throws JAXBException}
     *
     * <p>Legacy test case: newInstance008
     */
    @Test
    public void newInstance008() throws Exception {
        JAXBContext jaxbContext;
        try {
            Map<String, ?> props = new HashMap<String, Object>();
            jaxbContext = JAXBContext.newInstance(
                    new Class[] {javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.PurchaseOrderType.class},
                    props );
        } catch (JAXBException e) {
            throw new AssertionFailedError("Failed to create jaxb context using PurchaseOrderType.class"+e, e);
        }
        if(jaxbContext == null){
            throw new AssertionFailedError("JAXBContext.newInstance(Class ...) returned null");
        }
        return;

    }

    // excluded in tck.jtx: 6733227 ri_spec_bug (PLAN-A step 9)
    /**
     * <p>Assertion: IllegalArgumentException - if the parameter contains null (i.e., newInstance(null);)
     *                 properties - provider-specific properties. Can be null, which means the same thing as passing in an empty map.
     *
     * <p>Tested member: {@code public static JAXBContext newInstance( Class[] classesToBeBound, Map properties ) throws JAXBException}
     *
     * <p>Legacy test case: newInstance008a
     */
    @Test
    @Tag("excluded")
    public void newInstance008a() throws Exception {
        try {
            Map<String, ?> props = new HashMap<String, Object>();
            try {
                JAXBContext.newInstance(
                        new Class[] {javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.PurchaseOrderType.class, null},
                        props );
                throw new AssertionFailedError("Expected IllegalArgumentException wasn't thrown ({class, null}, map)");
            } catch( IllegalArgumentException x ){ /* expected */ }
            try {
                JAXBContext.newInstance(
                        new Class[] {javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index.PurchaseOrderType.class},
                        null );
            } catch( IllegalArgumentException x ){ 
                /* unexpected */
                throw new AssertionFailedError("Unexpected IllegalArgumentException was thrown ({class}, null)"); 
            }

            try {
                JAXBContext.newInstance( null, props );
                throw new AssertionFailedError("Expected IllegalArgumentException wasn't thrown (null, map)");
            } catch( IllegalArgumentException x ){ /* expected */ }

        } catch (JAXBException e) {
            throw new AssertionFailedError("Failed to create jaxb context using PurchaseOrderType.class"+e, e);
        }
        return;

    }

    /**
     * JAXBContext.newInstance(Class...)
     *
     * Tests that newInstance(Class..) throws JAXBException exception when class tree have colliding type names.
     * An attempt to create new instance of jaxb context with a class PurchaseOrder, that reference
     * a class Address. PurchaseOrder and Address have the same type name. (XMLType annotation).
     * JAXBException should be thrown.
     *
     * <p>Assertion: newInstance(Class..) throws JAXBException when class tree have colliding type names.
     *
     * <p>Tested member: {@code public static JAXBContext newInstance( Class... classesToBeBound ) throws JAXBException}
     *
     * <p>Legacy test case: newInstance009
     */
    @Test
    public void newInstance009() throws Exception {
        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(
                    javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.colliding_type_names.PurchaseOrderType.class
                );
        } catch (JAXBException e) {
            ref.println("JAXBException is thrown - ok");
            e.printStackTrace();

            return;
        }
        throw new AssertionFailedError("Failed. PurchaseOrder and Address (referenced from PurchaseOrder) have colliding type names - but no exception is thrown");

    }

    /**
     * JAXBContext.newInstance(Class...) - no parameters
     *
     * Tests that newInstance(Class...) with empty parameter list creates a new instance
     * of JAXBContext that "knows" about spec-defined classes. An element that contains
     * a value of type String (xsd:string) is marshalled and then unmarshalled using
     * "Unmarshal by Declared Type" method. No exception is thrown and resulting String
     * is equal to initial.
     *
     * <p>Assertion: newInstance(Class...) with empty parameter list creates a new instance of JAXBContext that "knows" about spec-defined classes.
     *
     * <p>Tested member: {@code public static JAXBContext newInstance( Class... classesToBeBound ) throws JAXBException}
     *
     * <p>Legacy test case: newInstance010
     */
    @Test
    public void newInstance010() throws Exception {
        JAXBContext context;
        try {
            context = JAXBContext.newInstance();
        } catch (JAXBException e) {
            throw new AssertionFailedError("JAXBContext.newInstance() failed. Should return an instance that only knows about spec-defined classes", e);
        }

        QName rootQName = new QName("jck-jaxb-test/JAXBContext/testDefaultNewInstance","root","jck");

        Marshaller marshaller;
        try {
            marshaller = context.createMarshaller();
        } catch (JAXBException e) {
            throw new AssertionFailedError("jaxbContext.createMarshaller() failed: "+e, e);
        }
        StringWriter writer = new StringWriter();
        try {
            marshaller.setProperty("jaxb.formatted.output",Boolean.TRUE);
        } catch (PropertyException e1) {
            e1.printStackTrace();
        }
        final String value = "String value";
        try {
            marshaller.marshal(new JAXBElement<String>(rootQName,String.class,value),writer);
        } catch (JAXBException e) {
            throw new AssertionFailedError("Marshalling of String failed:"+e, e);
        }
        ref.println(" ---- newInstance010 : marshalled document ---- ");
        ref.println(writer.toString());
        ref.println(" ----------------------------------------------- ");
        Unmarshaller unmarshaller;
        try {
            unmarshaller = context.createUnmarshaller();
        } catch (JAXBException e) {
            throw new AssertionFailedError("Failed to create Unmarshaller "+e, e);
        }

        JAXBElement<String> unmarshalled;
        try {
            unmarshalled = unmarshaller.unmarshal(new StreamSource(new StringReader(writer.toString())),String.class);
        } catch (JAXBException e) {
            throw new AssertionFailedError("Unmarshalling failed. Cause"+e+"\n xml: \n"+writer.toString(), e);
        }
        if(!value.equals(unmarshalled.getValue())){
            throw new AssertionFailedError("Unmarshalled value is not equal to previously marshalled value.");
        }
        return;

    }

    /**
     * JAXBContext.newInstance(String) - package contains jaxb.index
     *
     * Tests that newInstance(String) creates a new instance of jaxbContext package passed as a parameter contains correct jaxb.index file.
     *
     * <p>Assertion: newInstance(String) creates a jaxbContext with no exception if valid jaxb.index exists in the package, passed as a parameter. Package contains jaxb-annotated classes and a valid jaxb.index file.
     *
     * <p>Tested member: {@code public static JAXBContext newInstance(String contextPath) throws JAXBException}
     *
     * <p>Legacy test case: newInstance011
     */
    @Test
    public void newInstance011() throws Exception {
        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(
                    "javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_with_jaxb_index"
                    );
        } catch (JAXBException e) {
            throw new AssertionFailedError("Cannot create jaxb context - package contains a valid jaxb.index file.", e);
        }
        return;

    }

    /**
     * JAXBContext.newInstance(String) - package does not contain neither jaxb.index file nor ObjectFactory class
     *
     * Tests that newInstance(String) throws a JAXBException when package does not contain neither jaxb.index file nor ObjectFactory class
     *
     * <p>Assertion: newInstance(String) throws a JAXBException when package does not contain neither jaxb.index file nor ObjectFactory class.
     *
     * <p>Tested member: {@code public static JAXBContext newInstance(String contextPath) throws JAXBException}
     *
     * <p>Legacy test case: newInstance012
     */
    @Test
    public void newInstance012() throws Exception {
        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(
                    "javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_without_jaxb_index"
                    );
        } catch (JAXBException e) {
            ref.println("JAXBException is thrown - ok");
            e.printStackTrace();

            return;
        }
        throw new AssertionFailedError("Failed - no exception. newInstance(String contextPath) - package in contextPath contains jaxb-annotated classes but does not contain jaxb-index");

    }

    /**
     * JAXBContext.generateSchema(SchemaOutputResolver)
     *
     * Tests that JAXBContext.generateSchema() works
     *
     * <p>Assertion: generateSchema(SchemaOutputResolver) generates schema for jaxb annotated classes
     *
     * <p>Tested member: {@code public void generateSchema(SchemaOutputResolver outputResolver) throws IOException}
     *
     * <p>Legacy test case: schemagen001
     */
    @Test
    public void schemagen001() throws Exception {
        class MySchemaOutputResolver extends SchemaOutputResolver{
            private String _nameSpaceURI;
            private String _suggestedFileName;
            private StringWriter _stringWriter;

            public MySchemaOutputResolver(StringWriter writer) {
                super();
                _stringWriter = writer;
            }

            public Result createOutput(String namespaceUri, String suggestedFileName) throws IOException {
                _nameSpaceURI = namespaceUri;
                _suggestedFileName = suggestedFileName;
                StreamResult result = new StreamResult(_stringWriter);
                result.setSystemId(new java.io.File(suggestedFileName));
                return result;
            }

            public String getNameSpaceURI() {
                return _nameSpaceURI;
            }

            public String getSuggestedFileName() {
                return _suggestedFileName;
            }
        }

        StringWriter writer = new StringWriter();
        MySchemaOutputResolver resolver = new MySchemaOutputResolver(writer);

        JAXBContext jaxbContext;
        try {
            jaxbContext = JAXBContext.newInstance(
                    javasoft.sqe.tests.api.jakarta.xml.bind.JAXBContext.package_without_jaxb_index.PurchaseOrderType.class
                );
        } catch (JAXBException e) {
            throw new AssertionFailedError("Failed to create jaxb context using PurchaseOrderType.class"+e, e);
        }

        try {
            jaxbContext.generateSchema(resolver);
        } catch (IOException e) {
            throw new AssertionFailedError("Exception while generated schema: "+e, e);
        }

        String schemaString = writer.toString();
        ref.println("Namespace URI: "+resolver.getNameSpaceURI());
        ref.println("Suggested file name: "+resolver.getSuggestedFileName());
        ref.println("Schema:");
        ref.println(schemaString);

        if(!"jck-jaxb-test/JAXBContext/package_without_jaxb_index".equals(resolver.getNameSpaceURI())){
            throw new AssertionFailedError("Invalid namespace uri:"+resolver.getNameSpaceURI());
        }

        if(schemaString.length() == 0){
            throw new AssertionFailedError("No schema is generated.");
        }

        return;

    }
}
