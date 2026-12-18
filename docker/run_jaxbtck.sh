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

WGET_PROPS="--progress=bar:force --no-cache"

TOP_GLASSFISH_DIR="glassfish7"
TCK_NAME=xml-binding-tck

cd $WORKSPACE


if ls ${WORKSPACE}/dist/*xml-binding-tck*.zip 1> /dev/null 2>&1; then
  echo "Using stashed bundle for xml-binding-tck created during the build phase"
  unzip -o -q ${WORKSPACE}/dist/*xml-binding-tck*.zip -d ${WORKSPACE}/

fi

if [ -z "$ANT_HOME" ]; then
  export ANT_HOME=/usr/share/ant/
fi

export JAVA_HOME=${JDK11_HOME}

if [[ "$JDK" == "JDK17" || "$JDK" == "jdk17" ]];then
  export JAVA_HOME=${JDK17_HOME}
elif [[ "$JDK" == "JDK21" || "$JDK" == "jdk21" ]];then
  wget ${WGET_PROPS} https://download.java.net/java/GA/jdk21.0.1/415e3f918a1f4062a0074a2794853d0d/12/GPL/openjdk-21.0.1_linux-x64_bin.tar.gz -O jdk-21.tar.gz
  tar -xvf jdk-21.tar.gz
  export JAVA_HOME=$WORKSPACE/jdk-21.0.1
fi

export PATH=$JAVA_HOME/bin:$ANT_HOME/bin:$PATH


cd ${WORKSPACE}
export BASEDIR=`pwd`

if [ -z "${JAXB_RI_BUNDLE_URL}" ]; then
  export JAXB_RI_BUNDLE_URL='https://ci.eclipse.org/jaxb-impl/job/jaxb-ri-master-build/lastSuccessfulBuild/artifact/jaxb-ri/bundles/ri/target/jaxb-ri.zip'
fi

echo "JAXB_RI_BUNDLE_URL=${JAXB_RI_BUNDLE_URL}"

wget ${WGET_PROPS} ${JAXB_RI_BUNDLE_URL} -O jaxb-ri.zip && unzip -q -o ${WORKSPACE}/jaxb-ri.zip


if [ -z "$GF_HOME" ]; then
  export GF_HOME=$BASEDIR
fi

echo "ANT_HOME=$ANT_HOME"
echo "export JAVA_HOME=$JAVA_HOME"
echo "export MAVEN_HOME=$MAVEN_HOME"
echo "export PATH=$PATH"

mkdir -p ${HOME}/.m2

cd ${WORKSPACE}

cd $BASEDIR
if [ -z "$GF_BUNDLE_URL" ]; then
  echo "Using default url for GF bundle: $DEFAULT_GF_BUNDLE_URL"
  export GF_BUNDLE_URL=$DEFAULT_GF_BUNDLE_URL
fi
export TCK_ROOT=${WORKSPACE}
export JAVA_TOOL_OPTIONS="-Dfile.encoding=UTF8 -DnoSecurityManager=true -Djdk.xml.elementAttributeLimit=2000"

#wget $WGET_PROPS $GF_BUNDLE_URL -O latest-glassfish.zip

unzip -q -o latest-glassfish.zip
chmod -R 777 ${TOP_GLASSFISH_DIR}

mkdir -p JAXB_REPORT/JAXB-TCK

cd ${TCK_NAME}

####test with GLassfish JAXB
if [[ "$RUNTIME" == "Glassfish" ]]; then
  JAXB_IMPL_HOME=${WORKSPACE}/${TOP_GLASSFISH_DIR}/glassfish
  JAXB_CLASSES="${JAXB_IMPL_HOME}/modules/jakarta.xml.bind-api.jar ${JAXB_IMPL_HOME}/modules/jaxb-osgi.jar ${JAXB_IMPL_HOME}/modules/jersey-media-jaxb.jar ${JAXB_IMPL_HOME}/modules/jakarta.activation-api.jar"
else
  JAXB_IMPL_HOME=${WORKSPACE}/jaxb-ri
  JAXB_CLASSES="${JAXB_IMPL_HOME}/mod/jakarta.xml.bind-api.jar ${JAXB_IMPL_HOME}/mod/jaxb-impl.jar ${JAXB_IMPL_HOME}/mod/jaxb-jxc.jar ${JAXB_IMPL_HOME}/mod/jakarta.activation-api.jar"
fi

# number of tests to run in parallel
if [ -z "$TCK_CONCURRENCY" ]; then
  TCK_CONCURRENCY=2
fi

# environment specific settings, applied on top of lib/javasoft-multiJVM.jti;
# keep them in interview order: a question can only be set once all
# questions before it have valid answers
JAVATEST_SETTINGS=(
  -set jck.env.jaxb.testExecute.cmdAsFile "${JAVA_HOME}/bin/java"
  -set jck.env.jaxb.testExecute.otherOpts "-Djdk.xml.elementAttributeLimit=2000"
  -set jck.env.jaxb.testExecute.otherEnvVars "JAVA_HOME=${JAVA_HOME} JAXB_HOME=${JAXB_IMPL_HOME}"
  -set jck.env.jaxb.classes.jaxbClasses "${JAXB_CLASSES}"
  -set jck.env.jaxb.xsd_compiler.skipValidationOptional Yes
  -set jck.excludeList.needExcludeList Yes
  -set jck.excludeList.excludeListType initial
  -set jck.concurrency.concurrency ${TCK_CONCURRENCY}
)

$JAVA_HOME/bin/java -DnoSecurityManager=true -jar ${WORKSPACE}/${TCK_NAME}/lib/javatest.jar -batch -testsuite ${WORKSPACE}/${TCK_NAME} -open ${WORKSPACE}/${TCK_NAME}/lib/javasoft-multiJVM.jti -workdir -create ${WORKSPACE}/batch-multiJVM/work "${JAVATEST_SETTINGS[@]}" -runtests
# rerun tests that did not run in the first pass
$JAVA_HOME/bin/java -DnoSecurityManager=true -jar ${WORKSPACE}/${TCK_NAME}/lib/javatest.jar -batch -testsuite ${WORKSPACE}/${TCK_NAME} -open ${WORKSPACE}/${TCK_NAME}/lib/javasoft-multiJVM.jti -workdir ${WORKSPACE}/batch-multiJVM/work "${JAVATEST_SETTINGS[@]}" -set jck.priorStatus.needStatus Yes -set jck.priorStatus.status not_run -runtests

  $JAVA_HOME/bin/java -DnoSecurityManager=true -jar ${WORKSPACE}/${TCK_NAME}/lib/javatest.jar -workdir ${WORKSPACE}/batch-multiJVM/work -writereport ${WORKSPACE}/JAXB_REPORT/JAXB-TCK


cd ${WORKSPACE}
export HOST=`hostname -f`
echo "1 JAXB-TCK ${HOST}" > args.txt
mkdir -p ${WORKSPACE}/results/junitreports/
${JAVA_HOME}/bin/java -Djunit.embed.sysout=true -jar ${WORKSPACE}/docker/JTReportParser/JTReportParser.jar ${WORKSPACE}/args.txt ${WORKSPACE}/JAXB_REPORT ${WORKSPACE}/results/junitreports/
rm -f args.txt
tar zcf jaxbtck-results.tar.gz JAXB_REPORT batch-multiJVM/work results/junitreports/
