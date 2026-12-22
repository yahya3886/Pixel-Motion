package dev.pixelmotion

import android.app.Activity
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 56, 48, 32)
        }
        root.addView(TextView(this).apply { text = "Pixel Motion"; textSize = 28f })
        root.addView(TextView(this).apply {
            text = "Android 16 / API 36 / Vector libxposed API 102\n\n" +
                "Initial compatibility probe. This build checks target Launcher " +
                "classes and logs candidate methods. Opening and closing animation " +
                "hooks are not active yet; exact Launcher 907 signatures must be verified first."
            textSize = 16f
            setPadding(0, 24, 0, 0)
        })
        setContentView(root)
    }
}
