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

package javasoft.sqe.tests.java2schema.DefaultMapping;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import javasoft.sqe.tests.api.jakarta.xml.bind.SchemaGenTestSupport;

/**
 * Tests to check default mapping
 *
 * <p>Migrated from {@code tests/java2schema/DefaultMapping/DefaultMappingTest.test.xml}.
 */
@Tag("positive")
@Tag("runtime")
public class DefaultMappingTestTest extends SchemaGenTestSupport {

    public DefaultMappingTestTest() {
        super(new String[] {
                "StringTest",
                "URITest",
                "RenderingHintsTest",
                "TabularDataSupportTest",
                "QNameTest",
                "XMLGregorianCalendarTest",
                "AuthProviderTest",
                "WeakHashMapTest",
                "BooleanTest",
                "ContainersTest",
                "ByteTest",
                "DateTest",
                "AbstractMapTest",
                "ObjectTest",
                "GenericTExtendsTest",
                "ListGenericSuperTest",
                "DataHandlerTest",
                "GenericTTest",
                "BigIntegerTest",
                "SourceTest",
                "UUIDTest",
                "IntegerTest",
                "ConcurrentHashMapTest",
                "SortedMapTest",
                "LongTest",
                "DoubleTest",
                "IdentityHashMapTest",
                "FloatTest",
                "ConcurrentMapTest",
                "AttributesTest",
                "ShortTest",
                "ProviderTest",
                "HashMapTest",
                "PropertiesTest",
                "LinkedHashMapTest",
                "HashtableTest",
                "BigDecimalTest",
                "DurationTest",
                "MapTest",
                "ImageTest",
                "ByteArrayTest",
                "UIDefaultsTest",
                "CalendarTest",
                "ListGenericExtendsTest",
                "TreeMapTest"
            }, new String[] {
                "BooleanTest.java",
                "ByteTest.java",
                "ShortTest.java",
                "IntegerTest.java",
                "LongTest.java",
                "FloatTest.java",
                "DoubleTest.java",
                "StringTest.java",
                "BigIntegerTest.java",
                "BigDecimalTest.java",
                "CalendarTest.java",
                "DateTest.java",
                "QNameTest.java",
                "URITest.java",
                "XMLGregorianCalendarTest.java",
                "DurationTest.java",
                "ObjectTest.java",
                "ImageTest.java",
                "DataHandlerTest.java",
                "SourceTest.java",
                "UUIDTest.java",
                "ByteArrayTest.java",
                "GenericTTest.java",
                "GenericTExtendsTest.java",
                "ListGenericExtendsTest.java",
                "ListGenericSuperTest.java",
                "ContainersTest.java",
                "MapTest.java",
                "ConcurrentMapTest.java",
                "SortedMapTest.java",
                "AbstractMapTest.java",
                "AttributesTest.java",
                "AuthProviderTest.java",
                "ConcurrentHashMapTest.java",
                "HashMapTest.java",
                "HashtableTest.java",
                "IdentityHashMapTest.java",
                "LinkedHashMapTest.java",
                "PropertiesTest.java",
                "ProviderTest.java",
                "RenderingHintsTest.java",
                "TabularDataSupportTest.java",
                "TreeMapTest.java",
                "UIDefaultsTest.java",
                "WeakHashMapTest.java"
            });
    }

    /**
     * tests mapping 'null' to 'java.lang.Boolean'
     *
     * <p>Legacy test case: BooleanTest
     */
    @Test
    public void BooleanTest() {
        checkElementType(Mode.RUNTIME, "booleanTest", "java.lang.Boolean", "http://www.w3.org/2001/XMLSchema", "boolean");
    }

    /**
     * Same as {@link #BooleanTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void BooleanTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "booleanTest", "java.lang.Boolean", "http://www.w3.org/2001/XMLSchema", "boolean");
    }

    /**
     * tests mapping 'null' to 'java.lang.Byte'
     *
     * <p>Legacy test case: ByteTest
     */
    @Test
    public void ByteTest() {
        checkElementType(Mode.RUNTIME, "byteTest", "java.lang.Byte", "http://www.w3.org/2001/XMLSchema", "byte");
    }

    /**
     * Same as {@link #ByteTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void ByteTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "byteTest", "java.lang.Byte", "http://www.w3.org/2001/XMLSchema", "byte");
    }

    /**
     * tests mapping 'null' to 'java.lang.Short'
     *
     * <p>Legacy test case: ShortTest
     */
    @Test
    public void ShortTest() {
        checkElementType(Mode.RUNTIME, "shortTest", "java.lang.Short", "http://www.w3.org/2001/XMLSchema", "short");
    }

    /**
     * Same as {@link #ShortTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void ShortTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "shortTest", "java.lang.Short", "http://www.w3.org/2001/XMLSchema", "short");
    }

    /**
     * tests mapping 'null' to 'java.lang.Integer'
     *
     * <p>Legacy test case: IntegerTest
     */
    @Test
    public void IntegerTest() {
        checkElementType(Mode.RUNTIME, "integerTest", "java.lang.Integer", "http://www.w3.org/2001/XMLSchema", "int");
    }

    /**
     * Same as {@link #IntegerTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void IntegerTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "integerTest", "java.lang.Integer", "http://www.w3.org/2001/XMLSchema", "int");
    }

    /**
     * tests mapping 'null' to 'java.lang.Long'
     *
     * <p>Legacy test case: LongTest
     */
    @Test
    public void LongTest() {
        checkElementType(Mode.RUNTIME, "longTest", "java.lang.Long", "http://www.w3.org/2001/XMLSchema", "long");
    }

    /**
     * Same as {@link #LongTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void LongTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "longTest", "java.lang.Long", "http://www.w3.org/2001/XMLSchema", "long");
    }

    /**
     * tests mapping 'null' to 'java.lang.Float'
     *
     * <p>Legacy test case: FloatTest
     */
    @Test
    public void FloatTest() {
        checkElementType(Mode.RUNTIME, "floatTest", "java.lang.Float", "http://www.w3.org/2001/XMLSchema", "float");
    }

    /**
     * Same as {@link #FloatTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void FloatTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "floatTest", "java.lang.Float", "http://www.w3.org/2001/XMLSchema", "float");
    }

    /**
     * tests mapping 'null' to 'java.lang.Double'
     *
     * <p>Legacy test case: DoubleTest
     */
    @Test
    public void DoubleTest() {
        checkElementType(Mode.RUNTIME, "doubleTest", "java.lang.Double", "http://www.w3.org/2001/XMLSchema", "double");
    }

    /**
     * Same as {@link #DoubleTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void DoubleTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "doubleTest", "java.lang.Double", "http://www.w3.org/2001/XMLSchema", "double");
    }

    /**
     * tests mapping 'null' to 'java.lang.String'
     *
     * <p>Legacy test case: StringTest
     */
    @Test
    public void StringTest() {
        checkElementType(Mode.RUNTIME, "stringTest", "java.lang.String", "http://www.w3.org/2001/XMLSchema", "string");
    }

    /**
     * Same as {@link #StringTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void StringTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "stringTest", "java.lang.String", "http://www.w3.org/2001/XMLSchema", "string");
    }

    /**
     * tests mapping 'null' to 'java.math.BigInteger'
     *
     * <p>Legacy test case: BigIntegerTest
     */
    @Test
    public void BigIntegerTest() {
        checkElementType(Mode.RUNTIME, "bigIntegerTest", "java.math.BigInteger", "http://www.w3.org/2001/XMLSchema", "integer");
    }

    /**
     * Same as {@link #BigIntegerTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void BigIntegerTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "bigIntegerTest", "java.math.BigInteger", "http://www.w3.org/2001/XMLSchema", "integer");
    }

    /**
     * tests mapping 'null' to 'java.math.BigDecimal'
     *
     * <p>Legacy test case: BigDecimalTest
     */
    @Test
    public void BigDecimalTest() {
        checkElementType(Mode.RUNTIME, "bigDecimalTest", "java.math.BigDecimal", "http://www.w3.org/2001/XMLSchema", "decimal");
    }

    /**
     * Same as {@link #BigDecimalTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void BigDecimalTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "bigDecimalTest", "java.math.BigDecimal", "http://www.w3.org/2001/XMLSchema", "decimal");
    }

    /**
     * tests mapping 'null' to 'java.util.Calendar'
     *
     * <p>Legacy test case: CalendarTest
     */
    @Test
    public void CalendarTest() {
        checkElementType(Mode.RUNTIME, "calendarTest", "java.util.Calendar", "http://www.w3.org/2001/XMLSchema", "dateTime");
    }

    /**
     * Same as {@link #CalendarTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void CalendarTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "calendarTest", "java.util.Calendar", "http://www.w3.org/2001/XMLSchema", "dateTime");
    }

    /**
     * tests mapping 'null' to 'java.util.Date'
     *
     * <p>Legacy test case: DateTest
     */
    @Test
    public void DateTest() {
        checkElementType(Mode.RUNTIME, "dateTest", "java.util.Date", "http://www.w3.org/2001/XMLSchema", "dateTime");
    }

    /**
     * Same as {@link #DateTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void DateTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "dateTest", "java.util.Date", "http://www.w3.org/2001/XMLSchema", "dateTime");
    }

    /**
     * tests mapping 'null' to 'javax.xml.namespace.QName'
     *
     * <p>Legacy test case: QNameTest
     */
    @Test
    public void QNameTest() {
        checkElementType(Mode.RUNTIME, "qNameTest", "javax.xml.namespace.QName", "http://www.w3.org/2001/XMLSchema", "QName");
    }

    /**
     * Same as {@link #QNameTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void QNameTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "qNameTest", "javax.xml.namespace.QName", "http://www.w3.org/2001/XMLSchema", "QName");
    }

    /**
     * tests mapping 'null' to 'java.net.URI'
     *
     * <p>Legacy test case: URITest
     */
    @Test
    public void URITest() {
        checkElementType(Mode.RUNTIME, "uriTest", "java.net.URI", "http://www.w3.org/2001/XMLSchema", "string");
    }

    /**
     * Same as {@link #URITest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void URITest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "uriTest", "java.net.URI", "http://www.w3.org/2001/XMLSchema", "string");
    }

    /**
     * tests mapping 'null' to 'javax.xml.datatype.XMLGregorianCalendar'
     *
     * <p>Legacy test case: XMLGregorianCalendarTest
     */
    @Test
    public void XMLGregorianCalendarTest() {
        checkElementType(Mode.RUNTIME, "xmlGregorianCalendarTest", "javax.xml.datatype.XMLGregorianCalendar", "http://www.w3.org/2001/XMLSchema", "anySimpleType");
    }

    /**
     * Same as {@link #XMLGregorianCalendarTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void XMLGregorianCalendarTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "xmlGregorianCalendarTest", "javax.xml.datatype.XMLGregorianCalendar", "http://www.w3.org/2001/XMLSchema", "anySimpleType");
    }

    /**
     * tests mapping 'null' to 'javax.xml.datatype.Duration'
     *
     * <p>Legacy test case: DurationTest
     */
    @Test
    public void DurationTest() {
        checkElementType(Mode.RUNTIME, "durationTest", "javax.xml.datatype.Duration", "http://www.w3.org/2001/XMLSchema", "duration");
    }

    /**
     * Same as {@link #DurationTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void DurationTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "durationTest", "javax.xml.datatype.Duration", "http://www.w3.org/2001/XMLSchema", "duration");
    }

    /**
     * tests mapping 'null' to 'java.lang.Object'
     *
     * <p>Legacy test case: ObjectTest
     */
    @Test
    public void ObjectTest() {
        checkElementType(Mode.RUNTIME, "objectTest", "java.lang.Object", "http://www.w3.org/2001/XMLSchema", "anyType");
    }

    /**
     * Same as {@link #ObjectTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void ObjectTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "objectTest", "java.lang.Object", "http://www.w3.org/2001/XMLSchema", "anyType");
    }

    /**
     * tests mapping 'null' to 'java.awt.Image'
     *
     * <p>Legacy test case: ImageTest
     */
    @Test
    public void ImageTest() {
        checkElementType(Mode.RUNTIME, "imageTest", "java.awt.Image", "http://www.w3.org/2001/XMLSchema", "base64Binary");
    }

    /**
     * Same as {@link #ImageTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void ImageTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "imageTest", "java.awt.Image", "http://www.w3.org/2001/XMLSchema", "base64Binary");
    }

    /**
     * tests mapping 'null' to 'jakarta.activation.DataHandler'
     *
     * <p>Legacy test case: DataHandlerTest
     */
    @Test
    public void DataHandlerTest() {
        checkElementType(Mode.RUNTIME, "dataHandlerTest", "jakarta.activation.DataHandler", "http://www.w3.org/2001/XMLSchema", "base64Binary");
    }

    /**
     * Same as {@link #DataHandlerTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void DataHandlerTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "dataHandlerTest", "jakarta.activation.DataHandler", "http://www.w3.org/2001/XMLSchema", "base64Binary");
    }

    /**
     * tests mapping 'null' to 'javax.xml.transform.Source'
     *
     * <p>Legacy test case: SourceTest
     */
    @Test
    public void SourceTest() {
        checkElementType(Mode.RUNTIME, "sourceTest", "javax.xml.transform.Source", "http://www.w3.org/2001/XMLSchema", "base64Binary");
    }

    /**
     * Same as {@link #SourceTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void SourceTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "sourceTest", "javax.xml.transform.Source", "http://www.w3.org/2001/XMLSchema", "base64Binary");
    }

    /**
     * tests mapping 'null' to 'java.util.UUID'
     *
     * <p>Legacy test case: UUIDTest
     */
    @Test
    public void UUIDTest() {
        checkElementType(Mode.RUNTIME, "uuidTest", "java.util.UUID", "http://www.w3.org/2001/XMLSchema", "string");
    }

    /**
     * Same as {@link #UUIDTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void UUIDTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "uuidTest", "java.util.UUID", "http://www.w3.org/2001/XMLSchema", "string");
    }

    /**
     * tests mapping 'null' to 'byte[]'
     *
     * <p>Legacy test case: ByteArrayTest
     */
    @Test
    public void ByteArrayTest() {
        checkElementType(Mode.RUNTIME, "byteArrayTest", "byte[]", "http://www.w3.org/2001/XMLSchema", "base64Binary");
    }

    /**
     * Same as {@link #ByteArrayTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void ByteArrayTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "byteArrayTest", "byte[]", "http://www.w3.org/2001/XMLSchema", "base64Binary");
    }

    /**
     * tests mapping '&amp;lt;T&amp;gt;'' to 'T'
     *
     * <p>Legacy test case: GenericTTest
     */
    @Test
    public void GenericTTest() {
        checkElementType(Mode.RUNTIME, "genericTTest", "T", "http://www.w3.org/2001/XMLSchema", "anyType");
    }

    /**
     * Same as {@link #GenericTTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void GenericTTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "genericTTest", "T", "http://www.w3.org/2001/XMLSchema", "anyType");
    }

    /**
     * tests mapping '&amp;lt;T extends javax.xml.namespace.QName&amp;gt;'' to 'T'
     *
     * <p>Legacy test case: GenericTExtendsTest
     */
    @Test
    public void GenericTExtendsTest() {
        checkElementType(Mode.RUNTIME, "genericTExtendsTest", "T", "http://www.w3.org/2001/XMLSchema", "QName");
    }

    /**
     * Same as {@link #GenericTExtendsTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void GenericTExtendsTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "genericTExtendsTest", "T", "http://www.w3.org/2001/XMLSchema", "QName");
    }

    /**
     * tests mapping 'null' to 'java.util.List&amp;lt;? extends javax.xml.namespace.QName&amp;gt;''
     *
     * <p>Legacy test case: ListGenericExtendsTest
     */
    @Test
    public void ListGenericExtendsTest() {
        checkElementType(Mode.RUNTIME, "listGenericExtendsTest", "java.util.List<? extends javax.xml.namespace.QName>", "http://www.w3.org/2001/XMLSchema", "QName");
    }

    /**
     * Same as {@link #ListGenericExtendsTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void ListGenericExtendsTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "listGenericExtendsTest", "java.util.List<? extends javax.xml.namespace.QName>", "http://www.w3.org/2001/XMLSchema", "QName");
    }

    /**
     * tests mapping 'null' to 'java.util.List&amp;lt;? super javax.xml.namespace.QName&amp;gt;''
     *
     * <p>Legacy test case: ListGenericSuperTest
     */
    @Test
    public void ListGenericSuperTest() {
        checkElementType(Mode.RUNTIME, "listGenericSuperTest", "java.util.List<? super javax.xml.namespace.QName>", "http://www.w3.org/2001/XMLSchema", "anyType");
    }

    /**
     * Same as {@link #ListGenericSuperTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void ListGenericSuperTest_schemagen() {
        checkElementType(Mode.SCHEMAGEN, "listGenericSuperTest", "java.util.List<? super javax.xml.namespace.QName>", "http://www.w3.org/2001/XMLSchema", "anyType");
    }

    /**
     * tests mapping of 'java.util.Collection' container
     *
     * <p>Legacy test case: java$util$CollectionTest
     */
    @Test
    public void java$util$CollectionTest() {
        checkContainer(Mode.RUNTIME, "java.util.CollectionTest", "ContainersTest", "f0");
    }

    /**
     * Same as {@link #java$util$CollectionTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$CollectionTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.CollectionTest", "ContainersTest", "f0");
    }

    /**
     * tests mapping of 'java.beans.beancontext.BeanContext' container
     *
     * <p>Legacy test case: java$beans$beancontext$BeanContextTest
     */
    @Test
    public void java$beans$beancontext$BeanContextTest() {
        checkContainer(Mode.RUNTIME, "java.beans.beancontext.BeanContextTest", "ContainersTest", "f1");
    }

    /**
     * Same as {@link #java$beans$beancontext$BeanContextTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$beans$beancontext$BeanContextTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.beans.beancontext.BeanContextTest", "ContainersTest", "f1");
    }

    /**
     * tests mapping of 'java.beans.beancontext.BeanContextServices' container
     *
     * <p>Legacy test case: java$beans$beancontext$BeanContextServicesTest
     */
    @Test
    public void java$beans$beancontext$BeanContextServicesTest() {
        checkContainer(Mode.RUNTIME, "java.beans.beancontext.BeanContextServicesTest", "ContainersTest", "f2");
    }

    /**
     * Same as {@link #java$beans$beancontext$BeanContextServicesTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$beans$beancontext$BeanContextServicesTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.beans.beancontext.BeanContextServicesTest", "ContainersTest", "f2");
    }

    /**
     * tests mapping of 'java.util.concurrent.BlockingQueue' container
     *
     * <p>Legacy test case: java$util$concurrent$BlockingQueueTest
     */
    @Test
    public void java$util$concurrent$BlockingQueueTest() {
        checkContainer(Mode.RUNTIME, "java.util.concurrent.BlockingQueueTest", "ContainersTest", "f3");
    }

    /**
     * Same as {@link #java$util$concurrent$BlockingQueueTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$BlockingQueueTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.concurrent.BlockingQueueTest", "ContainersTest", "f3");
    }

    /**
     * tests mapping of 'java.util.List' container
     *
     * <p>Legacy test case: java$util$ListTest
     */
    @Test
    public void java$util$ListTest() {
        checkContainer(Mode.RUNTIME, "java.util.ListTest", "ContainersTest", "f4");
    }

    /**
     * Same as {@link #java$util$ListTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$ListTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.ListTest", "ContainersTest", "f4");
    }

    /**
     * tests mapping of 'java.util.Queue' container
     *
     * <p>Legacy test case: java$util$QueueTest
     */
    @Test
    public void java$util$QueueTest() {
        checkContainer(Mode.RUNTIME, "java.util.QueueTest", "ContainersTest", "f5");
    }

    /**
     * Same as {@link #java$util$QueueTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$QueueTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.QueueTest", "ContainersTest", "f5");
    }

    /**
     * tests mapping of 'java.util.Set' container
     *
     * <p>Legacy test case: java$util$SetTest
     */
    @Test
    public void java$util$SetTest() {
        checkContainer(Mode.RUNTIME, "java.util.SetTest", "ContainersTest", "f6");
    }

    /**
     * Same as {@link #java$util$SetTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$SetTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.SetTest", "ContainersTest", "f6");
    }

    /**
     * tests mapping of 'java.util.SortedSet' container
     *
     * <p>Legacy test case: java$util$SortedSetTest
     */
    @Test
    public void java$util$SortedSetTest() {
        checkContainer(Mode.RUNTIME, "java.util.SortedSetTest", "ContainersTest", "f7");
    }

    /**
     * Same as {@link #java$util$SortedSetTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$SortedSetTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.SortedSetTest", "ContainersTest", "f7");
    }

    /**
     * tests mapping of 'java.util.AbstractCollection' container
     *
     * <p>Legacy test case: java$util$AbstractCollectionTest
     */
    @Test
    public void java$util$AbstractCollectionTest() {
        checkContainer(Mode.RUNTIME, "java.util.AbstractCollectionTest", "ContainersTest", "f8");
    }

    /**
     * Same as {@link #java$util$AbstractCollectionTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$AbstractCollectionTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.AbstractCollectionTest", "ContainersTest", "f8");
    }

    /**
     * tests mapping of 'java.util.AbstractList' container
     *
     * <p>Legacy test case: java$util$AbstractListTest
     */
    @Test
    public void java$util$AbstractListTest() {
        checkContainer(Mode.RUNTIME, "java.util.AbstractListTest", "ContainersTest", "f9");
    }

    /**
     * Same as {@link #java$util$AbstractListTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$AbstractListTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.AbstractListTest", "ContainersTest", "f9");
    }

    /**
     * tests mapping of 'java.util.AbstractQueue' container
     *
     * <p>Legacy test case: java$util$AbstractQueueTest
     */
    @Test
    public void java$util$AbstractQueueTest() {
        checkContainer(Mode.RUNTIME, "java.util.AbstractQueueTest", "ContainersTest", "f10");
    }

    /**
     * Same as {@link #java$util$AbstractQueueTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$AbstractQueueTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.AbstractQueueTest", "ContainersTest", "f10");
    }

    /**
     * tests mapping of 'java.util.AbstractSequentialList' container
     *
     * <p>Legacy test case: java$util$AbstractSequentialListTest
     */
    @Test
    public void java$util$AbstractSequentialListTest() {
        checkContainer(Mode.RUNTIME, "java.util.AbstractSequentialListTest", "ContainersTest", "f11");
    }

    /**
     * Same as {@link #java$util$AbstractSequentialListTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$AbstractSequentialListTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.AbstractSequentialListTest", "ContainersTest", "f11");
    }

    /**
     * tests mapping of 'java.util.AbstractSet' container
     *
     * <p>Legacy test case: java$util$AbstractSetTest
     */
    @Test
    public void java$util$AbstractSetTest() {
        checkContainer(Mode.RUNTIME, "java.util.AbstractSetTest", "ContainersTest", "f12");
    }

    /**
     * Same as {@link #java$util$AbstractSetTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$AbstractSetTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.AbstractSetTest", "ContainersTest", "f12");
    }

    /**
     * tests mapping of 'java.util.concurrent.ArrayBlockingQueue' container
     *
     * <p>Legacy test case: java$util$concurrent$ArrayBlockingQueueTest
     */
    @Test
    public void java$util$concurrent$ArrayBlockingQueueTest() {
        checkContainer(Mode.RUNTIME, "java.util.concurrent.ArrayBlockingQueueTest", "ContainersTest", "f13");
    }

    /**
     * Same as {@link #java$util$concurrent$ArrayBlockingQueueTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$ArrayBlockingQueueTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.concurrent.ArrayBlockingQueueTest", "ContainersTest", "f13");
    }

    /**
     * tests mapping of 'java.util.ArrayList' container
     *
     * <p>Legacy test case: java$util$ArrayListTest
     */
    @Test
    public void java$util$ArrayListTest() {
        checkContainer(Mode.RUNTIME, "java.util.ArrayListTest", "ContainersTest", "f14");
    }

    /**
     * Same as {@link #java$util$ArrayListTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$ArrayListTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.ArrayListTest", "ContainersTest", "f14");
    }

    /**
     * tests mapping of 'javax.management.AttributeList' container
     *
     * <p>Legacy test case: javax$management$AttributeListTest
     */
    @Test
    public void javax$management$AttributeListTest() {
        checkContainer(Mode.RUNTIME, "javax.management.AttributeListTest", "ContainersTest", "f15");
    }

    /**
     * Same as {@link #javax$management$AttributeListTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void javax$management$AttributeListTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "javax.management.AttributeListTest", "ContainersTest", "f15");
    }

    /**
     * tests mapping of 'java.beans.beancontext.BeanContextServicesSupport' container
     *
     * <p>Legacy test case: java$beans$beancontext$BeanContextServicesSupportTest
     */
    @Test
    public void java$beans$beancontext$BeanContextServicesSupportTest() {
        checkContainer(Mode.RUNTIME, "java.beans.beancontext.BeanContextServicesSupportTest", "ContainersTest", "f16");
    }

    /**
     * Same as {@link #java$beans$beancontext$BeanContextServicesSupportTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$beans$beancontext$BeanContextServicesSupportTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.beans.beancontext.BeanContextServicesSupportTest", "ContainersTest", "f16");
    }

    /**
     * tests mapping of 'java.beans.beancontext.BeanContextSupport' container
     *
     * <p>Legacy test case: java$beans$beancontext$BeanContextSupportTest
     */
    @Test
    public void java$beans$beancontext$BeanContextSupportTest() {
        checkContainer(Mode.RUNTIME, "java.beans.beancontext.BeanContextSupportTest", "ContainersTest", "f17");
    }

    /**
     * Same as {@link #java$beans$beancontext$BeanContextSupportTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$beans$beancontext$BeanContextSupportTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.beans.beancontext.BeanContextSupportTest", "ContainersTest", "f17");
    }

    /**
     * tests mapping of 'java.util.concurrent.ConcurrentLinkedQueue' container
     *
     * <p>Legacy test case: java$util$concurrent$ConcurrentLinkedQueueTest
     */
    @Test
    public void java$util$concurrent$ConcurrentLinkedQueueTest() {
        checkContainer(Mode.RUNTIME, "java.util.concurrent.ConcurrentLinkedQueueTest", "ContainersTest", "f18");
    }

    /**
     * Same as {@link #java$util$concurrent$ConcurrentLinkedQueueTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$ConcurrentLinkedQueueTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.concurrent.ConcurrentLinkedQueueTest", "ContainersTest", "f18");
    }

    /**
     * tests mapping of 'java.util.concurrent.CopyOnWriteArrayList' container
     *
     * <p>Legacy test case: java$util$concurrent$CopyOnWriteArrayListTest
     */
    @Test
    public void java$util$concurrent$CopyOnWriteArrayListTest() {
        checkContainer(Mode.RUNTIME, "java.util.concurrent.CopyOnWriteArrayListTest", "ContainersTest", "f19");
    }

    /**
     * Same as {@link #java$util$concurrent$CopyOnWriteArrayListTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$CopyOnWriteArrayListTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.concurrent.CopyOnWriteArrayListTest", "ContainersTest", "f19");
    }

    /**
     * tests mapping of 'java.util.concurrent.CopyOnWriteArraySet' container
     *
     * <p>Legacy test case: java$util$concurrent$CopyOnWriteArraySetTest
     */
    @Test
    public void java$util$concurrent$CopyOnWriteArraySetTest() {
        checkContainer(Mode.RUNTIME, "java.util.concurrent.CopyOnWriteArraySetTest", "ContainersTest", "f20");
    }

    /**
     * Same as {@link #java$util$concurrent$CopyOnWriteArraySetTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$CopyOnWriteArraySetTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.concurrent.CopyOnWriteArraySetTest", "ContainersTest", "f20");
    }

    /**
     * tests mapping of 'java.util.HashSet' container
     *
     * <p>Legacy test case: java$util$HashSetTest
     */
    @Test
    public void java$util$HashSetTest() {
        checkContainer(Mode.RUNTIME, "java.util.HashSetTest", "ContainersTest", "f22");
    }

    /**
     * Same as {@link #java$util$HashSetTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$HashSetTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.HashSetTest", "ContainersTest", "f22");
    }

    /**
     * tests mapping of 'java.util.concurrent.LinkedBlockingQueue' container
     *
     * <p>Legacy test case: java$util$concurrent$LinkedBlockingQueueTest
     */
    @Test
    public void java$util$concurrent$LinkedBlockingQueueTest() {
        checkContainer(Mode.RUNTIME, "java.util.concurrent.LinkedBlockingQueueTest", "ContainersTest", "f23");
    }

    /**
     * Same as {@link #java$util$concurrent$LinkedBlockingQueueTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$LinkedBlockingQueueTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.concurrent.LinkedBlockingQueueTest", "ContainersTest", "f23");
    }

    /**
     * tests mapping of 'java.util.LinkedHashSet' container
     *
     * <p>Legacy test case: java$util$LinkedHashSetTest
     */
    @Test
    public void java$util$LinkedHashSetTest() {
        checkContainer(Mode.RUNTIME, "java.util.LinkedHashSetTest", "ContainersTest", "f24");
    }

    /**
     * Same as {@link #java$util$LinkedHashSetTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$LinkedHashSetTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.LinkedHashSetTest", "ContainersTest", "f24");
    }

    /**
     * tests mapping of 'java.util.LinkedList' container
     *
     * <p>Legacy test case: java$util$LinkedListTest
     */
    @Test
    public void java$util$LinkedListTest() {
        checkContainer(Mode.RUNTIME, "java.util.LinkedListTest", "ContainersTest", "f25");
    }

    /**
     * Same as {@link #java$util$LinkedListTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$LinkedListTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.LinkedListTest", "ContainersTest", "f25");
    }

    /**
     * tests mapping of 'java.util.concurrent.PriorityBlockingQueue' container
     *
     * <p>Legacy test case: java$util$concurrent$PriorityBlockingQueueTest
     */
    @Test
    public void java$util$concurrent$PriorityBlockingQueueTest() {
        checkContainer(Mode.RUNTIME, "java.util.concurrent.PriorityBlockingQueueTest", "ContainersTest", "f26");
    }

    /**
     * Same as {@link #java$util$concurrent$PriorityBlockingQueueTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$PriorityBlockingQueueTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.concurrent.PriorityBlockingQueueTest", "ContainersTest", "f26");
    }

    /**
     * tests mapping of 'java.util.PriorityQueue' container
     *
     * <p>Legacy test case: java$util$PriorityQueueTest
     */
    @Test
    public void java$util$PriorityQueueTest() {
        checkContainer(Mode.RUNTIME, "java.util.PriorityQueueTest", "ContainersTest", "f27");
    }

    /**
     * Same as {@link #java$util$PriorityQueueTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$PriorityQueueTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.PriorityQueueTest", "ContainersTest", "f27");
    }

    /**
     * tests mapping of 'javax.management.relation.RoleList' container
     *
     * <p>Legacy test case: javax$management$relation$RoleListTest
     */
    @Test
    public void javax$management$relation$RoleListTest() {
        checkContainer(Mode.RUNTIME, "javax.management.relation.RoleListTest", "ContainersTest", "f28");
    }

    /**
     * Same as {@link #javax$management$relation$RoleListTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void javax$management$relation$RoleListTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "javax.management.relation.RoleListTest", "ContainersTest", "f28");
    }

    /**
     * tests mapping of 'javax.management.relation.RoleUnresolvedList' container
     *
     * <p>Legacy test case: javax$management$relation$RoleUnresolvedListTest
     */
    @Test
    public void javax$management$relation$RoleUnresolvedListTest() {
        checkContainer(Mode.RUNTIME, "javax.management.relation.RoleUnresolvedListTest", "ContainersTest", "f29");
    }

    /**
     * Same as {@link #javax$management$relation$RoleUnresolvedListTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void javax$management$relation$RoleUnresolvedListTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "javax.management.relation.RoleUnresolvedListTest", "ContainersTest", "f29");
    }

    /**
     * tests mapping of 'java.util.Stack' container
     *
     * <p>Legacy test case: java$util$StackTest
     */
    @Test
    public void java$util$StackTest() {
        checkContainer(Mode.RUNTIME, "java.util.StackTest", "ContainersTest", "f30");
    }

    /**
     * Same as {@link #java$util$StackTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$StackTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.StackTest", "ContainersTest", "f30");
    }

    /**
     * tests mapping of 'java.util.concurrent.SynchronousQueue' container
     *
     * <p>Legacy test case: java$util$concurrent$SynchronousQueueTest
     */
    @Test
    public void java$util$concurrent$SynchronousQueueTest() {
        checkContainer(Mode.RUNTIME, "java.util.concurrent.SynchronousQueueTest", "ContainersTest", "f31");
    }

    /**
     * Same as {@link #java$util$concurrent$SynchronousQueueTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$SynchronousQueueTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.concurrent.SynchronousQueueTest", "ContainersTest", "f31");
    }

    /**
     * tests mapping of 'java.util.TreeSet' container
     *
     * <p>Legacy test case: java$util$TreeSetTest
     */
    @Test
    public void java$util$TreeSetTest() {
        checkContainer(Mode.RUNTIME, "java.util.TreeSetTest", "ContainersTest", "f32");
    }

    /**
     * Same as {@link #java$util$TreeSetTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$TreeSetTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.TreeSetTest", "ContainersTest", "f32");
    }

    /**
     * tests mapping of 'java.util.Vector' container
     *
     * <p>Legacy test case: java$util$VectorTest
     */
    @Test
    public void java$util$VectorTest() {
        checkContainer(Mode.RUNTIME, "java.util.VectorTest", "ContainersTest", "f33");
    }

    /**
     * Same as {@link #java$util$VectorTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$VectorTest_schemagen() {
        checkContainer(Mode.SCHEMAGEN, "java.util.VectorTest", "ContainersTest", "f33");
    }

    /**
     * tests mapping of 'java.util.Map' map
     *
     * <p>Legacy test case: java$util$MapTest
     */
    @Test
    public void java$util$MapTest() {
        checkMap(Mode.RUNTIME, "java.util.MapTest", "MapTest", "f0");
    }

    /**
     * Same as {@link #java$util$MapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$MapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.MapTest", "MapTest", "f0");
    }

    /**
     * tests mapping of 'java.util.concurrent.ConcurrentMap' map
     *
     * <p>Legacy test case: java$util$concurrent$ConcurrentMapTest
     */
    @Test
    public void java$util$concurrent$ConcurrentMapTest() {
        checkMap(Mode.RUNTIME, "java.util.concurrent.ConcurrentMapTest", "ConcurrentMapTest", "f0");
    }

    /**
     * Same as {@link #java$util$concurrent$ConcurrentMapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$ConcurrentMapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.concurrent.ConcurrentMapTest", "ConcurrentMapTest", "f0");
    }

    /**
     * tests mapping of 'java.util.SortedMap' map
     *
     * <p>Legacy test case: java$util$SortedMapTest
     */
    @Test
    public void java$util$SortedMapTest() {
        checkMap(Mode.RUNTIME, "java.util.SortedMapTest", "SortedMapTest", "f0");
    }

    /**
     * Same as {@link #java$util$SortedMapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$SortedMapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.SortedMapTest", "SortedMapTest", "f0");
    }

    /**
     * tests mapping of 'java.util.AbstractMap' map
     *
     * <p>Legacy test case: java$util$AbstractMapTest
     */
    @Test
    public void java$util$AbstractMapTest() {
        checkMap(Mode.RUNTIME, "java.util.AbstractMapTest", "AbstractMapTest", "f0");
    }

    /**
     * Same as {@link #java$util$AbstractMapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$AbstractMapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.AbstractMapTest", "AbstractMapTest", "f0");
    }

    /**
     * tests mapping of 'java.util.jar.Attributes' map
     *
     * <p>Legacy test case: java$util$jar$AttributesTest
     */
    @Test
    public void java$util$jar$AttributesTest() {
        checkMap(Mode.RUNTIME, "java.util.jar.AttributesTest", "AttributesTest", "f0");
    }

    /**
     * Same as {@link #java$util$jar$AttributesTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$jar$AttributesTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.jar.AttributesTest", "AttributesTest", "f0");
    }

    /**
     * tests mapping of 'java.security.AuthProvider' map
     *
     * <p>Legacy test case: java$security$AuthProviderTest
     */
    @Test
    public void java$security$AuthProviderTest() {
        checkMap(Mode.RUNTIME, "java.security.AuthProviderTest", "AuthProviderTest", "f0");
    }

    /**
     * Same as {@link #java$security$AuthProviderTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$security$AuthProviderTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.security.AuthProviderTest", "AuthProviderTest", "f0");
    }

    /**
     * tests mapping of 'java.util.concurrent.ConcurrentHashMap' map
     *
     * <p>Legacy test case: java$util$concurrent$ConcurrentHashMapTest
     */
    @Test
    public void java$util$concurrent$ConcurrentHashMapTest() {
        checkMap(Mode.RUNTIME, "java.util.concurrent.ConcurrentHashMapTest", "ConcurrentHashMapTest", "f0");
    }

    /**
     * Same as {@link #java$util$concurrent$ConcurrentHashMapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$concurrent$ConcurrentHashMapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.concurrent.ConcurrentHashMapTest", "ConcurrentHashMapTest", "f0");
    }

    /**
     * tests mapping of 'java.util.HashMap' map
     *
     * <p>Legacy test case: java$util$HashMapTest
     */
    @Test
    public void java$util$HashMapTest() {
        checkMap(Mode.RUNTIME, "java.util.HashMapTest", "HashMapTest", "f0");
    }

    /**
     * Same as {@link #java$util$HashMapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$HashMapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.HashMapTest", "HashMapTest", "f0");
    }

    /**
     * tests mapping of 'java.util.Hashtable' map
     *
     * <p>Legacy test case: java$util$HashtableTest
     */
    @Test
    public void java$util$HashtableTest() {
        checkMap(Mode.RUNTIME, "java.util.HashtableTest", "HashtableTest", "f0");
    }

    /**
     * Same as {@link #java$util$HashtableTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$HashtableTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.HashtableTest", "HashtableTest", "f0");
    }

    /**
     * tests mapping of 'java.util.IdentityHashMap' map
     *
     * <p>Legacy test case: java$util$IdentityHashMapTest
     */
    @Test
    public void java$util$IdentityHashMapTest() {
        checkMap(Mode.RUNTIME, "java.util.IdentityHashMapTest", "IdentityHashMapTest", "f0");
    }

    /**
     * Same as {@link #java$util$IdentityHashMapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$IdentityHashMapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.IdentityHashMapTest", "IdentityHashMapTest", "f0");
    }

    /**
     * tests mapping of 'java.util.LinkedHashMap' map
     *
     * <p>Legacy test case: java$util$LinkedHashMapTest
     */
    @Test
    public void java$util$LinkedHashMapTest() {
        checkMap(Mode.RUNTIME, "java.util.LinkedHashMapTest", "LinkedHashMapTest", "f0");
    }

    /**
     * Same as {@link #java$util$LinkedHashMapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$LinkedHashMapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.LinkedHashMapTest", "LinkedHashMapTest", "f0");
    }

    /**
     * tests mapping of 'java.util.Properties' map
     *
     * <p>Legacy test case: java$util$PropertiesTest
     */
    @Test
    public void java$util$PropertiesTest() {
        checkMap(Mode.RUNTIME, "java.util.PropertiesTest", "PropertiesTest", "f0");
    }

    /**
     * Same as {@link #java$util$PropertiesTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$PropertiesTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.PropertiesTest", "PropertiesTest", "f0");
    }

    /**
     * tests mapping of 'java.security.Provider' map
     *
     * <p>Legacy test case: java$security$ProviderTest
     */
    @Test
    public void java$security$ProviderTest() {
        checkMap(Mode.RUNTIME, "java.security.ProviderTest", "ProviderTest", "f0");
    }

    /**
     * Same as {@link #java$security$ProviderTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$security$ProviderTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.security.ProviderTest", "ProviderTest", "f0");
    }

    /**
     * tests mapping of 'java.awt.RenderingHints' map
     *
     * <p>Legacy test case: java$awt$RenderingHintsTest
     */
    @Test
    public void java$awt$RenderingHintsTest() {
        checkMap(Mode.RUNTIME, "java.awt.RenderingHintsTest", "RenderingHintsTest", "f0");
    }

    /**
     * Same as {@link #java$awt$RenderingHintsTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$awt$RenderingHintsTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.awt.RenderingHintsTest", "RenderingHintsTest", "f0");
    }

    /**
     * tests mapping of 'javax.management.openmbean.TabularDataSupport' map
     *
     * <p>Legacy test case: javax$management$openmbean$TabularDataSupportTest
     */
    @Test
    public void javax$management$openmbean$TabularDataSupportTest() {
        checkMap(Mode.RUNTIME, "javax.management.openmbean.TabularDataSupportTest", "TabularDataSupportTest", "f0");
    }

    /**
     * Same as {@link #javax$management$openmbean$TabularDataSupportTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void javax$management$openmbean$TabularDataSupportTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "javax.management.openmbean.TabularDataSupportTest", "TabularDataSupportTest", "f0");
    }

    /**
     * tests mapping of 'java.util.TreeMap' map
     *
     * <p>Legacy test case: java$util$TreeMapTest
     */
    @Test
    public void java$util$TreeMapTest() {
        checkMap(Mode.RUNTIME, "java.util.TreeMapTest", "TreeMapTest", "f0");
    }

    /**
     * Same as {@link #java$util$TreeMapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$TreeMapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.TreeMapTest", "TreeMapTest", "f0");
    }

    /**
     * tests mapping of 'javax.swing.UIDefaults' map
     *
     * <p>Legacy test case: javax$swing$UIDefaultsTest
     */
    @Test
    public void javax$swing$UIDefaultsTest() {
        checkMap(Mode.RUNTIME, "javax.swing.UIDefaultsTest", "UIDefaultsTest", "f0");
    }

    /**
     * Same as {@link #javax$swing$UIDefaultsTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void javax$swing$UIDefaultsTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "javax.swing.UIDefaultsTest", "UIDefaultsTest", "f0");
    }

    /**
     * tests mapping of 'java.util.WeakHashMap' map
     *
     * <p>Legacy test case: java$util$WeakHashMapTest
     */
    @Test
    public void java$util$WeakHashMapTest() {
        checkMap(Mode.RUNTIME, "java.util.WeakHashMapTest", "WeakHashMapTest", "f0");
    }

    /**
     * Same as {@link #java$util$WeakHashMapTest}, with the schema generator tool of the implementation.
     */
    @Test
    @Tag("optional-schemagen")
    public void java$util$WeakHashMapTest_schemagen() {
        checkMap(Mode.SCHEMAGEN, "java.util.WeakHashMapTest", "WeakHashMapTest", "f0");
    }
}
