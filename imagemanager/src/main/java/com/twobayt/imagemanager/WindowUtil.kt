package com.twobayt.imagemanager

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

fun applyBottomWindowInsets(view: View?) {
    try {
        if (view == null) {
            return
        }
        ViewCompat.setOnApplyWindowInsetsListener(view) { v: View?, insets: WindowInsetsCompat? ->
            // Get only bottom system bar insets
            val systemBars = insets!!.getInsets(WindowInsetsCompat.Type.systemBars())

            // Apply only bottom padding
            v?.setPadding(v.paddingLeft, v.paddingTop, v.paddingRight, systemBars.bottom)
            insets
        }
    } catch (e: Exception) {
        // Ignore
    }
}