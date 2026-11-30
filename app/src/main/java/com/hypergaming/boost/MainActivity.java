package com.hypergaming.boost;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {

    LinearLayout layout;

    void addText(String text, int size) {
        TextView t = new TextView(this);
        t.setText(text);
        t.setTextColor(Color.WHITE);
        t.setTextSize(size);
        t.setGravity(Gravity.CENTER);
        t.setPadding(12, 18, 12, 18);
        layout.addView(t);
    }

    void addButton(String text, Runnable action) {
        Button b = new Button(this);
        b.setText(text);
        layout.addView(b);
        b.setOnClickListener(v -> action.run());
    }

    @Override
    public void onCreate(Bundle state) {
        super.onCreate(state);

        getWindow().setStatusBarColor(Color.rgb(12,12,20));
        getWindow().setNavigationBarColor(Color.BLACK);

        ScrollView scroll = new ScrollView(this);
        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(20, 20, 20, 20);
        layout.setBackgroundColor(Color.rgb(12,12,20));

        scroll.addView(layout);
        setContentView(scroll);

        addText("HYPER GAMING BOOST", 27);
        addText("EXTREME EDITION • FLEUR", 14);
        addText("Gaming Dashboard", 21);

        addButton("MODE EXTREME", () ->
            Toast.makeText(this,
            "Profil gaming aktif. Pengaturan sistem tidak diubah.",
            Toast.LENGTH_LONG).show());

        addButton("MOBILE LEGENDS", () ->
            Toast.makeText(this,
            "Profil Mobile Legends dipilih.",
            Toast.LENGTH_SHORT).show());

        addButton("NEZUKO SA-MP", () ->
            Toast.makeText(this,
            "Profil Nezuko SA-MP dipilih.",
            Toast.LENGTH_SHORT).show());

        addButton("SEMUA GAME", () ->
            Toast.makeText(this,
            "Profil semua game dipilih.",
            Toast.LENGTH_SHORT).show());

        addButton("PENGATURAN BATERAI", () ->
            startActivity(new android.content.Intent(
                android.provider.Settings.ACTION_BATTERY_SAVER_SETTINGS)));

        addText("Tanpa Root • Android 13", 14);
    }
}
