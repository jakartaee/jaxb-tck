<!--

    Copyright (c) 2020, 2026 Contributors to the Eclipse Foundation.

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

# Jakarta XML Binding TCK, Version ${tck.spec.version}

The Jakarta XML Binding Technology Compatibility Kit (TCK) checks that an implementation conforms to the [Jakarta XML Binding ${tck.spec.version} specification](${tck.spec.url}). The tests are JUnit Jupiter tests, run with Apache Maven.

## Documentation

- [Release Notes](RELEASE-NOTES.md): what is new in this release, known issues, and how the tests are run.
- User Guide ([HTML](docs/user-guide.html), [PDF](docs/user-guide.pdf)): how to install, configure and run the TCK, and the rules an implementation must follow to pass it.

Updates to the release notes, if needed, are available on the [specification page](${tck.spec.url}).

## Contents

| Path | Content |
|---|---|
| `bin/` | The Maven project that runs the tests, one module per test group |
| `artifacts/` | The TCK jars and poms, the Jakarta XML Binding API jar, and `artifact-install.sh` |
| `docs/` | The user guide (HTML and PDF) |
| `TCK_Excludes.md` | The exclude list |
| `README.md` | This file |
| `RELEASE-NOTES.md` | The release notes |
| `LICENSE.md` | The license |

## Quick Start

You need Java SE ${tck.java.version} or newer and Apache Maven ${tck.maven.version} or newer.

```shell
cd jakarta-xml-bind-tck
artifacts/artifact-install.sh   # only if the TCK artifacts are not in a Maven repository you use
cd bin
mvn verify                      # Eclipse Implementation of JAXB, com.sun.xml.bind jars (profile jaxb-ri)
mvn verify -P jaxb-gf           # Eclipse Implementation of JAXB, org.glassfish.jaxb jars
mvn verify -P moxy              # EclipseLink MOXy
```

The reports are in `bin/<test group>/target/surefire-reports`. To test another implementation, add a profile for it to `bin/pom.xml`, as described in the User Guide.
