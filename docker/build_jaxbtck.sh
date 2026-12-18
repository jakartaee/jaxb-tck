#!/bin/bash -x
#
# Copyright (c) 2026 Contributors to the Eclipse Foundation. All rights reserved.
# Copyright (c) 2019, 2023 Oracle and/or its affiliates. All rights reserved.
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

TCK_MVN_VERSION=4.0.5

if [ -z "$ANT_HOME" ]; then
  export ANT_HOME=/usr/share/ant/
fi

WGET_PROPS="--progress=bar:force --no-cache"

# JDK 11.0.2 in the build image fails TLS 1.3 session resumption
# ("No PSK available") when downloading from Maven Central
export MAVEN_OPTS="${MAVEN_OPTS} -Djdk.tls.client.protocols=TLSv1.2"


cd $WORKSPACE

export JAVA_HOME_8=${JAVA_HOME}
export JAVA_HOME=${JDK11_HOME}

export PATH=$JAVA_HOME/bin:$ANT_HOME/bin:$PATH

if [ -z "${JAXB_RI_BUNDLE_URL}" ]; then
  export JAXB_RI_BUNDLE_URL='https://ci.eclipse.org/jaxb-impl/job/jaxb-ri-master-build/lastSuccessfulBuild/artifact/jaxb-ri/bundles/ri/target/jaxb-ri.zip'
fi
if [ -z "${JAF_BUNDLE_URL}" ];then
  export JAF_BUNDLE_URL='https://repo1.maven.org/maven2/jakarta/activation/jakarta.activation-api/2.1.4/jakarta.activation-api-2.1.4.jar'
fi
if [ -z "${GF_BUNDLE_URL}" ]; then
  export GF_BUNDLE_URL='https://download.eclipse.org/ee4j/glassfish/glassfish-7.1.0-SNAPSHOT-nightly.zip'
fi

echo "JAXB_RI_BUNDLE_URL=${JAXB_RI_BUNDLE_URL}"
echo "JAF_BUNDLE_URL=${JAF_BUNDLE_URL}"
echo "GF_BUNDLE_URL=${GF_BUNDLE_URL}"

cd $WORKSPACE
export BASEDIR=`pwd`

if [ -z "$GF_HOME" ]; then
  export GF_HOME=$BASEDIR
fi

echo "ANT_HOME=$ANT_HOME"
echo "export JAVA_HOME=$JAVA_HOME"
echo "export MAVEN_HOME=$MAVEN_HOME"
echo "export PATH=$PATH"

mkdir -p ${HOME}/.m2

cd $WORKSPACE

if [ ! -z "$TCK_BUNDLE_BASE_URL" ]; then
  #use pre-built tck bundle from this location to run test
  mkdir -p ${WORKSPACE}/dist
  wget  $WGET_PROPS ${TCK_BUNDLE_BASE_URL}/${TCK_BUNDLE_FILE_NAME} -O ${WORKSPACE}/dist/${TCK_BUNDLE_FILE_NAME}
  exit 0
fi
wget $WGET_PROPS $JAF_BUNDLE_URL -O jakarta.activation-api.jar

cd $BASEDIR
export TCK_ROOT=$WORKSPACE
export  JAVA_TOOL_OPTIONS="-Dfile.encoding=UTF8"
wget $WGET_PROPS $GF_BUNDLE_URL -O latest-glassfish.zip
#getting jaxb-ri which is needed to build the JAXB TCK
wget ${WGET_PROPS} ${JAXB_RI_BUNDLE_URL} -O jaxb-ri.zip && unzip -q -o jaxb-ri.zip

ls -l jaxb-ri/mod

export JAXB_HOME=${WORKSPACE}/jaxb-ri

export JAXB_JAR_LOC=${JAXB_HOME}/mod


echo "$JAXB_HOME"

unzip -q -o latest-glassfish.zip
ls -l $GF_HOME/glassfish7/glassfish/

if [ ! -z "$GF_VERSION_URL" ]; then
  wget ${WGET_PROPS} --no-cache $GF_VERSION_URL -O glassfish.version
  cat glassfish.version
fi
which make
make -version
which ksh
#ksh -version
which awk
#awk -version

export TCK_ROOT=$BASEDIR

echo '-[ Defs.mk ]----------------------------------------------------------'
cat $WORKSPACE/jaxb-tck/build/Defs.mk
echo '----------------------------------------------------------------------'
echo '-[ Defs.SFBay.mk ]----------------------------------------------------'
cat $WORKSPACE/jaxb-tck/build/Defs.SFBay.mk
echo '----------------------------------------------------------------------'

cd $TCK_ROOT/jaxb-tck/build

echo ************* Preparing environment ************
make REPOSITORIES=$TCK_ROOT/xml_schema clean
mvn -B clean -f ${WORKSPACE}/jaxb-tck/src/pom.xml
echo ************* Calling Maven ************
mvn verify -f ${WORKSPACE}/jaxb-tck/src/pom.xml
mkdir -p ${WORKSPACE}/jaxb-tck-build/XMLB-TCK-4.0/classes
unzip -q -d ${WORKSPACE}/jaxb-tck-build/XMLB-TCK-4.0/classes ${WORKSPACE}/jaxb-tck/src/tools/bundle/target/bundle-${TCK_MVN_VERSION}.jar
mkdir -p ${WORKSPACE}/jaxb-tck-build/XMLB-TCK-4.0/src/share/classes
unzip -q -d ${WORKSPACE}/jaxb-tck-build/XMLB-TCK-4.0/src/share/classes ${WORKSPACE}/jaxb-tck/src/tools/bundle.src/target/bundle-src-${TCK_MVN_VERSION}-sources.jar
mkdir -p ${WORKSPACE}/jaxb-tck-build/XMLB-TCK-4.0/docs/html-userguide
unzip -q -d $WORKSPACE/jaxb-tck-build/XMLB-TCK-4.0/docs/html-userguide ${WORKSPACE}/jaxb-tck/src/docs/userguide/target/tck-userguide-${TCK_MVN_VERSION}-html.zip
mkdir -p ${WORKSPACE}/jaxb-tck-build/XMLB-TCK-4.0/docs/pdf-userguide
unzip -q -d $WORKSPACE/jaxb-tck-build/XMLB-TCK-4.0/docs/pdf-userguide ${WORKSPACE}/jaxb-tck/src/docs/userguide/target/tck-userguide-${TCK_MVN_VERSION}-pdf.zip
unzip -q -d ${WORKSPACE}/jaxb-tck-build/XMLB-TCK-4.0 ${WORKSPACE}/jaxb-tck/src/docs/relnotes/target/tck-relnotes-${TCK_MVN_VERSION}-html.zip
echo ************* Calling make ************
make REPOSITORIES=$TCK_ROOT/xml_schema nightly

cd $WORKSPACE/jaxb-tck-build
cd $TCK_ROOT
echo ************* Calling ant ************
export ANT_OPTS="-DTCK_ROOT=$WORKSPACE -DJAVA_HOME=$JAVA_HOME -DJARPATH=$WORKSPACE"
export PATH="$ANT_HOME/bin:$JAVA_HOME/bin:$PATH"
if [[ "$LICENSE" == "EFTL" || "$LICENSE" == "eftl" ]]; then
	ant clean dist_eftl
else
	ant clean dist
fi
