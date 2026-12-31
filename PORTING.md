# Xuanyuan port plan

## Baseline inspected

The donor is `xiaomi-8750/android_device_xiaomi_xuanyuan`, branch `beryl`, based on AOSPA Android 16. This repo retains that device configuration and adds an initial Infinity X product target. It is a hardware/configuration starting point, not a tested Android 17 port.

Initial additions:

- `AndroidProducts.mk` and `infinity_xuanyuan.mk` define the `infinity_xuanyuan` lunch target, UDFPS support, unofficial build label, and maintainer.
- `init/init_xuanyuan.cpp` reports the model as `Xiaomi 15 Ultra` for both regional variants. The hardware certification codes remain region-specific.
- `BoardConfig.mk` already sets `TARGET_SCREEN_DENSITY := 560`, so the donor's default density was retained.

## Known gaps

- The donor tree's `setup-makefiles.py` is empty. The separately maintained vendor tree must be checked against the exact firmware before it is used.
- `device.mk` expects `device/xiaomi/xuanyuan-kernel`; this is a stock-compatible prebuilt kernel/module repository, not a custom Android kernel build.
- `BoardConfig.mk` currently adds `androidboot.selinux=permissive`. Audit the policy and make the port enforcing before any release build.
- Several packages and namespaces in the donor device configuration are AOSPA or Lineage-specific and may not exist under the Infinity X 17 manifest.
- VINTF, vendor API, kernel modules and proprietary blobs need validation against the chosen Android 17 source and device firmware.

## Port sequence

1. Pin the Infinity X 17 manifest and the exact device firmware version.
2. Check the new product files against the current branch's build rules and resolve missing dependencies.
3. Adapt inherited packages, overlays and services from AOSPA to Infinity X 17.
4. Audit display properties, UDFPS wiring, VINTF and SELinux policy.
5. Build an enforcing userdebug image with the stock-compatible kernel, then collect boot and fingerprint logs from the phone.
6. Fix issues from logs and repeat boot tests before preparing a release.

## Kernel direction

Start with the compatible Xiaomi kernel prebuilts and vendor modules. A custom kernel is not required to begin the ROM port. The local postmarketOS kernel work is useful source/build experience, but its Linux images are not Android boot artifacts. A later Android kernel build must preserve the device's boot image layout, DTB/DTBO, module ABI and vendor interface.

## Storage

Keep this repository small. A complete Android checkout and build need a separate Linux host with about 400–500 GB free working space. Do not commit full source trees or generated images here.
