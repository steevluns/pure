package acr.browser.lightning.downloadmanager

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri

/**
 * Routes Lightning downloads to AB Download Manager's original add-download flow.
 * This class is intended to live in the single, merged application package.
 */
object AbdmDownloadBridge {
    private const val ADD_DOWNLOAD_CLASS =
        "com.abdownloadmanager.android.pages.add.AddDownloadActivity"

    fun openNewDownload(context: Context, url: String) {
        if (url.isBlank()) return
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            component = ComponentName(context.packageName, ADD_DOWNLOAD_CLASS)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}
