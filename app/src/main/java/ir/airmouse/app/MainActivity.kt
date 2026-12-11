
package ir.airmouse.app

import android.app.Activity
import android.content.Intent
import android.provider.Settings
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 32, 32, 32)

        val title = TextView(this)
        title.text = "AirMouse Lite"
        title.textSize = 28f
        title.gravity = Gravity.CENTER

        val info = TextView(this)
        info.text = "برای فعال‌کردن کنترل حرکتی، ابتدا دسترسی لازم را تنظیم می‌کنیم."
        info.textSize = 17f
        info.gravity = Gravity.CENTER
        info.setPadding(0, 30, 0, 30)

        val button = Button(this)
        button.text = "تنظیم دسترسی"

        button.setOnClickListener {
            startActivity(
                Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
            )
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(button)

        setContentView(layout)
    }
}
