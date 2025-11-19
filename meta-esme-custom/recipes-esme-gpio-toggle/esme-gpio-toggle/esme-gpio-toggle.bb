# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# Unable to find any files that looked like license statements. Check the accompanying
# documentation and source headers and set LICENSE and LIC_FILES_CHKSUM accordingly.
#
# NOTE: LICENSE is being set to "CLOSED" to allow you to at least start building - if
# this is not accurate with respect to the licensing of the software being built (it
# will not be in most cases) you must specify the correct value before using this
# recipe for anything other than initial testing/development!
LICENSE = "CLOSED"
LIC_FILES_CHKSUM = ""

# No information for SRC_URI yet (only an external source tree was specified)
SRC_URI = "git://github.com/JG-Lys/A3S02_TP_YOCTO_PROJECT;protocol=https;branch=main \
           file://0001-premier-import-vers-le-repo-distant.patch \
           file://0002-supression-esme-gpio-toggle.patch \
           "
#"file:///home/user/w/src/esme-3S02-gpio-toggle"
SRCREV = "${AUTOREV}"
S = "${WORKDIR}/git"
inherit pkgconfig
DEPENDS = "libgpiod (< 2.0)"
inherit pkgconfig update-rc.d

# --- Gestion du service init ---
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME = "esme-gpio26-toggle"
INITSCRIPT_PARAMS = "defaults 99"


# NOTE: this is a Makefile-only piece of software, so we cannot generate much of the
# recipe automatically - you will need to examine the Makefile yourself and ensure
# that the appropriate arguments are passed in.

do_configure () {
	# Specify any needed configure commands here
	:
}

do_compile () {
	# You will almost certainly need to add additional arguments here
	oe_runmake
}

do_install () {
	# This is a guess; additional arguments may be required
        oe_runmake install DESTDIR=${D}
	 # Installation du script d'init
    install -d ${D}${sysconfdir}/init.d
    install -m 0755 esme-gpio26-toggle ${D}${sysconfdir}/init.d/
}

