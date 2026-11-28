package org.daystack.commons.activities

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import org.daystack.commons.extensions.baseConfig
import org.daystack.commons.helpers.MyContextWrapper
import org.daystack.commons.helpers.REQUEST_APP_UNLOCK
import org.daystack.commons.helpers.isTiramisuPlus

abstract class BaseComposeActivity : ComponentActivity() {
    private var useBinaryStorageUnits = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        useBinaryStorageUnits = baseConfig.useBinaryStorageUnits
    }

    override fun onResume() {
        super.onResume()
        if (useBinaryStorageUnits != baseConfig.useBinaryStorageUnits) {
            recreate()
            return
        }
        maybeLaunchAppUnlockActivity(REQUEST_APP_UNLOCK)
    }

    override fun attachBaseContext(newBase: Context) {
        if (newBase.baseConfig.useEnglish && !isTiramisuPlus()) {
            super.attachBaseContext(MyContextWrapper(newBase).wrap(newBase, "en"))
        } else {
            super.attachBaseContext(newBase)
        }
    }
}
