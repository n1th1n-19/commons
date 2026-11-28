package org.daystack.commons.extensions

import android.content.Context
import org.daystack.commons.models.FileDirItem

fun FileDirItem.isRecycleBinPath(context: Context): Boolean {
    return path.startsWith(context.recycleBinPath)
}
