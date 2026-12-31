/*
 * SPDX-FileCopyrightText: Paranoid Android
 * SPDX-License-Identifier: Apache-2.0
 */

package com.xiaomi.settings.touch

import android.os.IBinder
import android.util.Log
import vendor.xiaomi.hw.touchfeature.ITouchFeature;

object TouchFeatureWrapper {

    private const val TAG = "TouchFeatureWrapper"
    //private val DEBUG = Log.isLoggable(TAG, Log.DEBUG)
    private val DEBUG = true

    @Volatile private var touchFeature: ITouchFeature? = null

    private val deathRecipient =
        IBinder.DeathRecipient {
            if (DEBUG) Log.d(TAG, "serviceDied")
            touchFeature = null
        }

    @Synchronized
    private fun getTouchFeature(): ITouchFeature? =
        touchFeature
            ?: runCatching {
                val fqName = "${ITouchFeature.DESCRIPTOR}/default"
                val binder = android.os.Binder.allowBlocking(
                    android.os.ServiceManager.waitForDeclaredService(fqName)
                )
                ITouchFeature.Stub.asInterface(binder).apply {
                    asBinder().linkToDeath(deathRecipient, 0)
                }
            }
            .onSuccess { touchFeature = it }
            .onFailure { e -> Log.e(TAG, "getTouchFeature failed!", e) }
            .getOrNull()

    fun setTouchMode(mode: Int, value: Int) {
        val touchFeature =
            getTouchFeature()
                ?: run {
                    Log.e(TAG, "setTouchMode: touchFeature is null!")
                    return
                }
        if (DEBUG) Log.d(TAG, "set mode=$mode value=$value")
        runCatching { touchFeature.setTouchMode(0, mode, value) }
            .onFailure { e -> Log.e(TAG, "setTouchMode failed!", e) }
    }
}
