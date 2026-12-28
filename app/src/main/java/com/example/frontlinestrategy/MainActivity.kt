package com.example.frontlinestrategy
import android.app.Activity
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
class MainActivity : Activity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    val web = WebView(this)
    web.settings.javaScriptEnabled = true
    web.settings.domStorageEnabled = true
    web.settings.useWideViewPort = true
    web.settings.loadWithOverviewMode = true
    web.webViewClient = WebViewClient()
    web.webChromeClient = WebChromeClient()
    requestedOrientation = android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
    setContentView(web)
    web.loadUrl("file:///android_asset/game.html")
  }
}