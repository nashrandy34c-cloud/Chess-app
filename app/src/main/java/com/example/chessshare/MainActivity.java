package com.example.chessshare;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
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
        }
        openLichess();
        finish();
    }

    void openLichess() {
        PackageManager pm = getPackageManager();
        Intent q = new Intent(Intent.ACTION_MAIN);
        q.addCategory(Intent.CATEGORY_LAUNCHER);
        String pick = null;
        for (ResolveInfo r : pm.queryIntentActivities(q, 0)) {
            String p = r.activityInfo.packageName;
            String label = String.valueOf(r.loadLabel(pm)).toLowerCase();
            if (p.equals("org.lichess.mobileV2")) {
                pick = p;
                break;
            }
            if ((p.startsWith("org.lichess") || label.contains("lichess"))
                    && !p.equals("org.lichess.mobileapp") && pick == null) {
                pick = p;
            }
        }
        if (pick != null) {
            Intent launch = pm.getLaunchIntentForPackage(pick);
            if (launch != null) {
                Toast.makeText(this, "PGN copied. Opening " + pick, Toast.LENGTH_LONG).show();
                startActivity(launch);
                return;
            }
        }
        Toast.makeText(this, "PGN copied. Lichess app not found", Toast.LENGTH_LONG).show();
        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://lichess.org/paste")));
    }
}