package com.hiennv.flutter_callkit_incoming

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;

object AppUtils {
    fun getAppIntent(context: Context, action: String? = null, data: Bundle? = null): Intent? {
        val intent = context.packageManager.getLaunchIntentForPackage(context.packageName)?.cloneFilter()
        // cloneFilter() drops the FLAG_ACTIVITY_NEW_TASK that getLaunchIntentForPackage() sets. Without it, the app's
        // activity is started in the task of the caller (TransparentActivity after an answer), so an app whose launcher
        // activity is in another task (for example with android:taskAffinity="", as the Flutter template sets) gets a
        // second instance of it, with a second Flutter engine. With NEW_TASK, Android brings the existing task to the
        // front instead.
        intent?.addFlags(
            Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP or
                Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_CLEAR_TOP
        )
        intent?.putExtra(FlutterCallkitIncomingPlugin.EXTRA_CALLKIT_CALL_DATA, data)
        intent?.action = action
        return intent
    }

    fun createCircleDrawable(fillColor: Int): GradientDrawable {
        val shape: GradientDrawable = GradientDrawable()
        shape.setShape(GradientDrawable.OVAL)
        shape.setColor(fillColor)
        return shape
    }
}