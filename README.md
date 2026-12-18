<!--

    Copyright (c) 2026 Contributors to the Eclipse Foundation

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

# Jakarta XML Binding TCK

The Technology Compatibility Kit (TCK) for
[Jakarta XML Binding](https://jakarta.ee/specifications/xml-binding/).
An implementation is compatible when it passes all tests of the TCK.

The TCK defines the tests only: more than 25,000 JUnit tests, built and run with Maven.
It contains no implementation; the tests are run against a Jakarta XML Binding compatible
implementation such as the [Eclipse Implementation of JAXB](https://github.com/eclipse-ee4j/jaxb-ri)
or [EclipseLink MOXy](https://github.com/eclipse-ee4j/eclipselink).

Tests that are known to be wrong are listed in [TCK_Excludes.md](TCK_Excludes.md).
The list is part of the TCK; the test runner leaves these tests out.

## Repository layout

* `commons` - support code shared by all suites
* `tests/<suite>` - the test suites, one Maven module each
* `dist` - the distribution: the test runner (`src/main/tck-run`), the user guide (`src/main/asciidoc`)
  and the script that installs the TCK artifacts
* `TCK_Excludes.md` - the exclude list
* `jaxb-tck` - files of the former JavaTest version that are not removed yet

## Build requirements

* [Apache Maven](https://maven.apache.org/) 3.9.0 or newer
* JDK 21 or newer to build the TCK
* JDK 17 or newer to run it

## Build

```
mvn -B clean install
```

This compiles the tests, renders the user guide and packages the distribution,
`dist/target/jakarta.xml.bind-tck-dist-<version>.zip`, and its variant under the EFTL,
`dist/target/jakarta.xml.bind-tck-dist-<version>-eftl.zip` (see [License](#license)).
The distribution is also unpacked to `dist/target/stage/jakarta-xml-bind-tck`.

### Signature files

The schema compiler of the compatible implementation generates the signature files of the
schema tests during the build. Their checksums must match the lists in
`src/main/resources/signatures.sha256` of each module. After a deliberate change, for example
a new version of the implementation (`jaxb-ri.version`), `-Dtck.signatures.update=true` rewrites
the lists; review their diff.

## Running the TCK

The TCK can then be executed against a compatible implementation from the
`dist/target/stage/jakarta-xml-bind-tck/bin/` project (this is a separate Maven project, not part of
the reactor above):

Run the tests with one of the profiles of `bin/pom.xml`:

```
cd dist/target/stage/jakarta-xml-bind-tck/bin
mvn -B clean verify -Dtck.forkCount=8
```

Without `-P`, the profile `jaxb-ri` is used. Another profile is selected with `-P <profile>`:

| Profile | Implementation under test |
|---|---|
| `jaxb-ri` (default) | Eclipse Implementation of XML Binding from Maven (`com.sun.xml.bind`), schema compiler and schema generator in the test JVM |
| `jaxb-gf` | the same with the `org.glassfish.jaxb` artifacts |
| `jaxb-dist` | the `com.sun.xml.bind:jaxb-ri` zip, unpacked to `target/tested-dist`; its `xjc.sh` and `schemagen.sh` run as commands; needs a release with the 4.1 API, a 4.0.x zip fails the API signature test |
| `moxy` | EclipseLink MOXy from Maven, schema compiler in the test JVM, no schema generator |
| `moxy-dist` | the `org.eclipse.persistence:moxy-standalone` zip; its `jaxb-compiler.sh` runs as a command, no schema generator |

The versions are those the TCK was built with; `-Djaxb-ri.version=` and `-Dmoxy.version=` change them.

For another implementation, set the `xml.bind-impl.*`, `xml.bind-xjc.*` and `xml.bind-jxc.*` properties
of `bin/pom.xml`, or add a profile. The schema compiler and the schema generator run either as a class
in the test JVM (`jakarta.xml.bind.tck.xjc.class`, `jakarta.xml.bind.tck.schemagen.class`) or as a command
(`jakarta.xml.bind.tck.xjc`, `jakarta.xml.bind.tck.schemagen`); exactly one of each pair is set.
A command is split into words at white space; put a path with spaces in double or single quotes,
for example `-Djakarta.xml.bind.tck.xjc='/bin/sh "/opt/My JAXB/bin/xjc.sh"'`.
Other settings, such as `tck.forkCount`, `tck.excludedGroups` and `tck.timeout`, are described
in `bin/pom.xml` and in the user guide in `docs`.

## License

* Most of the source code is available under the
  [Eclipse Public License v2.0](https://projects.eclipse.org/license/epl-2.0) and the
  [GNU General Public License v2 with the Classpath Exception](https://www.gnu.org/software/classpath/license.html);
  see the license header of each source file.
* The jars published to the Maven repository are available under the same licenses as their source code;
  see `META-INF/LICENSE.md` and `META-INF/NOTICE.md` in each jar.
* The distribution is built in two variants: `jakarta.xml.bind-tck-dist-<version>.zip` under the
  Eclipse Public License v2.0 ([LICENSE.md](LICENSE.md)), and
  `jakarta.xml.bind-tck-dist-<version>-eftl.zip` under the
  Eclipse Foundation Technology Compatibility Kit License
  ([LICENSE_EFTL.md](dist/src/main/resources/LICENSE_EFTL.md)).
  A claim of compatibility needs the TCK under the EFTL, as the
  [Jakarta EE TCK process](https://jakarta.ee/committees/specification/tckprocess/) describes.

You’ll find the text of the licenses in the workspace in various `LICENSE.md` files.
Don’t let the presence of these license files in the workspace confuse you into thinking
that they apply to all files in the workspace.

You should always read the license file included with every download, and read
the license text included in every source file.

## Contributing

Contributions are welcome. Please review [CONTRIBUTING.md](CONTRIBUTING.md)
before submitting changes. Before a contribution can be accepted, contributors
must sign the
[Eclipse Contributor Agreement (ECA)](http://www.eclipse.org/legal/ECA.php).

* Open pull requests against `main`.
* Report bugs and file TCK challenges as [issues](https://github.com/jakartaee/jaxb-tck/issues);
  challenges follow the [Jakarta EE TCK process](https://jakarta.ee/committees/specification/tckprocess/).

## Links

* [Jakarta XML Binding Specification](https://jakarta.ee/specifications/xml-binding/)
* [Jakarta XML Binding API project](https://github.com/jakartaee/jaxb-api)
* [Mailing list](https://accounts.eclipse.org/mailing-list/jaxb-dev)
* [Eclipse Implementation of JAXB](https://github.com/eclipse-ee4j/jaxb-ri)
* [EclipseLink MOXy](https://github.com/eclipse-ee4j/eclipselink)
* [Jakarta EE TCK process](https://jakarta.ee/committees/specification/tckprocess/)
