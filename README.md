# Infinity X for Xiaomi 15 Ultra

Work in progress for a native Android 17 / Project Infinity X port to the Xiaomi 15 Ultra (`xuanyuan`, Qualcomm SM8750).

This repository contains the device configuration baseline and port notes. The baseline comes from the Xiaomi SM8750 group's AOSPA Android 16 `beryl` tree. Initial Infinity X product and lunch definitions plus the requested model/maintainer/unofficial labels have been added, but the tree has **not been built or tested** against Infinity X 17.

## Current state

- Product target: `infinity_xuanyuan`
- Maintainer label: `Lazartech_`
- Build channel label: unofficial
- UDFPS build flag: enabled; fingerprint behavior is not yet verified
- Default density: 560, already present in the donor tree
- Device model property: Xiaomi 15 Ultra; regional certification codes remain unchanged

See [PORTING.md](PORTING.md) for known gaps and the next steps. The manifest at [manifests/infinityx-xuanyuan.xml](manifests/infinityx-xuanyuan.xml) is a starting dependency list, not a guarantee that the full tree syncs or builds.

## Build scope

This is a device-tree repository, not the full Android source checkout. Keep complete source checkouts, build output, ROM images, extracted proprietary blobs and signing keys off this repository. The full Android build belongs on a Linux build host.

## References

- [Infinity X manifest, branch 17](https://github.com/ProjectInfinity-X/manifest/tree/17)
- [Original Xuanyuan device tree, branch beryl](https://github.com/xiaomi-8750/android_device_xiaomi_xuanyuan/tree/beryl)
- [Xuanyuan kernel prebuilt tree, branch beryl](https://github.com/xiaomi-8750/android_device_xiaomi_xuanyuan-kernel/tree/beryl)
- [Xuanyuan vendor tree, branch beryl](https://github.com/xiaomi-8750/proprietary_vendor_xiaomi_xuanyuan/tree/beryl)
