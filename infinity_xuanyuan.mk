# SPDX-License-Identifier: Apache-2.0

$(call inherit-product, $(SRC_TARGET_DIR)/product/core_64_bit.mk)
$(call inherit-product, $(SRC_TARGET_DIR)/product/full_base_telephony.mk)

$(call inherit-product, device/xiaomi/xuanyuan/device.mk)
$(call inherit-product, vendor/infinity/config/common_full_phone.mk)

PRODUCT_NAME := infinity_xuanyuan
PRODUCT_DEVICE := xuanyuan
PRODUCT_BRAND := Xiaomi
PRODUCT_MANUFACTURER := Xiaomi
PRODUCT_MODEL := Xiaomi 15 Ultra

INFINITY_BUILD_TYPE := UNOFFICIAL
INFINITY_MAINTAINER := Lazartech_
TARGET_HAS_UDFPS := true
