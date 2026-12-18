package com.example.chessshare;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import java.net.URLEncoder;

public class MainActivity extends Activity {
    WebView web;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        web = new WebView(this);
        setContentView(web);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        web.setWebViewClient(new WebViewClient());
        handle(getIntent());
    }

    @Override
    protected void onNewIntent(Intent i) {
        super.onNewIntent(i);
        handle(i);
    }

    void handle(Intent i) {
        String t = null;
        if (i != null && Intent.ACTION_SEND.equals(i.getAction())) {
            t = i.getStringExtra(Intent.EXTRA_TEXT);
        }
        if (t == null || t.trim().isEmpty()) {
            web.loadUrl("https://lichess.org/paste");
            return;
        }
        t = t.trim();
        ClipboardManager cm = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("pgn", t));
        Toast.makeText(this, "Copied to clipboard", Toast.LENGTH_SHORT).show();
        if (t.startsWith("http")) {
            web.loadUrl(t);
            return;
        }
        try {
            String body = "pgn=" + URLEncoder.encode(t, "UTF-8");
            web.postUrl("https://lichess.org/import", body.getBytes("UTF-8"));
        } catch (Exception e) {
            web.loadUrl("https://lichess.org/paste");
        }
    }

    @Override
    public void onBackPressed() {
        if (web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}