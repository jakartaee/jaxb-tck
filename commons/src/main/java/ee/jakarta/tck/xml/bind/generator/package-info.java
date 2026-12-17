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

/**
 * Generators that run while the TCK is built, from the builds of the test suites. The tests don't use them,
 * and they don't run when the TCK is run.
 * <ul>
 * <li>{@link ee.jakarta.tck.xml.bind.generator.DefaultMappingGenerator} writes the default mapping tests of
 *     java2schema and the classes they bind.
 * <li>{@link ee.jakarta.tck.xml.bind.generator.SchemaClassGenerator} generates the classes that the schema2java
 *     tests with code are compiled against, with the schema compiler of the reference implementation.
 * <li>{@link ee.jakarta.tck.xml.bind.generator.SignatureGenerator} writes the signature files of the schema tests
 *     of schema2java, schema_bind and xmlschema, and checks their checksums.
 * </ul>
 *
 * <p>The package is in the commons jar because the builds of the suites run the generators from it. The
 * support code for the tests doesn't depend on this package, so it could be moved to a module or jar of its
 * own that is used only by the build and isn't part of the TCK.
 */
package ee.jakarta.tck.xml.bind.generator;
