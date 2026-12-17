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

package ee.jakarta.tck.xml.bind.commons;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.InvocationInterceptor;
import org.junit.jupiter.api.extension.ReflectiveInvocationContext;
import org.junit.platform.commons.support.AnnotationSupport;
import org.junit.platform.commons.support.HierarchyTraversalMode;

/**
 * Base class of the tests whose code uses the classes that the schema compiler generates.
 *
 * <p>The tests are compiled against classes generated with the reference implementation (see
 * {@code ee.jakarta.tck.xml.bind.generator.SchemaClassGenerator}), which aren't part of the TCK. When a test runs, the schema is compiled with
 * the schema compiler of the implementation, and the test method is called in a copy of the test class that is
 * linked with the result. JUnit itself only sees the original test class.
 *
 * <p>Only {@code @Test} methods without parameters are supported, and no methods that JUnit calls before or
 * after the tests, such as {@code @BeforeEach}: they would run in the original class and have no effect on the
 * test. {@code SchemaClassGenerator} checks that when the TCK is built; inherited methods are checked when the
 * test class runs. The test class needs a constructor without parameters that calls {@code super}
 * with the package and the schema as plain strings; {@code SchemaClassGenerator} reads them from the source.
 */
@ExtendWith(GeneratedCodeTestSupport.Interceptor.class)
public abstract class GeneratedCodeTestSupport extends XjcTestSupport {

    /** Why methods that JUnit calls before or after the tests aren't supported. Also used by {@code SchemaClassGenerator}. */
    public static final String NO_EFFECT = "The test runs in a copy of its class, and JUnit only knows the original,"
            + " so the method would have no effect on the test. Call it from the test method instead.";

    /**
     * @param packageName package of the generated classes
     * @param schema name of the schema, next to the test class
     * @param validationSchemas schemas for the validation of documents and content trees
     */
    protected GeneratedCodeTestSupport(String packageName, String schema, String... validationSchemas) {
        super(packageName, schema, validationSchemas);
    }

    /** Calls the test method in the copy of the test class. */
    static final class Interceptor implements BeforeAllCallback, InvocationInterceptor {

        /** Also finds inherited methods, which {@code SchemaClassGenerator} doesn't see. */
        @Override
        public void beforeAll(ExtensionContext extension) {
            for (var annotation : List.of(BeforeAll.class, BeforeEach.class, AfterEach.class, AfterAll.class)) {
                for (Method m : AnnotationSupport.findAnnotatedMethods(extension.getRequiredTestClass(), annotation,
                        HierarchyTraversalMode.TOP_DOWN)) {
                    if (m.getDeclaringClass().isAssignableFrom(GeneratedCodeTestSupport.class)) {
                        continue;       // of the support code, which cleans up in the original class
                    }
                    throw new IllegalStateException(extension.getRequiredTestClass().getName() + ": @"
                            + annotation.getSimpleName() + " method " + m.getDeclaringClass().getName() + "."
                            + m.getName() + " isn't supported. " + NO_EFFECT);
                }
            }
        }

        @Override
        public void interceptTestMethod(Invocation<Void> invocation, ReflectiveInvocationContext<Method> context,
                ExtensionContext extension) throws Throwable {
            invocation.skip();
            GeneratedCodeTestSupport original = (GeneratedCodeTestSupport) context.getTarget().orElseThrow();
            GeneratedClassLoader loader = original.generatedClassLoader();
            Class<?> copy = loader.loadTestClass(original.getClass().getName());
            if (copy.getClassLoader() != loader) {
                throw new IllegalStateException("The test doesn't use the generated classes: " + copy);
            }
            Thread thread = Thread.currentThread();
            ClassLoader saved = thread.getContextClassLoader();
            thread.setContextClassLoader(loader);
            try {
                Constructor<?> constructor = copy.getDeclaredConstructor();
                constructor.setAccessible(true);
                Method method = copy.getDeclaredMethod(context.getExecutable().getName());
                method.setAccessible(true);
                method.invoke(constructor.newInstance());
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } finally {
                thread.setContextClassLoader(saved);
            }
        }
    }
}
