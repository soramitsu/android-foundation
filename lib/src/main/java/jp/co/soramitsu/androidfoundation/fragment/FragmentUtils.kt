package jp.co.soramitsu.androidfoundation.fragment

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.os.Bundle
import android.os.Parcelable
import android.util.TypedValue
import android.view.View
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.OnBackPressedCallback
import androidx.annotation.DimenRes
import androidx.core.os.BundleCompat
import androidx.core.view.SoftwareKeyboardControllerCompat
import androidx.fragment.app.Fragment

fun Fragment.onBackPressed(block: () -> Unit) {
    requireActivity().onBackPressedDispatcher.addCallback(
        viewLifecycleOwner,
        object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                block()
            }
        },
    )
}

fun ComponentActivity.onActivityBackPressed(block: () -> Unit) {
    onBackPressedDispatcher.addCallback(
        this,
        object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                block()
            }
        },
    )
}

inline fun <T : Fragment> T.withArgs(argInitializer: (arguments: Bundle) -> Unit): T {
    val args = arguments ?: Bundle()
    argInitializer.invoke(args)
    arguments = args
    return this
}

inline fun <T : Fragment> T.applyArgs(argInitializer: Bundle.() -> Unit): T {
    arguments = (arguments ?: Bundle()).apply(argInitializer)
    return this
}

fun Fragment.safeStartActivity(intent: Intent, errorMessage: CharSequence) {
    try {
        startActivity(intent)
    } catch (exception: ActivityNotFoundException) {
        Toast.makeText(
            requireContext(),
            errorMessage,
            Toast.LENGTH_LONG,
        ).show()
    }
}

fun Context.safeStartActivity(intent: Intent, errorMessage: CharSequence) {
    try {
        startActivity(intent)
    } catch (exception: ActivityNotFoundException) {
        Toast.makeText(
            this,
            errorMessage,
            Toast.LENGTH_LONG,
        ).show()
    }
}

fun Fragment.dp2px(dp: Int): Int = TypedValue.applyDimension(
    TypedValue.COMPLEX_UNIT_DIP,
    dp.toFloat(),
    requireContext().resources.displayMetrics,
).toInt()

fun Fragment.dpRes2px(@DimenRes res: Int): Int =
    requireContext().resources.getDimensionPixelSize(res)

@JvmName("requireTypedParcelable")
inline fun <reified T : Parcelable> Fragment.requireParcelable(key: String): T =
    requireParcelable(key, T::class.java)

fun <T : Parcelable> Fragment.requireParcelable(key: String, type: Class<T>): T =
    requireNotNull(BundleCompat.getParcelable(requireArguments(), key, type)) { "Argument [$key] not found" }

// Keep the original JVM entry point for callers compiled before the typed overload.
@JvmName("requireParcelable")
internal fun Fragment.requireParcelableLegacy(key: String): Parcelable =
    requireParcelable(key, Parcelable::class.java)

fun Fragment.hideSoftKeyboard() {
    requireActivity().hideSoftKeyboard()
}

fun Fragment.openSoftKeyboard(view: View) {
    requireActivity().openSoftKeyboard(view)
}

fun Context.hideSoftKeyboard() {
    val activity = generateSequence(this) { (it as? ContextWrapper)?.baseContext }
        .filterIsInstance<Activity>()
        .firstOrNull() ?: return
    SoftwareKeyboardControllerCompat(activity.currentFocus ?: activity.window.decorView).hide()
}

fun Context.openSoftKeyboard(view: View) {
    if (view.requestFocus()) {
        SoftwareKeyboardControllerCompat(view).show()
    }
}
