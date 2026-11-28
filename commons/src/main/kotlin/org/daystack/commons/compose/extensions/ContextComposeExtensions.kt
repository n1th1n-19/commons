package org.daystack.commons.compose.extensions

import android.content.Context
import org.daystack.commons.helpers.BaseConfig

val Context.config: BaseConfig get() = BaseConfig.newInstance(applicationContext)
