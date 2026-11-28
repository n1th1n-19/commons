package org.daystack.commons

import android.app.Application
import androidx.lifecycle.ProcessLifecycleOwner
import org.daystack.commons.extensions.appLockManager
import org.daystack.commons.extensions.checkUseEnglish

open class DaystackApp : Application() {

    open val isAppLockFeatureAvailable = false

    override fun onCreate() {
        super.onCreate()
        checkUseEnglish()
        setupAppLockManager()
    }

    private fun setupAppLockManager() {
        if (isAppLockFeatureAvailable) {
            ProcessLifecycleOwner.get().lifecycle.addObserver(appLockManager)
        }
    }
}
