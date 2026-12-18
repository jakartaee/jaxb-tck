#!/usr/bin/env bash
#
# Copyright (c) 2026 Contributors to the Eclipse Foundation
#
# This program and the accompanying materials are made available under the
# terms of the Eclipse Public License v. 2.0, which is available at
# https://www.eclipse.org/legal/epl-2.0.
#
# This Source Code may also be made available under the following Secondary
# Licenses when the conditions for such availability set forth in the
# Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
# version 2 with the GNU Classpath Exception, which is available at
# https://www.gnu.org/software/classpath/license.html.
#
# SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
#

##script to install the artifact directory contents into a local maven repository

# This script is distributed alongside the artifacts, so operate from its directory
cd "$(dirname "${BASH_SOURCE[0]}")" || exit 1

if [[ $1 =~ ^[0-9]+\.[0-9]+\.[0-9]+.*$ ]]; then
  VERSION="$1"
else
  # Derive the version from the project parent pom file name:
  # jakarta.xml.bind-tck-<version>.pom
  VERSION=""
  for f in jakarta.xml.bind-tck-*.pom; do
    [[ -e $f ]] || continue
    VERSION="${f#jakarta.xml.bind-tck-}"
    VERSION="${VERSION%.pom}"
    break
  done
  if [[ -z $VERSION ]]; then
    echo "Unable to determine TCK version: no jakarta.xml.bind-tck-<version>.pom found in $(pwd)" >&2
    exit 1
  fi
fi

API_VERSION="$(grep -m 1 -oE '<xml.bind-api.version>[^<]*</xml.bind-api.version>' "jakarta.xml.bind-tck-$VERSION.pom" | cut -d'>' -f2 | cut -d'<' -f1)"

# Jakarta xml.bind API jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.xml.bind-api-"$API_VERSION".jar -DgroupId=jakarta.xml.bind \
-DartifactId=jakarta.xml.bind-api -Dversion="$API_VERSION" -Dpackaging=jar

# TCK parent pom
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.xml.bind-tck-"$VERSION".pom -DgroupId=jakarta.xml.bind \
-DartifactId=jakarta.xml.bind-tck -Dversion="$VERSION" -Dpackaging=pom

# TCK commons pom
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.xml.bind-tck-commons-"$VERSION".pom -DgroupId=jakarta.xml.bind \
-DartifactId=jakarta.xml.bind-tck-commons -Dversion="$VERSION" -Dpackaging=pom

# TCK commons jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.xml.bind-tck-commons-"$VERSION".jar -DgroupId=jakarta.xml.bind \
-DartifactId=jakarta.xml.bind-tck-commons -Dversion="$VERSION" -Dpackaging=jar

# TCK commons sources jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.xml.bind-tck-commons-"$VERSION"-sources.jar -DgroupId=jakarta.xml.bind \
-DartifactId=jakarta.xml.bind-tck-commons -Dclassifier=sources -Dversion="$VERSION" -Dpackaging=jar

declare -a TYPES=("api" "java2schema" "schema2java" "schema_bind" "xmlschema")

for TYPE in "${TYPES[@]}"; do
  # TCK tests pom
  mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
  -Dfile=jakarta.xml.bind-tck-tests-$TYPE-"$VERSION".pom -DgroupId=jakarta.xml.bind \
  -DartifactId=jakarta.xml.bind-tck-tests-$TYPE -Dversion="$VERSION" -Dpackaging=pom

  # TCK tests jar
  mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
  -Dfile=jakarta.xml.bind-tck-tests-$TYPE-"$VERSION".jar -DgroupId=jakarta.xml.bind \
  -DartifactId=jakarta.xml.bind-tck-tests-$TYPE -Dversion="$VERSION" -Dpackaging=jar

  # TCK tests sources jar
  mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
  -Dfile=jakarta.xml.bind-tck-tests-$TYPE-"$VERSION"-sources.jar -DgroupId=jakarta.xml.bind \
  -DartifactId=jakarta.xml.bind-tck-tests-$TYPE -Dclassifier=sources -Dversion="$VERSION" -Dpackaging=jar
done
