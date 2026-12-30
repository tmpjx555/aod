package com.zoffcc.applications.aod;

import android.util.Log;

/**
 * Central logging constants and the diagnostic logging switch.
 *
 * Two streams, both easy to filter:
 *
 *  - {@link #TAG} ("AODDBG") carries the verbose troubleshooting log written
 *    through {@link #log(String, String)}. While DEBUG_LOGGING is false
 *    all of it is silent: `adb logcat -s AODDBG` then prints nothing.
 *  - {@link #TAG_PREFIX} + component ("AOD-Overlay", "AOD-Notifications",
 *    "AOD-Main", "AOD-Boot") carries the few lifecycle and error messages
 *    that stay in a release build. They are always on and never contain
 *    notification content.
 *
 * `adb logcat -s AODDBG AOD-Overlay AOD-Notifications AOD-Main AOD-Boot`
 * shows both streams and nothing from other apps.
 */
public final class Dbg
{
    /** Set in app/build.gradle: true in the nightly build, false otherwise. */
    public static final boolean DEBUG_LOGGING = BuildConfig.DEBUG_LOGGING;

    /** logcat tag of the verbose, switchable troubleshooting stream. */
    public static final String TAG = "AODDBG";

    /** Prefix of the per-component tags; every tag stays under 23 chars,
     *  the length Log.isLoggable() accepts. */
    public static final String TAG_PREFIX = "AOD-";

    private Dbg() {}

    /** Writes which build this is, so that a log sent by a user shows it. */
    public static void logVersion(String component)
    {
        log(component, "app version=" + BuildConfig.VERSION_NAME
                + " code=" + BuildConfig.VERSION_CODE
                + " commit=" + BuildConfig.GitHash
                + " build=" + BuildConfig.BUILD_TYPE
                + " debug=" + BuildConfig.DEBUG);
    }

    public static void log(String component, String msg)
    {
        if (DEBUG_LOGGING)
        {
            Log.i(TAG, component + ": " + msg);
        }
    }
}
