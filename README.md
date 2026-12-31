# Infinity X for Xiaomi 15 Ultra

Work in progress for a native Android 17 / Project Infinity X port to the Xiaomi 15 Ultra (`xuanyuan`, Qualcomm SM8750).

## Current status

This repository is a **port-preparation scaffold**, not a buildable device tree or ROM. It records the donor projects, known gaps, and port plan. The available device configuration is based on the Xiaomi SM8750 group's AOSPA Android 16 `beryl` tree; that branch is a hardware reference and has not been adapted or verified against Infinity X 17.

See [PORTING.md](PORTING.md) and the donor-only manifest at [manifests/xuanyuan-beryl-donor.xml](manifests/xuanyuan-beryl-donor.xml).

## Planned device goals

- Native Infinity X 17 build for `xuanyuan`, not a Treble GSI
- Correct Xiaomi 15 Ultra model and market name
- Stock display resolution and default density
- Working under-display fingerprint unlock
- Maintainer branding: `Lazartech_`
- Unofficial build labeling

## Repository contents

Only source configuration, manifests and notes belong here. Do not commit full Android source checkouts, build output, ROM images, extracted proprietary blobs, signing keys or private device logs. The complete Android checkout and build output belong on a Linux build host.

## Upstream references

- [Infinity X manifest, branch 17](https://github.com/ProjectInfinity-X/manifest/tree/17)
- [Xiaomi SM8750 Xuanyuan device tree, branch beryl](https://github.com/xiaomi-8750/android_device_xiaomi_xuanyuan/tree/beryl)
- [Xuanyuan kernel prebuilt tree, branch beryl](https://github.com/xiaomi-8750/android_device_xiaomi_xuanyuan-kernel/tree/beryl)
- [Xuanyuan vendor tree, branch beryl](https://github.com/xiaomi-8750/proprietary_vendor_xiaomi_xuanyuan/tree/beryl)
