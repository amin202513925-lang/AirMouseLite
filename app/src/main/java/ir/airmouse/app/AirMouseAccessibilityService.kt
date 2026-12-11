
package ir.airmouse.app

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.GestureDescription
import android.graphics.Path
import android.view.accessibility.AccessibilityEvent

class AirMouseAccessibilityService : AccessibilityService() {

    companion object {
        var instance: AirMouseAccessibilityService? = null
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
    }

    override fun onInterrupt() {
    }

    fun scrollFeed() {
        val width = resources.displayMetrics.widthPixels
        val height = resources.displayMetrics.heightPixels

        val path = Path().apply {
            moveTo(width * 0.5f, height * 0.8f)
            lineTo(width * 0.5f, height * 0.3f)
        }

        val gesture = GestureDescription.Builder()
            .addStroke(
                GestureDescription.StrokeDescription(
                    path, 0, 400
                )
            )
            .build()

        dispatchGesture(gesture, null, null)
    }

    override fun onDestroy() {
        instance = null
        super.onDestroy()
    }
}
