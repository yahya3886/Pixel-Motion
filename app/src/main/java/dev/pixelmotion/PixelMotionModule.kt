package dev.pixelmotion

import android.util.Log
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface

/**
 * Read-only compatibility probe for Pixel Launcher.
 * This does not alter launch/return transitions yet.
 */
class PixelMotionModule : XposedModule() {
    override fun onModuleLoaded(param: XposedModuleInterface.ModuleLoadedParam) {
        log(Log.INFO, TAG, "Loaded with libxposed API 102")
    }

    override fun onPackageLoaded(param: XposedModuleInterface.PackageLoadedParam) {
        if (param.packageName != TARGET_PACKAGE) return
        log(Log.INFO, TAG, "Target package loaded: ${param.packageName}")
        val loader = param.defaultClassLoader
        inspectClass(loader, "com.android.launcher3.QuickstepTransitionManager")
        inspectClass(loader, "com.android.launcher3.LauncherAnimationRunner")
        inspectClass(loader, "com.android.launcher3.views.FloatingIconView")
    }

    private fun inspectClass(loader: ClassLoader, name: String) {
        try {
            val clazz = Class.forName(name, false, loader)
            val methods = clazz.declaredMethods
                .filter {
                    it.name.contains("Launch", ignoreCase = true) ||
                    it.name.contains("Animation", ignoreCase = true) ||
                    it.name.contains("Transition", ignoreCase = true)
                }
                .joinToString { method ->
                    method.name + "(" + method.parameterTypes.joinToString { it.simpleName } + ")"
                }
            log(Log.INFO, TAG, "Found $name; candidates: $methods")
        } catch (t: Throwable) {
            log(Log.WARN, TAG, "Class unavailable: $name (${t.javaClass.simpleName})")
        }
    }

    private companion object {
        const val TAG = "PixelMotion"
        const val TARGET_PACKAGE = "com.google.android.apps.nexuslauncher"
    }
}
