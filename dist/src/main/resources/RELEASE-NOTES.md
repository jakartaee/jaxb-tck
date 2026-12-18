<!--

    Copyright (c) 2026 Contributors to the Eclipse Foundation.
    Copyright (c) 2018 Oracle and/or its affiliates. All rights reserved.

    This program and the accompanying materials are made available under the
    terms of the Eclipse Public License v. 2.0, which is available at
    https://www.eclipse.org/legal/epl-2.0.

    This Source Code may also be made available under the following Secondary
    Licenses when the conditions for such availability set forth in the
    Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
    version 2 with the GNU Classpath Exception, which is available at
    https://www.gnu.org/software/classpath/license.html.

    SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0

-->

# Release Notes

**Jakarta XML Binding Technology Compatibility Kit, Version ${tck.spec.version}**

Release ${tck.spec.version}

${revisiondate}

## Table of Contents

- [Introduction](#introduction)
  - [Release Contents](#release-contents)
  - [New Features and Improvements](#new-features-and-improvements)
  - [Deprecated](#deprecated)
- [Changes to the Tests](#changes-to-the-tests)
  - [Restored and Removed Tests](#restored-and-removed-tests)
  - [Rewritten Tests (JAXB 1.0 Test Code)](#rewritten-tests-jaxb-10-test-code)
  - [Known Differences from the JavaTest Version](#known-differences-from-the-javatest-version)
  - [Number of Tests Compared with the JavaTest Version](#number-of-tests-compared-with-the-javatest-version)
- [Known Issues](#known-issues)
  - [Known Spec Deviations](#known-spec-deviations)
  - [Known Limitations](#known-limitations)
- [Usage Notes](#usage-notes)
  - [Schema Compiler](#schema-compiler)
  - [Schema Generator](#schema-generator)
  - [How the Tests Are Run](#how-the-tests-are-run)

## Introduction

The Jakarta XML Binding Technology Compatibility Kit ${tck.spec.version} is a test suite and a set of tools that is used to certify that a Jakarta XML Binding ${tck.spec.version} implementation conforms to the [specification](${tck.spec.url}). The tests are JUnit Jupiter tests. The TCK runs them with Apache Maven and the Maven Surefire Plugin; the JavaTest harness of earlier versions is no longer used.

### Release Contents

The TCK distribution contains:

- `bin/`: the Maven project that runs the tests, with one module for each test group
- `artifacts/`: the TCK jars (tests, sources and poms), the Jakarta XML Binding API jar, and `artifact-install.sh`, which installs them into the local Maven repository
- `docs/`: the User Guide (HTML and PDF)
- `README.md`: a short introduction
- `RELEASE-NOTES.md`: these release notes
- `TCK_Excludes.md`: the exclude list
- `LICENSE.md`: the license

The tests are in five groups:

| Test group | Tests run with the Eclipse Implementation of JAXB |
|---|---:|
| `tck-tests-api` | 355 |
| `tck-tests-java2schema` | 840 |
| `tck-tests-schema2java` | 1,206 |
| `tck-tests-schema_bind` | 177 |
| `tck-tests-xmlschema` | 23,000 |
| **All** | **25,578** |

The exclude list has 2,070 entries. Excluded tests are not run and are not counted above.

The tests run on Java SE ${tck.java.version} or newer. The runner needs Apache Maven ${tck.maven.version} or newer.

### New Features and Improvements

- The tests are JUnit Jupiter tests and run with Maven instead of JavaTest. See the User Guide for how to run them.
- Maven profiles select the implementation under test: `jaxb-ri` (default) and `jaxb-gf` for the ${tck.ci.name} ${tck.ci.version} from Maven Central, `jaxb-dist` for its distribution zip, `moxy` and `moxy-dist` for EclipseLink MOXy ${moxy.version}. A profile for another implementation sets the Maven coordinates of its jars and how its schema compiler and schema generator run.
- The schema compiler and the schema generator run either as a class in the test JVM or as a command in a process of their own. See [Usage Notes](#usage-notes).
- All TCK packages are under `ee.jakarta.tck.xml.bind`.
- The signature files of the generated classes are generated when the TCK is built, with the Eclipse Implementation of JAXB.
- Run settings are Maven properties: timeout of a test (`tck.timeout`, 10 minutes by default), JVMs at the same time (`tck.forkCount`), optional test groups to leave out (`tck.excludedGroups`: `optional-schemagen`, `optional-validation`), the directory for temporary files (`tck.tmpdir`), and the attribute limit of the XML parser (`jdk.xml.elementAttributeLimit`).
- A run with the default settings takes about 7 minutes with `-Dtck.forkCount=8` and about 18 minutes with one JVM at a time, compared to about 46 minutes with the JavaTest version.
- New and restored tests, see [Restored and Removed Tests](#restored-and-removed-tests) and [Rewritten Tests](#rewritten-tests-jaxb-10-test-code).
- The comparison of `.jbx` content accepts any `java.util.List` for a list-typed root element, as section 6.2.4 of the specification allows (jakartaee/jaxb-tck#237, #238).

### Deprecated

- **The tool classes in `com.sun.jaxb_tck.lib`** moved to `ee.jakarta.tck.xml.bind.tools`: `SchemaCompilerTool`, `SchemaGenTool`, `SchemaCompiler` and `SchemaGen`. The old names still work, for `jakarta.xml.bind.tck.xjc.class` and `jakarta.xml.bind.tck.schemagen.class` and for classes that implement the old interfaces, but they are deprecated and will be removed in a later release. Use the new names.

## Changes to the Tests

### Restored and Removed Tests

- **Enabled again: `newInstance008a` (api).** `JAXBContext.JAXBContextTest#newInstance008a` was on the exclude list of the JavaTest version because of the old bug 6733227 (`ri_spec_bug`). It passes with the Eclipse Implementation of JAXB 4.0.10 and with EclipseLink MOXy 6.0.0-M1, so it is no longer excluded and is required again. It checks that `JAXBContext.newInstance(Class[], Map)` throws `IllegalArgumentException` for a `null` array or a `null` element, and accepts a `null` map.
- **Enabled again: `IDREFS_length006` and `NMTOKENS_length006` (xmlschema).** `msData.datatypes.Facets.Schemas.SchemasOther_1Test#IDREFS_length006_395` and `#NMTOKENS_length006_438` were excluded after the accepted TCK challenge [#82](https://github.com/jakartaee/jaxb-tck/issues/82) (see also [#165](https://github.com/jakartaee/jaxb-tck/issues/165)). They expected the schema compiler to reject a restriction of `IDREFS` or `NMTOKENS` with `length` 5 and `minLength` 1, which XML Schema 1.0 allows: the base type already has `minLength` 1 and no `length`. They passed only because of the Xerces bug XERCESJ-1729. They are now positive tests that compile the schema and check the signature of the generated classes. **They require a schema validator with the fix:** Xerces 2.12.2 or newer, or the Xerces built into Java SE 17.0.5 or newer (JDK-8290508; the fix is in Java SE 19 and later through JDK-8282280). On Java SE 17.0.0 to 17.0.4, or with an older Xerces on the class path, the schema compiler wrongly rejects the schema and both tests fail.
- **New tests: `NameSpace015` (java2schema).** `CustomizedMapping.classes.XmlType.namespace.NameSpace015Test` has 4 tests (2 cases, each at run time and with schemagen) that the JavaTest version never ran: its test description was in the sources, but the kit had no generated test for it. They check that a class with `@XmlType` and `@XmlRootElement(namespace=…)` gets its type in the namespace of the root element. They pass with the Eclipse Implementation of JAXB and with EclipseLink MOXy; for other implementations they are new.
- **New tests: 9 default mappings (java2schema).** The default mapping tests (`DefaultMappingTest`, formerly `DefaultMappingTestTest`) are now generated by the build. The legacy generator had 15 more types in comments; 9 of them pass with the Eclipse Implementation of JAXB and with EclipseLink MOXy and are now tested: the collections `BlockingDeque`, `Deque`, `NavigableSet`, `ArrayDeque`, `ConcurrentSkipListSet` and `LinkedBlockingDeque`, and the maps `NavigableMap`, `ConcurrentNavigableMap` and `ConcurrentSkipListMap` (18 tests). The java2schema suite has 18 more tests. The fields of `ContainersTest` are renumbered.
- **Restored test: `XmlSchemaType010` (java2schema).** The JavaTest version contained its class and documents, but no test description, so it never ran. It now runs as `XmlSchemaType010Test` (4 cases, 2 of them `optional-schemagen`; excluded, see "Known spec deviations"): `@XmlSchemaType` on a field, a property and attributes (`dateTime`, `unsignedShort`, `unsignedByte`, `QName`), checked with a valid and an invalid document. The java2schema suite has 4 more tests.
  - `tests/java2schema/src/main/bindings/ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchemaType010/XmlSchemaType010.java`
  - `tests/java2schema/src/main/resources/ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchemaType/XmlSchemaType010.p.xml`
  - `tests/java2schema/src/main/resources/ee/jakarta/tck/xml/bind/java2schema/CustomizedMapping/packages/XmlSchemaType/XmlSchemaType010.n.xml`
- **Removed: 19 files that no test used.** None of them changes a test.
  - java2schema, in `jaxb-tck/tests/java2schema/CustomizedMapping/`:
    - `enum_type/XmlType/srcBaseType.java`: an older version of `srcBaseType1`; doesn't compile
    - `enum_type/XmlType/posBaseType.xml`: its document
    - `packages/XmlAccessorType/negDefault1.xml` to `negDefault6.xml`, `posDefault1.xml`: copies of `negPublic1.xml` to `negPublic6.xml` and `posPublic1.xml`, which `srcDefaultTest` uses
    - `packages/XmlSchemaType/XmlSchemaType002/package-info.java`: would change the `XmlSchemaType002` test if it were compiled
    - `property_fields/XmlID/neg04_1.xml`, `property_fields/XmlID/neg05_1.xml`, `property_fields/XmlValue/pos06_1.xml`: documents without a test
  - schema_bind, in `jaxb-tck/tests/schema_bind/`:
    - `bind_dom/bind_dom00104m1.xml`, `bind_globalBindings/generateIsSetMethod/AD_valConstr00101m2_p.xml`, `bind_class/name/term00101m1_p.xml`, `bind_class/name/term00101m1_n.xml`: documents without a test
    - `bind_schemaBindings/map/map00101m2.sig`, `bind_schemaBindings/map/map00101m3.sig`: empty signature files of two negative tests
- **xml_schema: 9 test groups marked as deleted** (`Deleted="true"`, 13 cases). The JavaTest version never ran them, and their files don't say why they were deleted. They were migrated the same way as the other xml_schema tests and run with the Eclipse Implementation of JAXB and with EclipseLink MOXy: what passes is now a test, what fails is removed. The xmlschema suite has 5 more tests.
  - **Restored**, in `tests/xmlschema/src/main/java/ee/jakarta/tck/xml/bind/xmlschema/`:
    - `msData/annotations/AnnotationsTest`: `annotA013` and `annotA014` (annotations in `import` and `include`; the schemas generate no classes, `empty_output`; excluded, see "Known spec deviations"), `annotB019` and `annotB020` (an annotation declared twice under `import` and `include`; negative)
    - `sunData/ElemDecl/targetNS/targetNS00101m/TargetNS00101mTest` (new class): `targetns00101m`, the signature of the schema
    - Their 5 schemas moved from `xml_schema/tests/xml_schema/` to `tests/xmlschema/src/main/resources/ee/jakarta/tck/xml/bind/xmlschema/`: `msData/annotations/annotA013.xsd`, `annotA014.xsd`, `annotB019.xsd`, `annotB020.xsd`, `sunData/ElemDecl/targetNS/targetNS00101m/targetNS00101m.xsd`. `targetNS00101m.sig` is a new entry in the checksums of the signature files.
  - **Removed**, below `xml_schema/tests/xml_schema/`:
    - `msData/additional/jaxb/addB040.test.xml` (`addB040`, `addB040.v`), `msData/schema/jaxb/schA5.test.xml` (`schA5`), `msData/wildcards/jaxb/wildG031.test.xml` (`wildG031`, `wildG031.v`) and `msData/wildcards/jaxb/wildG033.test.xml` (`wildG033`, `wildG033.v`): the schema compiler fails with name collisions ("A class/interface with the same name … is already in use", "Two declarations cause a collision in the ObjectFactory class"). Each test declares the same names in two schemas with different namespaces, and the TCK compiles all schemas of a test into one package, as the JavaTest version did.
    - `targetNS00101m1_p`, the document case of `sunData/ElemDecl/targetNS/targetNS00101m/jaxb/targetns00101m.test.xml`: the root element of the document is from `targetNS00101m1a.xsd`, which the test doesn't compile, so no implementation can unmarshal it. The JavaTest version also excluded it (bug 6540982, `test_bug`).
    - The 9 `.test.xml` files, and the 13 schemas and documents that only these cases used: `msData/additional/test72049.xml`, `test72049_a.xsd`, `test72049_b.xsd`; `msData/schema/schA5_a.xsd`, `schA5_b.xsd`; `msData/wildcards/wildG031.xml`, `wildG031.xsd`, `wildG031a.xsd`, `wildG033.xml`, `wildG033.xsd`, `wildG033a.xsd`; `sunData/ElemDecl/targetNS/targetNS00101m/targetNS00101m1_p.xml`, `targetNS00101m1a.xsd`.

### Rewritten Tests (JAXB 1.0 Test Code)

The JavaTest version contained 27 schema2java groups (147 cases) whose test code used the JAXB 1.0 API: element interfaces, `ObjectFactory` methods without a value, typesafe-enum constants. The JavaTest version excluded them (bugs 6240673 and 6558757), so they never ran. Their checks don't depend on the JAXB version, so 138 cases of 26 groups were rewritten for Jakarta XML Binding: the element is a `JAXBElement`, `create<Element>(value)` creates it, and enum values go through `fromValue` and `value()`. The values and the expectations are the same as before. Like the other code tests, each class also checks every document it reads (74 `optional-validation` cases). The schema2java suite has 212 more tests (1,207 in all; `GetSet006` is excluded, so 1,206 run).

- **Rewritten**, in `tests/schema2java/src/main/java/` (26 classes, 138 cases):
  - `ee.jakarta.tck.xml.bind.schema2java.boolean_.pattern.pattern_2.pattern2CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 1 validation check; from `tests/schema2java/nisttest/boolean/pattern/pattern-2_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.boolean_.pattern.pattern_4.pattern4CTTest`: GetSet001, GetSet002, GetSet003, GetSet004 (4), and 1 validation check; from `tests/schema2java/nisttest/boolean/pattern/pattern-4_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_1.enumeration1CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006 (6) (GetSet006 excluded, see "Known spec deviations"), and 1 validation check; from `tests/schema2java/nisttest/NCName/enumeration/enumeration-1_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_2.enumeration2CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005 (5), and 3 validation checks; from `tests/schema2java/nisttest/NCName/enumeration/enumeration-2_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_3.enumeration3CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005 (5), and 3 validation checks; from `tests/schema2java/nisttest/NCName/enumeration/enumeration-3_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_4.enumeration4CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005 (5), and 3 validation checks; from `tests/schema2java/nisttest/NCName/enumeration/enumeration-4_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_5.enumeration5CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005 (5), and 3 validation checks; from `tests/schema2java/nisttest/NCName/enumeration/enumeration-5_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.length.length_1.length1CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/length/length-1_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.length.length_2.length2CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/length/length-2_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.length.length_3.length3CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/length/length-3_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.length.length_4.length4CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/length/length-4_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.length.length_5.length5CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/length/length-5_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.maxlength.maxlength_1.maxLength1CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/maxLength/maxLength-1_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.maxlength.maxlength_2.maxLength2CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/maxLength/maxLength-2_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.maxlength.maxlength_3.maxLength3CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/maxLength/maxLength-3_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.maxlength.maxlength_4.maxLength4CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/maxLength/maxLength-4_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.maxlength.maxlength_5.maxLength5CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/maxLength/maxLength-5_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.minlength.minlength_1.minLength1CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/minLength/minLength-1_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.minlength.minlength_2.minLength2CTTest`: GetSet001, GetSet002, GetSet003, GetSet004 (4), and 2 validation checks; from `tests/schema2java/nisttest/NCName/minLength/minLength-2_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.pattern.pattern_1.pattern1CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005, GetSet006, GetSet007 (7), and 4 validation checks; from `tests/schema2java/nisttest/NCName/pattern/pattern-1_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.pattern.pattern_2.pattern2CTTest`: GetSet001, GetSet002, GetSet003, GetSet004 (4), and 2 validation checks; from `tests/schema2java/nisttest/NCName/pattern/pattern-2_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.ncname.whitespace.whitespace_1.whiteSpace1CTTest`: GetSet001, GetSet002, GetSet003, GetSet004, GetSet005 (5), and 3 validation checks; from `tests/schema2java/nisttest/NCName/whiteSpace/whiteSpace-1_ctt.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00601.st_facets00601.ST_facets00601_CTTest`: Get001 (1), and 1 validation check; from `tests/schema2java/structures/SType/ST_facets/ST_facets00601/ST_facets00601_CTTests.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00603.st_facets00603.ST_facets00603_CTTest`: Get001 (1), and 1 validation check; from `tests/schema2java/structures/SType/ST_facets/ST_facets00603/ST_facets00603_CTTests.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00604.st_facets00604.ST_facets00604_CTTest`: Get001 (1), and 1 validation check; from `tests/schema2java/structures/SType/ST_facets/ST_facets00604/ST_facets00604_CTTests.test.xml`
  - `ee.jakarta.tck.xml.bind.schema2java.stype.st_facets.st_facets00608.st_facets00608.ST_facets00608_CTTest`: Get001 (1), and 1 validation check; from `tests/schema2java/structures/SType/ST_facets/ST_facets00608/ST_facets00608_CTTests.test.xml`
- **Dropped**:
  - `tests/schema2java/nisttest/string/enumeration/enumeration-4_Bind_CTTests.test.xml`: getValue001; the migrated `enumeration4_BindTest` checks the same document (`enumeration4_Bind_p`)
  - `EnumConstant001` and `EnumConstant002` of `tests/schema2java/structures/SType/ST_facets/ST_facets00601`, `00603`, `00604` and `00608` (`…_CTTests.test.xml`, 8 cases): they checked the constants of JAXB 1.0 typesafe enums; a Java `enum` has distinct constants, and the JAXB 1.0 string constants no longer exist
- **Other changes**:
  - `ST_facets00603.xsd` was deleted in 2021 together with a negative JAXB 1.0 test (eclipse-ee4j/jaxb-tck#63); it is restored from the history for `ST_facets00603_CTTest`.
  - `ST_facets00608_CTTest` gets its enum values with `S.fromValue(…)`, since the constant names of `A\u01bba` and `b\u01bbB` differ between JAXB 1.0 and Jakarta XML Binding.
  - The 27 `.sig` files of the groups had no content (JAXB 1.0 leftovers) and are removed, as for the other code tests.

### Known Differences from the JavaTest Version

None of these differences changes a test result with the Eclipse Implementation of JAXB.

- **Content comparison of `.jbx` files:** an implementation may return any `java.util.List` for a list-typed root element (section 6.2.4). The JavaTest version accepted only `ArrayList`, so 1,001 xml_schema tests failed with other implementations, for example with MOXy, which returns a `Vector` (challenge #237, fixed by #238).
- **JVMs and class loading:** tests share a JVM more than in the multiJVM mode of the JavaTest version. See "How the tests are run" below.
- **`addB32` and `schH5` (xml_schema)** now check their case: a schema that refers to a file that isn't well-formed. The JavaTest version didn't contain that file, so the schema compiler failed for another reason.
- **Nested binding classes:** in 12 java2schema tests, JavaTest dropped the names of nested classes, so the tests ran without them. JUnit passes them. The results are the same, but `Constraint003` now really checks its case: the schema generation fails as expected.
- **Number of schema2java tests:** the JavaTest summary once reported 722 passed tests and 1 that was not run, although all 723 result files said passed.
- **Unused files:** 130 `.jbx` files of the schema2java tests were migrated, but no test reads them. `mapSimpleTypeDef00101m1.sig` (schema_bind) is generated when the TCK is built, but no test uses it.
- **No wrapper scripts for the schema compiler and generator:** the JavaTest version shipped `bin/xjc.sh`, `xjc9.sh`, `schemagen.sh`, `schemagen9.sh` and their `.bat` versions. They ran a tool class (`SchemaCompilerTool`, `SchemaGenTool`, by default `com.sun.jaxb_tck.lib.SchemaCompiler` and `SchemaGen`) in a JVM of its own, and compiled the generated classes there. The JUnit version has no such scripts:
    - A tool class runs in the JVM of the test class: `-Djakarta.xml.bind.tck.xjc.class=<class>`, `-Djakarta.xml.bind.tck.schemagen.class=<class>`.
    - A command runs in a process of its own: `-Djakarta.xml.bind.tck.xjc=<command>`, `-Djakarta.xml.bind.tck.schemagen=<command>`. The TCK passes the usual options of the tools (`-p <package> -d <folder> <schemas>` and `-d <folder> <sources>`), so the implementation's own scripts can be used, for example `/bin/sh <jaxb-ri>/bin/xjc.sh` and `/bin/sh <jaxb-ri>/bin/schemagen.sh -cp <jaxb-ri>/mod/jakarta.activation-api.jar`.
    - The TCK compiles the generated classes itself, in the JVM of the test class.
    - So an implementation whose tool exists only as a class can no longer run it in a separate process for each call.
- **History in Git:** for 8 of the moved files, `git log --follow` leads to another file with the same content. 2 files that are shared with tests that were not migrated are copies and start without history.

### Number of Tests Compared with the JavaTest Version

The JavaTest version counted a test description as one test, even when it ran several cases. JUnit counts every case as a test. Excluded tests are not counted on either side.

| Test group | JavaTest version | JUnit | Why the numbers differ |
|---|---:|---:|---|
| api | 70 (348 cases) | 355 | One test per case. The 36 runs of the validation checker are 6 tests. `newInstance008a` is enabled again. |
| java2schema | 666 (818 cases) | 840 | One test per case, at run time and with schemagen (411 + 411). 4 tests of `NameSpace015` that JavaTest never ran, 18 new default mapping tests. |
| schema2java | 723 (1,138 cases) | 1,206 | One test per case; a validation check that JavaTest ran for the same document in several tests runs once (995 tests). 212 rewritten JAXB 1.0 tests, of which `GetSet006` is excluded. |
| schema_bind | 177 (323 cases) | 177 | The same 177 tests. JavaTest counted 323 cases in them, JUnit runs these as checks inside the tests. |
| xml_schema / xmlschema | 22,988 (33,126 cases) | 23,000 | 7 tests that the JavaTest build lost because their pages had an unescaped `&` or `<` (`mgEa008`, `mgEb008`, `mgHa008`, `mgHb008`, `notatG003`, 2 of `reG8`). 5 restored tests, of which `annotA013` and `annotA014` are excluded. `IDREFS_length006` and `NMTOKENS_length006` are enabled again. A document test is one test with three checks (unmarshal, marshal, compare), not three cases. |
| **All** | **24,624** | **25,578** | |

See [Restored and Removed Tests](#restored-and-removed-tests) and [Rewritten Tests](#rewritten-tests-jaxb-10-test-code) for the single tests, and [Known Spec Deviations](#known-spec-deviations) for the excluded ones.

## Known Issues

- **The API signature test fails with the distributions of the implementations.** The runner profiles `jaxb-dist` and `moxy-dist` take the Jakarta XML Binding API from the distribution of the implementation, and the current distributions contain an older version of the API: Eclipse Implementation of JAXB 4.0.10 contains API 4.0.6, EclipseLink MOXy 6.0.0-M1 contains API 4.0.5. `ee.jakarta.tck.xml.bind.api.signaturetest.SignatureTest#jakarta_xml_bind` then reports 4 missing annotations: `@Repeatable` on `XmlElement`, `XmlElementRef`, `XmlSchemaType` and `XmlJavaTypeAdapter`, which are new in API 4.1. All other tests of the suite pass. With the profiles `jaxb-ri` and `moxy`, which use API ${xml.bind-api.version}, the test passes. A run for certification needs an implementation with API ${tck.spec.version}.
- **EclipseLink MOXy 6.0.0-M1** needs Java SE 21 or newer. With the `moxy` profile, `ee.jakarta.tck.xml.bind.xmlschema.msData.datatypes.FloatTest#float039_1938_validationCheck` fails because MOXy doesn't write infinite float values as `INF` or `-INF` (a MOXy bug). With `moxy-dist`, MOXy's `jaxb-compiler.sh` fails on every schema that has an annotation (a MOXy bug), so most schema tests fail. The `moxy` profiles leave out the `optional-schemagen` tests.

### Known Spec Deviations

A check of the new and restored tests against the Jakarta XML Binding 4.0 specification found four tests that check behavior the specification doesn't require, or that a conforming implementation may reject. They are on the exclude list (`TCK_Excludes.md`, heading `R-49, test_bug`), and each has a comment with the reason:

- `ee.jakarta.tck.xml.bind.java2schema.CustomizedMapping.packages.XmlSchemaType.XmlSchemaType010Test` (restored, see above): the class uses `@XmlSchemaType` with Java types that the named schema types don't map to (`unsignedShort` on `Short`, `unsignedByte` on `Byte`, `QName` on `String`; Table 1 maps them to `int`, `short` and `QName`). Section 8.6.4.2 makes this a mapping constraint, and 8.4 requires `JAXBContext.newInstance` to reject a violation.
- `ee.jakarta.tck.xml.bind.schema2java.ncname.enumeration.enumeration_1.enumeration1CTTest#GetSet006` (rewritten, see above): expects `fromValue` to throw `IllegalArgumentException` for a value that is not an enumeration value. JAXB 1.0 required this of `fromString`; section 6.2.3 doesn't say what `fromValue` does.
- `ee.jakarta.tck.xml.bind.xmlschema.msData.annotations.AnnotationsTest#annotA013` and `#annotA014` (restored, see above): the schemas that they import and include (`_annotA013.xsd`, `_annotA014.xsd`) don't exist, so the schema compiler only warns and generates nothing; the annotation isn't tested, and the specification doesn't require that no sources are generated.

`XmlSchemaType001Test`, `XmlSchemaType008Test` and `XmlSchemaType009Test` use `@XmlSchemaType` the same way as `XmlSchemaType010` (for example `int` with `long`, `Short` with `unsignedShort`, `Vector<String>` with `QName`). They ran in the JavaTest version and stay active; whether to exclude them is open.

### Known Limitations

These limitations are the same as in the JavaTest version.

- **The `Unmarshalled…` cases of the schema2java validation tests don't check the generated API.** They unmarshal a document, change its value through `JAXBElement` and validate it, so they test the facets of the schema. The generated classes are checked by the `Created…` cases of the same test class, which use the `ObjectFactory` and the accessors: if an implementation generates other names, those cases fail. Excluding only the `Created…` cases of a class therefore also removes the check of its generated API.

## Usage Notes

### Schema Compiler

The schema compiler of the implementation under test runs in one of two ways. Set exactly one of these properties:

- `jakarta.xml.bind.tck.xjc.class`: a class that implements `ee.jakarta.tck.xml.bind.tools.SchemaCompilerTool`. It runs in the JVM of the test class:

  ```java
  int compile(String[] xsdFiles, String packageName, File outDir, PrintStream out, PrintStream err) throws Exception
  ```

  The TCK contains `ee.jakarta.tck.xml.bind.tools.SchemaCompiler`, which runs the schema compiler of the Eclipse Implementation of JAXB. The profiles `jaxb-ri`, `jaxb-gf` and `moxy` use it.

- `jakarta.xml.bind.tck.xjc`: a command that runs in a process of its own for each call, for example `/bin/sh <path>/bin/xjc.sh`. The TCK adds `-p <package> -d <directory> <schemas>`. A path with spaces must be in double quotes.

The TCK compiles the generated classes itself. `jakarta.xml.bind.tck.xjc.defaultMode=false` allows generated classes with an additional API (the default is `true`).

### Schema Generator

The schema generator of the implementation under test runs in one of two ways. Set at most one of these properties:

- `jakarta.xml.bind.tck.schemagen.class`: a class that implements `ee.jakarta.tck.xml.bind.tools.SchemaGenTool`. It runs in the JVM of the test class:

  ```java
  int generate(String[] javaFiles, File outDir, PrintStream out, PrintStream err) throws Exception
  ```

  The TCK contains `ee.jakarta.tck.xml.bind.tools.SchemaGen`, which runs the schema generator of the Eclipse Implementation of JAXB.

- `jakarta.xml.bind.tck.schemagen`: a command that runs in a process of its own for each call, for example `/bin/sh <path>/bin/schemagen.sh`. The TCK adds `-d <directory> <sources>`.

The schema generator is optional. Without one, leave out the tests tagged `optional-schemagen` with `-Dtck.excludedGroups=optional-schemagen`.

### How the Tests Are Run

The JavaTest version had two modes: multiJVM, which its user guide called the required mode, and singleJVM. The JUnit version has one mode, which lies between them.

| | JavaTest, multiJVM | JavaTest, singleJVM | JUnit |
|---|---|---|---|
| **JVM of the tests** | A new one for each test | One for all tests: the JavaTest agent | A new one for each test class. The tests of a class run in it one after the other |
| **Schema compiler, schema generator** | A new process for each call | In the same JVM as the tests | As a command: a new process for each call. As a class: in the JVM of the test class |
| **Compiling the generated classes** | In the process of the schema compiler | In the same JVM as the tests | In the JVM of the test class |
| **Loading the generated classes** | By the application class loader, together with the API and the implementation | By a new class loader for each test | By a class loader of their own for each compiled schema, a child of the one with the API and the implementation |
| **Tests at the same time** | `jck.concurrency.concurrency` | | `tck.forkCount`: JVMs at the same time, 1 by default |

In all modes, tests of the same schema can use the result of one run of the schema compiler. In the JUnit version, they do so only within a test class.

What this means for an implementation under test:

- **Static state is shared within a test class.** Caches, system properties and other static state of the implementation or of the JDK stay from one test to the next. In multiJVM mode every test started without them.
- **A crash affects more tests.** If a test ends the JVM, the remaining tests of its class don't run. In multiJVM mode only that test was affected. To limit this, the xml_schema tests are split into classes with about 100 tests.
- **The implementation has to use the class loader it's given.** The generated classes aren't on the class path of the test JVM. Tests with generated classes call `JAXBContext.newInstance(String, ClassLoader)`, as before, but don't set the context class loader. In multiJVM mode, an implementation that looked for the classes in its own class loader also found them.
- **A tool that runs as a class shares the JVM with the tests.** To keep them apart as in multiJVM mode, run the schema compiler (`jakarta.xml.bind.tck.xjc`) and the schema generator (`jakarta.xml.bind.tck.schemagen`) as commands.
- **Timeout:** 10 minutes for each test, as before (`-Dtck.timeout="30 s"` changes it). When a test times out, it fails, its command is stopped, and the run goes on in the same JVM.
- **XML limit:** the test JVMs run with `jdk.xml.elementAttributeLimit=2000`, because one document has an element with 2000 attributes and newer JDKs allow only 200 by default. `-Djdk.xml.elementAttributeLimit=<n>` changes it. A tool that runs as a command doesn't get this setting; use `JAVA_TOOL_OPTIONS` if it needs it.

To run a single test in a JVM of its own, select it: `-Dtest=NotationsTest#notatF001`.

---

Release Notes Jakarta XML Binding Technology Compatibility Kit, Release ${tck.spec.version}
