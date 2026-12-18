package com.anzz.gear;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final int OVERLAY_REQ = 431;
    private LinearLayout root, content, nav;
    private String currentPage = "HOME";
    private int accent = Color.rgb(0, 200, 255);
    private final int bg = Color.rgb(4, 15, 27);

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(3, 12, 23));
        getWindow().setNavigationBarColor(Color.rgb(3, 12, 23));
        showPage("HOME");
    }

    private GradientDrawable shape(int color, int stroke, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(radius);
        if (stroke != 0) d.setStroke(1, stroke);
        return d;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        t.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    private void pad(View v, int x, int y) { v.setPadding(x,y,x,y); }

    private TextView button(String label, Runnable action) {
        TextView b = text(label, 13, Color.WHITE, true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(12,14,12,14);
        b.setBackground(shape(Color.rgb(7,42,62), accent, 18));
        b.setOnClickListener(v -> action.run());
        return b;
    }

    private void showPage(String page) {
        currentPage = page;
        root = column();
        root.setBackgroundColor(bg);
        root.setPadding(18, 22, 18, 12);

        TextView brand = text("ANZZ ", 25, Color.WHITE, true);
        android.text.SpannableString logo = new android.text.SpannableString("ANZZ GEAR");
        logo.setSpan(new android.text.style.ForegroundColorSpan(Color.WHITE),0,4,0);
        logo.setSpan(new android.text.style.ForegroundColorSpan(accent),5,9,0);
        brand.setText(logo);
        brand.setLetterSpacing(.12f);
        root.addView(brand, new LinearLayout.LayoutParams(-1, 42));

        content = column();
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1,0,1));

        nav = row();
        nav.setGravity(Gravity.CENTER);
        nav.setBackground(shape(Color.rgb(7,27,43), accent, 22));
        String[] tabs = {"HOME","STATUS","SETTINGS"};
        for (String tab : tabs) {
            TextView item = text(tab, 11, tab.equals(page) ? accent : Color.LTGRAY, true);
            item.setGravity(Gravity.CENTER);
            item.setPadding(8,16,8,16);
            nav.addView(item, new LinearLayout.LayoutParams(0, -2, 1));
            item.setOnClickListener(v -> showPage(tab));
        }
        root.addView(nav, new LinearLayout.LayoutParams(-1,-2));
        setContentView(root);

        if (page.equals("HOME")) home();
        else if (page.equals("STATUS")) status();
        else if (page.equals("SETTINGS")) settings();
        else if (page.equals("SET NMP")) nmp();
        else if (page.equals("SET ANDRO")) andro();
        else if (page.equals("MONITORING")) monitoring();
        else if (page.equals("PEMBERSIHAN")) cleaning();
    }

    private void heading(String s) {
        TextView t = text(s, 14, accent, true);
        t.setPadding(4,18,4,10);
        content.addView(t);
    }

    private void card(String title, String body) {
        LinearLayout c = column();
        c.setPadding(16,14,16,14);
        c.setBackground(shape(Color.rgb(8,30,47), Color.rgb(0,105,140), 18));
        TextView h = text(title,15,accent,true);
        TextView b = text(body,12,Color.WHITE,false);
        b.setGravity(Gravity.TOP);
        b.setPadding(0,8,0,0);
        c.addView(h); c.addView(b);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,7,0,7);
        content.addView(c,p);
    }

    private void addButton(String label, Runnable r) {
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1,-2);
        p.setMargins(0,6,0,6);
        content.addView(button(label,r),p);
    }

    private void home() {
        heading("DASHBOARD");
        TextView clock = text(new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date()), 42, Color.WHITE, true);
        clock.setGravity(Gravity.CENTER);
        content.addView(clock, new LinearLayout.LayoutParams(-1,100));
        TextView date = text(new SimpleDateFormat("EEEE, dd MMMM yyyy", new Locale("id","ID")).format(new Date()).toUpperCase(), 11, accent, true);
        date.setGravity(Gravity.CENTER);
        content.addView(date);
        heading("MENU UTAMA");
        addButton("SET NMP", () -> showPage("SET NMP"));
        addButton("SET ANDRO", () -> showPage("SET ANDRO"));
        addButton("MONITORING", () -> showPage("MONITORING"));
        addButton("PEMBERSIHAN", () -> showPage("PEMBERSIHAN"));
    }

    private void status() {
        heading("STATUS MEMBER");
        card("MEMBER • ANZZ GEAR", "ID MEMBER: AG-" + android.provider.Settings.Secure.getString(getContentResolver(), android.provider.Settings.Secure.ANDROID_ID).substring(0,8).toUpperCase());
        card("DEVICE", android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL + "\nAndroid " + android.os.Build.VERSION.RELEASE);
        card("BATTERY", "Informasi baterai dapat dilihat melalui pengaturan sistem Android.");
    }

    private void settings() {
        heading("PENGATURAN TAMPILAN");
        addButton("TEMA BIRU", () -> setThemeColor(Color.rgb(0,200,255)));
        addButton("TEMA MERAH", () -> setThemeColor(Color.rgb(255,55,65)));
        addButton("TEMA UNGU", () -> setThemeColor(Color.rgb(168,85,255)));
        addButton("TEMA HIJAU", () -> setThemeColor(Color.rgb(32,232,120)));
        addButton("AKTIFKAN OVERLAY DI ATAS APLIKASI", this::requestOverlay);
        card("TENTANG", "ANZZ GEAR Native Android\nDibangun dengan Java Native UI — tanpa WebView.");
    }

    private void setThemeColor(int c) { accent = c; showPage("SETTINGS"); }

    private void requestOverlay() {
        if (Settings.canDrawOverlays(this)) {
            Toast.makeText(this,"Izin overlay sudah aktif",Toast.LENGTH_SHORT).show();
            return;
        }
        Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName()));
        startActivityForResult(i, OVERLAY_REQ);
    }

    private void nmp() {
        heading("SET NMP");
        String[] names = {"KAKA V1","ANZZ (DEV)","KHANSA27","XELLWOSH"};
        for (String n : names) addButton(n, () -> card("PENGATURAN " + n,
                "SENSI Y / SENSI X / AKLERASI / DPI\nData detail lengkap dari HTML perlu dipindahkan satu per satu ke modul native."));
    }

    private void andro() {
        heading("SET ANDRO");
        card("KEYBOARD & MOUSE", "Tampilan keyboard dan mouse native sedang disiapkan. Tombol di bawah merupakan panel dasar.");
        addButton("STANDAR", () -> card("STANDAR", "Layout keyboard standar."));
        addButton("CAT MOUSE", () -> card("CAT MOUSE", "Layout keyboard dan mouse tema kucing."));
        addButton("KEY 100%", () -> card("KEY 100%", "Layout keyboard penuh."));
    }

    private void monitoring() {
        heading("MONITORING");
        card("MONITORING OVERLAY", "Tampilkan panel kecil di atas aplikasi lain. Izin overlay harus diaktifkan terlebih dahulu.");
        addButton("AKTIFKAN FLOATING MONITOR", () -> {
            if (!Settings.canDrawOverlays(this)) { requestOverlay(); return; }
            startService(new Intent(this, OverlayService.class));
            Toast.makeText(this,"Floating monitor diaktifkan",Toast.LENGTH_SHORT).show();
        });
        addButton("MATIKAN FLOATING MONITOR", () -> stopService(new Intent(this, OverlayService.class)));
    }

    private void cleaning() {
        heading("PEMBERSIHAN");
        card("INFO", "Halaman pembersihan pada HTML asli belum memiliki akses native untuk membersihkan RAM atau data aplikasi lain. Android membatasi tindakan tersebut demi keamanan.");
    }

    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data) {
        super.onActivityResult(requestCode,resultCode,data);
        if (requestCode == OVERLAY_REQ) {
            if (Settings.canDrawOverlays(this)) Toast.makeText(this,"Izin overlay berhasil aktif",Toast.LENGTH_SHORT).show();
            else Toast.makeText(this,"Izin overlay belum diaktifkan",Toast.LENGTH_SHORT).show();
        }
    }
}
