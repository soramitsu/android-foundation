package jp.co.soramitsu.androidfoundation.intent

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.core.content.IntentCompat
import androidx.core.net.toUri
import androidx.core.os.BundleCompat
import kotlin.system.exitProcess
import kotlin.time.Duration.Companion.seconds

fun restartApplication2(ctx: Context) {
    val launchIntent = ctx.packageManager.getLaunchIntentForPackage(ctx.packageName) ?: return
    val pendingStartIntent =
        PendingIntent
            .getActivity(ctx, 0, launchIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)

    val mgr = ctx.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    mgr.set(
        AlarmManager.RTC,
        System.currentTimeMillis() + 1.seconds.inWholeMilliseconds,
        pendingStartIntent,
    )
    exitProcess(2)
}

fun Context.restartApplication() {
    val componentName = packageManager.getLaunchIntentForPackage(packageName)?.component ?: return
    val mainIntent = Intent.makeRestartActivityTask(componentName)
    startActivity(mainIntent)
    Runtime.getRuntime().exit(0)
}

fun <T> Intent.getParcelableCompat(key: String, clazz: Class<T>): T? {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
        setExtrasClassLoader(clazz.classLoader)
    }
    return IntentCompat.getParcelableExtra(this, key, clazz)
}

fun <T> Bundle.getParcelableCompat(key: String, clazz: Class<T>): T? {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
        classLoader = clazz.classLoader
    }
    return BundleCompat.getParcelable(this, key, clazz)
}

const val APP_TELEGRAM = "org.telegram.messenger"
const val APP_TELEGRAM_X = "org.thunderdog.challegram"
const val SUPPORT_CHAT_ID = "soracardofficial"
const val SUPPORT_CHAT_LINK = "https://t.me/$SUPPORT_CHAT_ID"

fun Context.isAppAvailableCompat(appName: String): Boolean {
    return try {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            packageManager.getPackageInfo(appName, 0)
        } else {
            packageManager.getPackageInfo(
                appName,
                PackageManager.PackageInfoFlags.of(0),
            )
        }
        true
    } catch (e: PackageManager.NameNotFoundException) {
        false
    }
}

fun Context.getIntentForPackage(packageName: String) =
    this.packageManager.getLaunchIntentForPackage(
        packageName,
    )

fun Context.openGooglePlay(pn: String? = packageName) {
    try {
        startActivity(
            Intent(
                Intent.ACTION_VIEW,
                "market://details?id=$pn".toUri(),
            ),
        )
    } catch (e: ActivityNotFoundException) {
        startActivity(
            Intent(
                Intent.ACTION_VIEW,
                "https://play.google.com/store/apps/details?id=$pn".toUri(),
            ),
        )
    }
}

fun openSoraTelegramSupportChat(activity: Context?) {
    val appAvailable =
        activity?.let {
            it.isAppAvailableCompat(APP_TELEGRAM) || it.isAppAvailableCompat(APP_TELEGRAM_X)
        } ?: false
    val intent =
        if (appAvailable) {
            Intent(Intent.ACTION_VIEW, "tg://resolve?domain=$SUPPORT_CHAT_ID".toUri())
        } else {
            Intent(Intent.ACTION_VIEW, SUPPORT_CHAT_LINK.toUri())
        }
    activity?.startActivity(intent)
}
