package org.daystack.commons.samples

import com.github.ajalt.reprint.core.Reprint
import org.daystack.commons.DaystackApp

class App : DaystackApp() {
    override fun onCreate() {
        super.onCreate()
        Reprint.initialize(this)
    }
}
