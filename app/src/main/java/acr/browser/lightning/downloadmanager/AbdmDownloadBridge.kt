package acr.browser.lightning.downloadmanager

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

/**
 * Entry points used by Lightning Browser to hand a download to AB Download Manager.
 *
 * The target activities are supplied by the AB Android module when the two source
 * projects are assembled into the final application.
 */
object AbdmDownloadBridge {
    private const val ADD_DOWNLOAD_ACTIVITY =
        "com.abdownloadmanager.android.pages.add.AddDownloadActivity"

    fun openNewDownload(context: Context, url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            component = ComponentName(context, ADD_DOWNLOAD_ACTIVITY)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        runCatching { context.startActivity(intent) }
            .onFailure {
                Toast.makeText(
                    context,
                    "AB Download Manager is not integrated into this build yet.",
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}
