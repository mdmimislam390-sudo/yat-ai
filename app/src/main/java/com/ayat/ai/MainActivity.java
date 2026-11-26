package com.ayat.ai;

import android.app.Activity;
import android.os.Bundle;
import android.Manifest;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int MIC_REQUEST = 41;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(3, 9, 27));
        getWindow().setNavigationBarColor(Color.rgb(3, 9, 27));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(28, 36, 28, 36);
        root.setBackgroundColor(Color.rgb(3, 9, 27));

        TextView title = text("AYAT AI", 34, Color.rgb(70, 220, 255));
        title.setTypeface(null, Typeface.BOLD);
        TextView sub = text("YOUR VIRTUAL AI COMPANION", 12, Color.LTGRAY);
        TextView avatar = text("✧\n◉\n✧", 58, Color.rgb(75, 220, 255));
        avatar.setPadding(0, 48, 0, 48);
        TextView greeting = text("হ্যালো! আমি AYAT.\nতোমার সঙ্গে কথা বলতে প্রস্তুত।", 19, Color.WHITE);
        greeting.setPadding(0, 12, 0, 28);
        Button mic = new Button(this);
        mic.setText("🎙  কথা বলো");
        mic.setOnClickListener(v -> askMic());
        TextView note = text("VOICE ASSISTANT • STARTER VERSION", 11, Color.rgb(80, 190, 210));

        root.addView(title);
        root.addView(sub);
        root.addView(avatar);
        root.addView(greeting);
        root.addView(mic);
        root.addView(note);
        setContentView(root);
    }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER);
        return t;
    }

    private void askMic() {
        if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, MIC_REQUEST);
        } else {
            Toast.makeText(this, "মাইক্রোফোন প্রস্তুত। পরের ধাপে Voice Recognition যুক্ত করব।", Toast.LENGTH_LONG).show();
        }
    }

    @Override public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(requestCode, permissions, results);
        if (requestCode == MIC_REQUEST && results.length > 0 && results[0] == PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "মাইক্রোফোন অনুমতি দেওয়া হয়েছে।", Toast.LENGTH_SHORT).show();
        }
    }
}
