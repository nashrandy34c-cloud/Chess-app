package com.example.chessshare;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Intent i = getIntent();
        String t = null;
        if (i != null && Intent.ACTION_SEND.equals(i.getAction())) {
            t = i.getStringExtra(Intent.EXTRA_TEXT);
        }
        if (t != null && !t.trim().isEmpty()) {
            ClipboardManager cm = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
            cm.setPrimaryClip(ClipData.newPlainText("pgn", t.trim()));
            Toast.makeText(this, "PGN copied. Paste it in Lichess", Toast.LENGTH_LONG).show();
        }
        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://lichess.org/paste")));
        finish();
    }
}