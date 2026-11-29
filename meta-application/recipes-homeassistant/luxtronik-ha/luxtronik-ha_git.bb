SUMMARY = "Luxtronik heat pump custom Home Assistant integration (Alpha Innotec, Novelan, Siemens, ...)"
HOMEPAGE = "https://github.com/BenPru/luxtronik"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=981dccb80ca2fa60d06c6b6ccc8ef8c3"

SRC_URI = "git://github.com/BenPru/luxtronik.git;protocol=https;branch=main"
SRCREV = "664aaefa116806554609bcd1ed09e88a2c960615"

inherit allarch

do_install() {
    install -d ${D}${localstatedir}/lib/homeassistant/custom_components/luxtronik2
    cp -r ${S}/custom_components/luxtronik2/. ${D}${localstatedir}/lib/homeassistant/custom_components/luxtronik2/
}

FILES:${PN} += "${localstatedir}/lib/homeassistant/custom_components/luxtronik2"

# manifest.json requirements (2026.11.18): luxtronik==0.3.14, getmac~=0.9.5
# packaging is no longer listed but still imported (packaging.version).
# (getmac and packaging are already provided by meta-homeassistant / oe-core)
RDEPENDS:${PN} += "python3-luxtronik python3-getmac python3-packaging"

# config_flow integration - no YAML wiring needed here. Add via HA UI:
# Settings > Devices & Services > Add Integration > Luxtronik, host 192.168.0.55.
