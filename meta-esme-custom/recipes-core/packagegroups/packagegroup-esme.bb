SUMMARY = "ESME custom package group"
DESCRIPTION = "Package group that installs ESME software"
LICENSE = ""

inherit packagegroup

RDEPENDS:${PN} += " \
    esme-gpio-toggle \
"
