/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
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

package ee.jakarta.tck.xml.bind.generator;

import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * Generates the java2schema tests of the default mapping: a binding class for each mapped type, and the test
 * class {@code DefaultMappingTest}, which checks the schema of each binding class. Used by the build of the
 * java2schema test suite; not a part of the TCK.
 *
 * <p>The binding classes are in the default package. They have public fields {@code f0}, {@code f1}, …: one
 * field for each standard Java type, and a field for each collection type in {@code ContainersTest}. A
 * collection or map type with type parameters gets the bounds of its type variables as type arguments; a type
 * whose bound isn't a class ({@code EnumSet}, {@code EnumMap}) is left out, and its field number stays unused.
 *
 * <p>Arguments: {@code --dest=<folder>} (default {@code target/default-mappings}), {@code --package=<package
 * of the test class>} (default {@value #DEFAULT_PACKAGE}).
 */
public final class DefaultMappingGenerator {

    static final String DEFAULT_PACKAGE = "ee.jakarta.tck.xml.bind.java2schema.DefaultMapping";
    static final String TEST_CLASS = "DefaultMappingTest";

    private static final String XS = "http://www.w3.org/2001/XMLSchema";

    private static final String HEADER = """
            /*
             * Copyright (c) 2026 Contributors to the Eclipse Foundation.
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

            """;

    /** Standard Java types and the schema types they map to (XML Schema namespace). */
    private static final String[][] TYPES = {
        {"java.lang.Boolean", "boolean"},
        {"java.lang.Byte", "byte"},
        {"java.lang.Short", "short"},
        {"java.lang.Integer", "int"},
        {"java.lang.Long", "long"},
        {"java.lang.Float", "float"},
        {"java.lang.Double", "double"},
        {"java.lang.String", "string"},
        {"java.math.BigInteger", "integer"},
        {"java.math.BigDecimal", "decimal"},
        {"java.util.Calendar", "dateTime"},
        {"java.util.Date", "dateTime"},
        {"javax.xml.namespace.QName", "QName"},
        {"java.net.URI", "string"},
        {"javax.xml.datatype.XMLGregorianCalendar", "anySimpleType"},
        {"javax.xml.datatype.Duration", "duration"},
        {"java.lang.Object", "anyType"},
        {"java.awt.Image", "base64Binary"},
        {"jakarta.activation.DataHandler", "base64Binary"},
        {"javax.xml.transform.Source", "base64Binary"},
        {"java.util.UUID", "string"},
    };

    /** Collection types: the fields of {@code ContainersTest}. */
    @SuppressWarnings({"rawtypes"})
    private static final List<Class<? extends Collection>> COLLECTIONS = List.of(
            java.util.Collection.class,
            // interfaces
            java.beans.beancontext.BeanContext.class,
            java.beans.beancontext.BeanContextServices.class,
            java.util.concurrent.BlockingDeque.class,
            java.util.concurrent.BlockingQueue.class,
            java.util.Deque.class,
            java.util.List.class,
            java.util.NavigableSet.class,
            java.util.Queue.class,
            java.util.Set.class,
            java.util.SortedSet.class,
            // classes
            java.util.AbstractCollection.class,
            java.util.AbstractList.class,
            java.util.AbstractQueue.class,
            java.util.AbstractSequentialList.class,
            java.util.AbstractSet.class,
            java.util.concurrent.ArrayBlockingQueue.class,
            java.util.ArrayDeque.class,
            java.util.ArrayList.class,
            javax.management.AttributeList.class,
            java.beans.beancontext.BeanContextServicesSupport.class,
            java.beans.beancontext.BeanContextSupport.class,
            java.util.concurrent.ConcurrentLinkedQueue.class,
            java.util.concurrent.ConcurrentSkipListSet.class,
            java.util.concurrent.CopyOnWriteArrayList.class,
            java.util.concurrent.CopyOnWriteArraySet.class,
            // java.util.concurrent.DelayQueue.class, // its element type Delayed is an interface
            java.util.EnumSet.class,
            java.util.HashSet.class,
            // javax.print.attribute.standard.JobStateReasons.class, // the schema generator can't map JobStateReason
            java.util.concurrent.LinkedBlockingDeque.class,
            java.util.concurrent.LinkedBlockingQueue.class,
            java.util.LinkedHashSet.class,
            java.util.LinkedList.class,
            java.util.concurrent.PriorityBlockingQueue.class,
            java.util.PriorityQueue.class,
            javax.management.relation.RoleList.class,
            javax.management.relation.RoleUnresolvedList.class,
            java.util.Stack.class,
            java.util.concurrent.SynchronousQueue.class,
            java.util.TreeSet.class,
            java.util.Vector.class);

    /** Map types: a binding class each. */
    @SuppressWarnings({"rawtypes"})
    private static final List<Class<? extends Map>> MAPS = List.of(
            java.util.Map.class,
            // interfaces
//            javax.script.Bindings.class, // String keys: the map check uses int and double keys
            java.util.concurrent.ConcurrentMap.class,
            java.util.concurrent.ConcurrentNavigableMap.class,
//            jakarta.xml.ws.handler.LogicalMessageContext.class, // not in the JDK
//            jakarta.xml.ws.handler.MessageContext.class, // not in the JDK
            java.util.NavigableMap.class,
//            jakarta.xml.ws.handler.soap.SOAPMessageContext.class, // not in the JDK
            java.util.SortedMap.class,
            // classes
            java.util.AbstractMap.class,
            java.util.jar.Attributes.class,
            java.security.AuthProvider.class,
            java.util.concurrent.ConcurrentHashMap.class,
            java.util.concurrent.ConcurrentSkipListMap.class,
            java.util.EnumMap.class,
            java.util.HashMap.class,
            java.util.Hashtable.class,
            java.util.IdentityHashMap.class,
            java.util.LinkedHashMap.class,
            // javax.print.attribute.standard.PrinterStateReasons.class, // PrinterStateReason keys; not mappable by the schema generator
            java.util.Properties.class,
            java.security.Provider.class,
            java.awt.RenderingHints.class,
//            javax.script.SimpleBindings.class, // String keys: the map check uses int and double keys
            javax.management.openmbean.TabularDataSupport.class,
            java.util.TreeMap.class,
            javax.swing.UIDefaults.class,
            java.util.WeakHashMap.class);

    private final Path dest;
    private final String testPackage;
    private final List<String> classNames = new ArrayList<>();
    private final List<String> sourceNames = new ArrayList<>();
    private final StringBuilder methods = new StringBuilder();

    private DefaultMappingGenerator(Path dest, String testPackage) {
        this.dest = dest;
        this.testPackage = testPackage;
    }

    public static void main(String[] args) throws IOException {
        Path dest = Path.of("target", "default-mappings");
        String testPackage = DEFAULT_PACKAGE;
        for (String arg : args) {
            if (arg.startsWith("--dest=")) {
                dest = Path.of(arg.substring("--dest=".length()));
            } else if (arg.startsWith("--package=")) {
                testPackage = arg.substring("--package=".length());
            } else {
                throw new IllegalArgumentException("Unknown argument: " + arg
                        + "; usage: DefaultMappingGenerator [--dest=<folder>] [--package=<package of the test class>]");
            }
        }
        new DefaultMappingGenerator(dest, testPackage).generate();
    }

    private void generate() throws IOException {
        Files.createDirectories(dest);
        for (String[] type : TYPES) {
            String simpleName = type[0].substring(type[0].lastIndexOf('.') + 1);
            elementType(simpleName + "Test", null, type[0], type[1]);
        }
        elementType("ByteArrayTest", null, "byte[]", "base64Binary");
        // generics
        String qName = "javax.xml.namespace.QName";
        elementType("GenericTTest", "<T>", "T", "anyType");
        elementType("GenericTExtendsTest", "<T extends " + qName + ">", "T", "QName");
        // generic fields
        elementType("ListGenericExtendsTest", null, "java.util.List<? extends " + qName + ">", "QName");
        elementType("ListGenericSuperTest", null, "java.util.List<? super " + qName + ">", "anyType");
        containers();
        maps();
        writeTestClass();
    }

    private void elementType(String testCaseID, String typeParameter, String type, String element) throws IOException {
        writeBindingClass(testCaseID, typeParameter, type);
        testMethods(testCaseID, String.format("tests mapping '%s' to '%s'", typeParameter, type),
                "checkElementType", quote(toXmlName(testCaseID)) + ", " + quote(type) + ", " + quote(XS) + ", "
                        + quote(element));
    }

    private void containers() throws IOException {
        String className = "ContainersTest";
        String[] types = new String[COLLECTIONS.size()];
        for (int i = 0; i < types.length; i++) {
            types[i] = withTypeArguments(COLLECTIONS.get(i));
        }
        writeBindingClass(className, null, types);
        for (int i = 0; i < types.length; i++) {
            if (types[i] != null) {
                String testCaseID = COLLECTIONS.get(i).getName() + "Test";
                testMethods(testCaseID, String.format("tests mapping of '%s' container", COLLECTIONS.get(i).getName()),
                        "checkContainer", quote(toXmlName(testCaseID)) + ", " + quote(className) + ", "
                                + quote(fieldName(i)));
            }
        }
    }

    private void maps() throws IOException {
        for (@SuppressWarnings({"rawtypes"})
         Class<? extends Map> map : MAPS) {
            String type = withTypeArguments(map);
            if (type == null) {
                continue;
            }
            String className = map.getSimpleName() + "Test";
            writeBindingClass(className, null, type);
            String testCaseID = map.getName() + "Test";
            testMethods(testCaseID, String.format("tests mapping of '%s' map", map.getName()),
                    "checkMap", quote(toXmlName(testCaseID)) + ", " + quote(className) + ", " + quote(fieldName(0)));
        }
    }

    /**
     * The name of the class with the bounds of its type variables as type arguments, {@code String} for a type
     * variable without a bound; null (with a message) if a bound isn't a class.
     */
    private static String withTypeArguments(Class<?> type) {
        TypeVariable<?>[] variables = type.getTypeParameters();
        if (variables.length == 0) {
            return type.getName();
        }
        List<String> arguments = new ArrayList<>();
        for (TypeVariable<?> variable : variables) {
            Type[] bounds = variable.getBounds();
            if (bounds.length == 0) {
                arguments.add(String.class.getName());
            } else if (bounds.length == 1 && bounds[0] instanceof Class<?> bound) {
                arguments.add(bound.getName());
            } else {
                System.out.println("Skipped " + type.getName() + ": the bound of " + variable + " is not a class");
                return null;
            }
        }
        return type.getName() + "<" + String.join(", ", arguments) + ">";
    }

    private void writeBindingClass(String className, String typeParameter, String... types) throws IOException {
        StringBuilder source = new StringBuilder(HEADER);
        source.append("public class ").append(className).append(typeParameter == null ? "" : typeParameter)
                .append(" {\n");
        for (int i = 0; i < types.length; i++) {
            if (types[i] != null) {
                source.append("    public ").append(types[i]).append("    ").append(fieldName(i)).append(";\n");
            }
        }
        source.append("}\n");
        write(dest.resolve(className + ".java"), source);
        classNames.add(className);
        sourceNames.add(className + ".java");
    }

    /** The test of a case, with the binding class compiled in this JVM, and with the schema generator tool. */
    private void testMethods(String testCaseID, String title, String check, String arguments) {
        String method = testCaseID.replace('.', '$');
        methods.append("\n")
                .append("    /**\n")
                .append("     * ").append(javadoc(title)).append("\n")
                .append("     *\n")
                .append("     * <p>Legacy test case: ").append(method).append("\n")
                .append("     */\n")
                .append("    @Test\n")
                .append("    public void ").append(method).append("() {\n")
                .append("        ").append(check).append("(Mode.RUNTIME, ").append(arguments).append(");\n")
                .append("    }\n")
                .append("\n")
                .append("    /**\n")
                .append("     * Same as {@link #").append(method)
                .append("}, with the schema generator tool of the implementation.\n")
                .append("     */\n")
                .append("    @Test\n")
                .append("    @Tag(\"optional-schemagen\")\n")
                .append("    public void ").append(method).append("_schemagen() {\n")
                .append("        ").append(check).append("(Mode.SCHEMAGEN, ").append(arguments).append(");\n")
                .append("    }\n");
    }

    private void writeTestClass() throws IOException {
        StringBuilder source = new StringBuilder(HEADER);
        source.append("package ").append(testPackage).append(";\n")
                .append("\n")
                .append("import org.junit.jupiter.api.Tag;\n")
                .append("import org.junit.jupiter.api.Test;\n")
                .append("\n")
                .append("import ee.jakarta.tck.xml.bind.commons.SchemaGenTestSupport;\n")
                .append("\n")
                .append("/**\n")
                .append(" * Tests to check default mapping\n")
                .append(" *\n")
                .append(" * <p>Generated by {@code ").append(DefaultMappingGenerator.class.getName())
                .append("}.\n")
                .append(" */\n")
                .append("@Tag(\"positive\")\n")
                .append("@Tag(\"runtime\")\n")
                .append("public class ").append(TEST_CLASS).append(" extends SchemaGenTestSupport {\n")
                .append("\n")
                .append("    public ").append(TEST_CLASS).append("() {\n")
                .append("        super(new String[] {\n")
                .append(list(classNames))
                .append("            }, new String[] {\n")
                .append(list(sourceNames))
                .append("            });\n")
                .append("    }\n")
                .append(methods)
                .append("}\n");
        write(dest.resolve(testPackage.replace('.', '/')).resolve(TEST_CLASS + ".java"), source);
    }

    private static String list(List<String> names) {
        StringBuilder list = new StringBuilder();
        for (int i = 0; i < names.size(); i++) {
            list.append("                ").append(quote(names.get(i))).append(i < names.size() - 1 ? ",\n" : "\n");
        }
        return list.toString();
    }

    private static void write(Path file, CharSequence content) throws IOException {
        Files.createDirectories(file.getParent());
        Files.writeString(file, content, StandardCharsets.UTF_8);
    }

    private static String fieldName(int i) {
        return "f" + i;
    }

    private static String quote(String s) {
        return "\"" + s + "\"";
    }

    /** As the JavaTest version escaped the title for its test description, and the migration for the javadoc. */
    private static String javadoc(String title) {
        return title.replace("<", "&amp;lt;").replace(">", "&amp;gt;'");
    }

    /** The XML name of a test case: the leading upper case letters in lower case, except the last of several. */
    private static String toXmlName(String javaName) {
        char[] name = javaName.toCharArray();
        int i;
        for (i = 0; i < name.length && Character.isUpperCase(name[i]); i++) {
            name[i] = Character.toLowerCase(name[i]);
        }
        if (i < name.length && i > 1) {
            name[i - 1] = Character.toUpperCase(name[i - 1]);
        }
        return new String(name);
    }
}
