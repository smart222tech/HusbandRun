package com.pvul.husbandrun

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.graphics.Color
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var web: WebView
    private var filePathCallback: ValueCallback<Array<Uri>>? = null
    private val prefs by lazy { getSharedPreferences("husband_run_audio", MODE_PRIVATE) }
    private val audioRequest = 4107

    inner class GameBridge {
        @JavascriptInterface fun saveAudioUri(uri: String) { prefs.edit().putString("custom_audio_uri", uri).apply() }
        @JavascriptInterface fun getSavedAudioUri(): String = prefs.getString("custom_audio_uri", "") ?: ""
        @JavascriptInterface fun showAudioError(message: String) {
            runOnUiThread { Toast.makeText(this@MainActivity, message, Toast.LENGTH_LONG).show() }
        }
    }

    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(24, 36, 59)
        window.navigationBarColor = Color.rgb(24, 36, 59)
        web = WebView(this)
        web.setBackgroundColor(Color.rgb(24, 36, 59))
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.allowFileAccess = true
        web.settings.allowContentAccess = true
        web.settings.mediaPlaybackRequiresUserGesture = false
        web.addJavascriptInterface(GameBridge(), "AndroidAudio")
        web.webViewClient = WebViewClient()
        web.webChromeClient = object : WebChromeClient() {
            override fun onShowFileChooser(view: WebView?, callback: ValueCallback<Array<Uri>>?, params: FileChooserParams?): Boolean {
                filePathCallback?.onReceiveValue(null)
                filePathCallback = callback
                val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "audio/*"
                    putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("audio/mpeg", "audio/mp4", "audio/ogg", "audio/wav", "audio/x-wav"))
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
                }
                return try { startActivityForResult(intent, audioRequest); true }
                catch (_: Exception) {
                    filePathCallback?.onReceiveValue(null); filePathCallback = null
                    Toast.makeText(this@MainActivity, "Dateiauswahl konnte nicht geöffnet werden.", Toast.LENGTH_LONG).show()
                    true
                }
            }
        }
        web.overScrollMode = View.OVER_SCROLL_NEVER
        setContentView(web)
        if (savedInstanceState == null) web.loadUrl("file:///android_asset/index.html") else web.restoreState(savedInstanceState)
    }

    @Deprecated("Deprecated in Java")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode != audioRequest) return
        val callback = filePathCallback ?: return
        filePathCallback = null
        if (resultCode == RESULT_OK && data?.data != null) {
            val uri = data.data!!
            try {
                contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION)
                prefs.edit().putString("custom_audio_uri", uri.toString()).apply()
            } catch (_: Exception) { }
            callback.onReceiveValue(arrayOf(uri))
        } else callback.onReceiveValue(null)
    }

    override fun onSaveInstanceState(outState: Bundle) { web.saveState(outState); super.onSaveInstanceState(outState) }
    override fun onDestroy() { filePathCallback?.onReceiveValue(null); filePathCallback = null; super.onDestroy() }
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() { if (web.canGoBack()) web.goBack() else super.onBackPressed() }
}
