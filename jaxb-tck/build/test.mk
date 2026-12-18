#
# Copyright (c) 2026 Contributors to the Eclipse Foundation. All rights reserved.
# Copyright (c) 1999, 2018 Oracle and/or its affiliates. All rights reserved.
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

# Partial Makefile for TCK tests
#----------------------------------------------------------------------

$(TCKDIR)/tests/testsuite.jtd: javatest.ok html.ok
	$(GENERAL_JAVA) -cp $(JAVATEST_JAR) com.sun.javatest.finder.BinaryTestWriter -finder com.sun.javatest.finder.HTMLTestFinder -dirWalk -end $(TCKDIR)/tests/


unpack_sigtest_jar.ok: $(TCKDIR)/classes $(SHARED_ENV_MK)
	JAVA_HOME=$(PRECOMPILE_JAVAHOME) $(ANT_HOME)/bin/ant -f ../sigtest.ant.xml dist-classes

UNPACK_SIGTEST = unpack_sigtest_jar.ok

ZIP.files += $(UNPACK_SIGTEST)

#----------------------------------------------------------------------

precompile_testsuite_jtt.ok: $(TCKDIR)
	@ $(RM) $(TCKDIR)/testsuite.jtt
	echo "name=JAXB TCK testsuite" > $(TCKDIR)/testsuite.jtt
	echo "id=jaxb_tck22" >> $(TCKDIR)/testsuite.jtt
	echo "classpath=./classes/:$(PRECOMPILEDIR)/classes" >> $(TCKDIR)/testsuite.jtt
	echo "finder=com.sun.javatest.finder.BinaryTestFinder -binary testsuite.jtd" >> $(TCKDIR)/testsuite.jtt
	echo "script=com.sun.jaxb_tck.lib.PrecompileJaxbTckScript" >> $(TCKDIR)/testsuite.jtt
	echo "testsuite.jtt for precompile built at `date`" > $@

#----------------------------------------------------------------------
$(TCKDIR)/lib:
	$(TEST) -d $@ || $(MKDIR) -p $@

$(TCKDIR)/lib/javasoft-singleJVM.jti: precompile-jti-gen.ok $(@D)
	@ $(RM) $@
	CLASSPATH=classes:$(JAVATEST_JAR_LOC)/javatest.jar:$(TOPDIR)/src/tools/jti/target/classes \
	$(GENERAL_JAVA) com.sun.jaxb_tck.util.JtiGen -single \
	-work batch-singleJVM/work \
	-testsuite . \
	-tests $(INITIALURLS) > $@
	@echo "**** javasoft-singleJVM.jti created at `date` ****"
	
$(TCKDIR)/lib/javasoft-multiJVM.jti: precompile-jti-gen.ok $(@D)
	@ $(RM) $@
	CLASSPATH=classes:$(JAVATEST_JAR_LOC)/javatest.jar:$(TOPDIR)/src/tools/jti/target/classes \
	$(GENERAL_JAVA) com.sun.jaxb_tck.util.JtiGen -multi \
	-work batch-multiJVM/work \
	-testsuite . \
	-tests $(INITIALURLS) \
	-xsd_compiler "/bin/sh linux/bin/xjc.sh" \
	-schemagen "/bin/sh linux/bin/schemagen.sh" > $@
	@echo "**** javasoft-multiJVM.jti created at `date` ****"

ZIP.files += $(TCKDIR)/lib/javasoft-multiJVM.jti $(TCKDIR)/lib/javasoft-singleJVM.jti

#----------------------------------------------------------------------
# 
# precompile the tests as necessary
# precompile-XXX.ok is written when TESTDIR/XXX tests have been successfully compiled
#
# carefully adjust INITIALURLS as necessary
# - if INITIALURLS is null or contains appropriate {api,lang,vm}/index.html  then
#	replace it by URL derived from SELECTED_DIR implicit in target
# and rely on caller to provide coverage across all SELECTED_DIRS;
# otherwise restrict it to URLs below XXX
#
# This part of the macro needs to be changed for dirWalk
# 	  echo $(TESTDIR)/$(@:precompile-%.ok=%)/index.html ; \
# Becomes
#	  echo $(TESTDIR)/$(@:precompile-%.ok=%) ; \
#

PRECOMPILE_INITIALURLS.sh = \
	testdir=`$(DIRNAME) $(@:precompile-%.ok=%)`; \
	while [ "`$(DIRNAME) $$testdir`" != "." ] ; do \
		testdir=`$(DIRNAME) $$testdir` ; \
	done ; \
	files="$(TESTSUITEFILES)"; \
	if echo $$files | $(GREP) $$testdir > /dev/null ; then \
	  echo $(@:precompile-%.ok=%) ; \
	else \
	  for f in $$files ; do echo $$f ; done | $(GREP) '^$(@:precompile-%.ok=%)' | $(CAT) ; \
	fi

$(PRECOMPILEDIR)/work/%:
	$(MKDIR) -p $@

PRECOMPILE_SUITESUBDIR.sh = $(DIRNAME) `echo $@`
PRECOMPILE_SUITESUBDIR=$(shell $(PRECOMPILE_SUITESUBDIR.sh))
PRECOMPILE_DIRS=$(DIRS:%=precompile-%.ok)
PRECOMPILE_WORK=$(@D:precompile-%=$(PRECOMPILEDIR)/work/%)
.SECONDEXPANSION:
$(PRECOMPILE_DIRS): html.ok $(BUILDDIR)/precompile.sh \
			$(TCKDIR)/tests/testsuite.jtd \
			$$(PRECOMPILE_WORK) \
			precompile_testsuite_jtt.ok
	$(MKDIR) -p $(@D);
	if [ -d $(TCKDIR)/tests/$(@:precompile-%.ok=%) ] ; then \
		$(KSH) $(BUILDDIR)/precompile.sh \
			$(TCKDIR) \
			$(PRECOMPILEDIR) \
			$(@:precompile-%.ok=%) \
			"$(shell $(PRECOMPILE_INITIALURLS.sh))" \
			$(INTERNAL_JCTTOOLS) \
			$(PRECOMPILE_JAVAHOME) \
			$(JAXB_HOME); \
	fi
	echo ":-) $(@:precompile-%.ok=%) files precompiled at `date`" | $(TEE) $@

precompile-%:
	$(MKDIR) -p $@

CLEANFILES += $(PRECOMPILEDIR)

ZIP.files += $(SELECTED_DIRS:%=precompile-%.ok)
