SUMMARY = "XKNX - An asynchronous KNX library written in Python"
HOMEPAGE = "https://github.com/XKNX/xknx"
SECTION = "devel/python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=838c366f69b72c5df05c96dff79b35f2"

SRC_URI[sha256sum] = "8e1e5e084adca05a0008f6dcf9b4ba6ab966616d4ecf343288a5a3c50662b619"

inherit pypi python_pep517
inherit python_setuptools_build_meta

RDEPENDS:${PN} += "python3-cryptography python3-ifaddr"

BBCLASSEXTEND = "native"