package jp.co.soramitsu.androidfoundation.phone

import android.os.VibrationEffect
import android.os.Vibrator

class DeviceVibrator(
    private val vibrator: Vibrator,
) {
    fun makeShortVibration() {
        vibrator.vibrate(
            VibrationEffect.createOneShot(
                SHORT_VIBRATION_DURATION,
                VibrationEffect.DEFAULT_AMPLITUDE,
            ),
        )
    }

    companion object {
        private const val SHORT_VIBRATION_DURATION = 200L
    }
}
