SUMMARY = "System config that keeps uv and pip offline on the device"
DESCRIPTION = "Packages on this device come from the image only. \
               /etc/uv/uv.toml (offline = true) and /etc/pip.conf (no-index = true) \
               make any install attempt fail instead of downloading PyPI wheels \
               that would shadow the packages built by Yocto, e.g. from \
               'python3 -m homeassistant --script check_config', which has no --skip-pip."
HOMEPAGE = "https://github.com/thomas-roos/yocto-rpi-home-assistant"
SECTION = "devel/python"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://uv.toml;beginline=1;endline=1;md5=b2dccaa94b3629a08bfb4f983cad6f89"

SRC_URI = "\
    file://uv.toml \
    file://pip.conf \
"

S = "${UNPACKDIR}"

inherit allarch

do_install () {
    install -D -m 0644 ${S}/uv.toml ${D}${sysconfdir}/uv/uv.toml
    install -D -m 0644 ${S}/pip.conf ${D}${sysconfdir}/pip.conf
}

FILES:${PN} += "${sysconfdir}/uv/uv.toml ${sysconfdir}/pip.conf"
CONFFILES:${PN} += "${sysconfdir}/uv/uv.toml ${sysconfdir}/pip.conf"
