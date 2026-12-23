package com.kiroku.app.ui.components

import android.content.Context
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.hapticfeedback.HapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback

class PixelHaptics(
    context: Context,
    private val composeHaptics: HapticFeedback
) {
    private val vibrator: Vibrator? =
        context.getSystemService(VibratorManager::class.java)?.defaultVibrator

    fun tap() {
        if (!playComposition { addPrimitive(VibrationEffect.Composition.PRIMITIVE_TICK, 0.45f) }) {
            composeHaptics.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        }
    }

    fun donePop() {
        val played = playComposition {
            addPrimitive(VibrationEffect.Composition.PRIMITIVE_TICK, 0.6f)
            addPrimitive(VibrationEffect.Composition.PRIMITIVE_QUICK_RISE, 0.85f, 35)
        }
        if (!played) {
            composeHaptics.performHapticFeedback(HapticFeedbackType.Confirm)
        }
    }

    fun tabComplete() {
        val played = playComposition {
            addPrimitive(VibrationEffect.Composition.PRIMITIVE_TICK, 0.7f)
            addPrimitive(VibrationEffect.Composition.PRIMITIVE_QUICK_RISE, 0.9f, 40)
            addPrimitive(VibrationEffect.Composition.PRIMITIVE_QUICK_RISE, 1.0f, 110)
        }
        if (!played) {
            composeHaptics.performHapticFeedback(HapticFeedbackType.Confirm)
        }
    }

    fun unmark() {
        if (!playComposition { addPrimitive(VibrationEffect.Composition.PRIMITIVE_CLICK, 0.55f) }) {
            composeHaptics.performHapticFeedback(HapticFeedbackType.ContextClick)
        }
    }

    fun remove() {
        val played = playComposition {
            addPrimitive(VibrationEffect.Composition.PRIMITIVE_LOW_TICK, 0.75f)
            addPrimitive(VibrationEffect.Composition.PRIMITIVE_LOW_TICK, 0.45f, 45)
        }
        if (!played) {
            composeHaptics.performHapticFeedback(HapticFeedbackType.Reject)
        }
    }

    private fun playComposition(block: VibrationEffect.Composition.() -> Unit): Boolean {
        val activeVibrator = vibrator ?: return false
        if (!activeVibrator.hasVibrator()) return false
        val composition = VibrationEffect.startComposition().apply(block)
        return runCatching {
            activeVibrator.vibrate(composition.compose())
            true
        }.getOrDefault(false)
    }
}

@Composable
fun rememberPixelHaptics(): PixelHaptics {
    val context = LocalContext.current
    val composeHaptics = LocalHapticFeedback.current
    return remember(context, composeHaptics) {
        PixelHaptics(context, composeHaptics)
    }
}
