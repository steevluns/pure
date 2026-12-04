package acr.browser.lightning.downloadmanager

import android.app.Activity
import android.content.ComponentName
import android.content.Intent
import android.os.Bundle
import android.widget.Toast

/**
 * The Lightning toolbar download button opens AB Download Manager's original home screen.
 * The target activity is provided by the AB Android module in the integrated build.
 */
class DownloadsActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val managerIntent = Intent().apply {
            component = ComponentName(
                this@DownloadsActivity,
                "com.abdownloadmanager.android.ui.MainActivity"
            )
        }
        runCatching { startActivity(managerIntent) }
            .onFailure {
                Toast.makeText(
                    this,
                    "AB Download Manager is not integrated into this build yet.",
                    Toast.LENGTH_LONG
                ).show()
            }
        finish()
    }
}
