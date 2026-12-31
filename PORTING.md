# Xuanyuan port plan

## Baseline inspected

The available device configuration is the `xiaomi-8750/android_device_xiaomi_xuanyuan` tree at commit `6df648e` on branch `beryl`. It is an AOSPA-derived Android 16 device tree, so it is a donor baseline only.

The local staged copy has several gaps to resolve before it can be used in a ROM build:

- It has no `AndroidProducts.mk` in the staged tree.
- `setup-makefiles.py` is empty.
- `device.mk` expects `device/xiaomi/xuanyuan-kernel`, which is not staged beside it.
- `BoardConfig.mk` adds `androidboot.selinux=permissive`; audit and remove this for a production build after confirming the correct enforcing policy.
- Several packages and namespaces are AOSPA or Lineage-specific and need matching Infinity X 17 equivalents.
- The actual vendor blobs must match the device firmware release used for the build.

The tree already has UDFPS service/handler plumbing, sets `TARGET_SCREEN_DENSITY := 560`, and defines the Xiaomi 15 Ultra market name in its property configuration. These are starting points, not proof that fingerprint or display behavior works.

## Port sequence

1. Pin the Android 17 manifest and the exact device firmware version to target.
2. Adapt product definitions and inherited makefiles to Infinity X 17; add and validate the product lunch target.
3. Resolve the device-tree, vendor, common hardware and kernel-prebuilt dependencies with a local manifest.
4. Audit property defaults, display configuration, UDFPS wiring, VINTF and SELinux policy.
5. Build an enforcing userdebug image with the stock-compatible kernel, then collect boot and fingerprint logs from the phone.
6. Fix regressions from logs and repeat boot tests before preparing a release image.
7. Add maintainer and unofficial branding only after the target builds cleanly.

## Kernel direction

Start with the compatible Xiaomi kernel prebuilts and vendor modules from the donor setup. A custom kernel is a later task; it is not required just to begin the Android port. Any custom kernel must preserve the Android boot image, DTB/DTBO, module and vendor interface expected by the stock firmware.

## Storage

Keep this repo small. The full Android checkout and build output require a separate Linux host with roughly 400–500 GB of free working storage. Do not store those files here.
